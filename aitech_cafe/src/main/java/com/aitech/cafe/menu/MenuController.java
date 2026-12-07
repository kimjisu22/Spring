package com.aitech.cafe.menu;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class MenuController {
	private MenuDao menuDao;
	
	@Autowired
	public MenuController(MenuDao menuDao) {
		this.menuDao = menuDao;
	}
	
	@RequestMapping({"/", "/menulist"})
	public String menulist(Model model) {
		List<MenuVo> menus = menuDao.getAllMenu();
		model.addAttribute("menus", menus);
		return "menu/menu_list";
	}
	
	//검색
	@RequestMapping({"/searchmenu"})
	public String searchmenu(@RequestParam("searchTxt") String searchTxt, Model model) {
		model.addAttribute("menus", menuDao.searchMenu(searchTxt)); 
		model.addAttribute("searchTxt", searchTxt);
		return "menu/menu_list";
	}
	
	//메뉴 품절 관리
	@RequestMapping("/managementmenu")
	public String managementmenu(Model model) {
		model.addAttribute("menus", menuDao.getAllMenu());
		return "admin/management_menu";
	}
	
	@RequestMapping("/togglemenusale")
	public String togglemenusale(@RequestParam("mn_no") int mn_no) {
		MenuVo menu = menuDao.getDetailMenu(mn_no);
		if (menu == null) {
			return "redirect:/managementmenu";
		}
		menuDao.updateMenuSale(mn_no, menu.getMn_sale() == 1 ? 0 : 1);
		return "redirect:/managementmenu";
	}
	
	// 사진 업로드
	private static final String UPLOAD_DIR =
			System.getProperty("user.dir") + "/upload/menu_images/";
	
	@RequestMapping("/registermenu")
	public String registermenu() {
		return "admin/register_menu";
	}
	
	@RequestMapping("/registermenuconfirm")
	public String registermenuconfirm(MenuVo menuVo,
			@RequestParam("mn_img_file") MultipartFile file) throws Exception {
		if (!file.isEmpty()) {
			menuVo.setMn_img(saveMenuImg(file));
		}
		menuDao.insertMenu(menuVo);
		return "redirect:/managementmenu";
	}
	
	private String saveMenuImg(MultipartFile file) throws Exception {
		File dir = new File(UPLOAD_DIR);
		if(!dir.exists())
			dir.mkdirs();
		
		String fileName = new SimpleDateFormat("yyyyMMdd_HHmmss_").format(new Date())
				+ file.getOriginalFilename();
		file.transferTo(new File(UPLOAD_DIR + fileName));
		return fileName;
	}
	
	private void deleteMenuImg(String mn_img) {
		if (mn_img != null && !mn_img.isEmpty()) {
			new File(UPLOAD_DIR + mn_img).delete();
		}
	}
	
	//메뉴 수정
	@RequestMapping("/modifymenu")
	public String modifymenu(@RequestParam("mn_no") int mn_no, Model model) {
		MenuVo menu = menuDao.getDetailMenu(mn_no);
		if (menu == null) {
			return "redirect:/managementmenu";
		}
		model.addAttribute("menu", menu);
		return "admin/modify_menu";
	}
	
	@RequestMapping("/modifymenuconfirm")
	public String modifymenuconfirm(MenuVo menuVo,
			@RequestParam("mn_img_file") MultipartFile file) throws Exception {
		MenuVo oldMenu = menuDao.getDetailMenu(menuVo.getMn_no());
		
		if (!file.isEmpty()) {
			menuVo.setMn_img(saveMenuImg(file));
			deleteMenuImg(oldMenu.getMn_img());
		} else {
			menuVo.setMn_img(oldMenu.getMn_img());
		}
		menuDao.updateMenu(menuVo);
		return "redirect:/managementmenu";
	}
	
	//삭제
	@RequestMapping("/deletemenu")
	public String deletemenu(@RequestParam("mn_no") int mn_no) {
		MenuVo oldMenu = menuDao.getDetailMenu(mn_no);
		
		if (oldMenu == null) {
			return "redirect:/managementmenu";
		} 
		try {
			menuDao.deleteMenu(mn_no);
			deleteMenuImg(oldMenu.getMn_img());
		} catch (DataIntegrityViolationException e)  {
			//주문 이력 있어 삭제 불가(품절로 대체)
		}
		return "redirect:/managementmenu";
	}
}
