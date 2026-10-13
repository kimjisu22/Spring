package com.aitech.library.book;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.aitech.library.member.memberVo;

import jakarta.servlet.http.HttpSession;

@Controller
public class BookController {
	
	// 코드 최적화 -> 상수로 정의해서 쓰면 한군데만 바꾸면 되니깐!
	private static final String UPLOADDIR =
			System.getProperty("user.dir") + "/upload/book_images/";
	
	@Autowired
	private BookDao bookDao;
	
	public BookController(BookDao bookDao) {
		this.bookDao = bookDao;
	}
	
	@RequestMapping("/booklist")
	public String booklist(Model model) {
		List<BookVO> books = bookDao.getAllBook();
		model.addAttribute("books",books);
		return "book/book_list";
	}
	
	@RequestMapping("/registerbook")
	public String registerbook() {
		return "admin/register_book";
	}
	
	private String saveBookImg(MultipartFile file) throws Exception {
		File dir = new File(UPLOADDIR);
		if(!dir.exists())
			dir.mkdir();
		
		String fileName = new SimpleDateFormat("yyyyMMdd_HHmmss_").format(new Date()) 
				+file.getOriginalFilename();
		file.transferTo(new File(UPLOADDIR + fileName));

		return fileName;
	}
	
	//책 이미지 삭제
	private void deleteBookImg(String b_img) {
		if(b_img != null && !b_img.isEmpty()) {
			new File(UPLOADDIR + b_img).delete();
		}
	}
	
	//도서 등록처리
	@RequestMapping("/registerbookconfirm")
	public String registerbookconfirm(BookVO bookvVo, 
			@RequestParam("b_img_file") MultipartFile file) throws Exception {
		if(!file.isEmpty()) {
			bookvVo.setB_img(saveBookImg(file));
		}
		bookDao.insertBook(bookvVo);
		return "redirect:managementbook";
	}
	
	
//	리스트니까 model
	//도서관리
	@RequestMapping("/managementbook")
	public String managementbook(Model model) {
		List<BookVO> books = bookDao.getAllBook();
		model.addAttribute("books", books);
		return "admin/management_book";
	}
	//상세보기
	@RequestMapping("/bookdetail")
	public String detailbook(@RequestParam("b_no") int b_no, Model model) {
		BookVO book = bookDao.getDetailBook(b_no);
		if(book == null) {
			return "redirect:/booklist";
		}
		model.addAttribute("book", book);
		return "book/book_detail";
	}
	
	//수정
	@RequestMapping("/modifybook")
	public String modifybook(@RequestParam("b_no") int b_no, Model model) {
		model.addAttribute("book", bookDao.getDetailBook(b_no));
		return "admin/modify_book";
	}
	
	//수정처리
	@RequestMapping("/modifybookconfirm")
	public String modifybookconfirm(BookVO bookVo,
			@RequestParam("b_img_file") MultipartFile file) throws Exception {
		BookVO oldBook = bookDao.getDetailBook(bookVo.getB_no());
		if(!file.isEmpty()) {
			bookVo.setB_img(saveBookImg(file));
			deleteBookImg(oldBook.getB_img());
		} else {
			bookVo.setB_img(oldBook.getB_img());
		}
		bookDao.updateBook(bookVo);
		return "redirect:managementbook";
	}
	
	//삭제
	@RequestMapping("/deletebook")
	public String deletebook(@RequestParam("b_no") int b_no) {
		BookVO oldBook = bookDao.getDetailBook(b_no);
		bookDao.deletebook(b_no);
		deleteBookImg(oldBook.getB_img());
		return "redirect:managementbook";
	}
	
	//도서검색
	@RequestMapping("/searchbook")
	public String searchbook(@RequestParam("searchTxt") String searchTxt, Model model) {
		model.addAttribute("books", bookDao.searchBook(searchTxt));
		model.addAttribute("searchTxt", searchTxt);
		return "book/book_list";
	}
	
	// 대출
	@RequestMapping("/rentalbook")
	public String rentalbook(@RequestParam("b_no") int b_no, HttpSession session) {
		memberVo loginMember = (memberVo) session.getAttribute("loginMember");
		if(loginMember == null) {
			return "redirect:/loginmember";
		}
		
		if("ADMIN".equals(loginMember.getM_role())) {
			return "redirect:booklist";
		}
		
		BookVO book=bookDao.getDetailBook(b_no);
		if (book == null)
			return "redirect:booklist";
		
		if (book.getB_rental_able() != 1) {			
			return "redirect:/bookdetail?b_no=" + b_no;
		}
		bookDao.insertRentalBook(b_no, loginMember.getM_no());
		bookDao.updateRentalAble(b_no, 0);
		return "redirect:/bookdetail?b_no=" + b_no;
	}
	
	// 대출목록
	@RequestMapping("/rentalbooklist")
	public String rentalbooklist(HttpSession session, Model model) {
		memberVo loginMember = (memberVo) session.getAttribute("loginMember");
		if(loginMember == null) {
			return "redirect:/loginmember";
		}
		
		List<RentalBookVo> rentalbooks = bookDao.getMyRentalBook(loginMember.getM_no());
		model.addAttribute("rentalbooks", rentalbooks);
		return "book/book_rental";
	}
	
	//반납
	@RequestMapping("/returnbook")
	public String returnbook(@RequestParam("rb_no") int rb_no,
			@RequestParam("b_no") int b_no, HttpSession session) {
		if (session.getAttribute("loginMember") == null) {
			return "redirect:/loginmember";
		}
		bookDao.returnBook(rb_no);
		bookDao.updateRentalAble(b_no, 1);
		return "redirect:/rentalbooklist";
	}
}