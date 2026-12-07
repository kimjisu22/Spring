package com.aitech.library.member;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import jakarta.servlet.http.HttpSession;
import jakarta.websocket.Session;

@Controller
public class MemberController {

	// db를 처리할 Dao를 만들고 Autowired주입
	@Autowired
	private MemberDao memberDao;

	@Autowired
	private BCryptPasswordEncoder passwordEncoder;

	@Autowired
	private JavaMailSender mailSender;

	// registermember 화면만 보여줌
	@RequestMapping("/registermember")
	public String registerMember() {
		return "user/register_member";
	}

	// 실제 저장 담당
	@RequestMapping("/registermemberconfirm")
	public String registerMemberConfirm(memberVo memberVo) {
		memberVo.setM_pw(passwordEncoder.encode(memberVo.getM_pw()));
		try {
			memberDao.insertMember(memberVo);
		} catch (DuplicateKeyException e) {
			return "redirect:/registermember";
		}

		return "redirect:/loginmember";
	}

	// 아까 만든 스크립트(아이디 중복체크 등) 던지기
	@RequestMapping("/checkid")
	@ResponseBody // 스크립트 던져야해서 리스판스바디
	public String checkId(@RequestParam("m_id") String m_id) {
		return String.valueOf(memberDao.countById(m_id));
	}

	// 로그인
	@RequestMapping("/loginmember")
	public String loginmember() {
		return "user/login_member";
	}

	// 로그인 처리
	@RequestMapping("/loginmemberconfirm")
	public String loginmemberConfirm(@RequestParam("m_id") String m_id, @RequestParam("m_pw") String m_pw,
			HttpSession session) {
		memberVo member = memberDao.getMemberById(m_id);
//		if (member != null && member.getM_pw().equals(m_pw)) {
		if (member != null && passwordEncoder.matches(m_pw, member.getM_pw())) {
			session.setAttribute("loginMember", member);
			return "redirect:/booklist";
		}
		return "redirect:/loginmember";
	}

	// 로그아웃
	@RequestMapping("/logoutmember")
	public String logoutmember(HttpSession session) {
		session.invalidate(); // 세션 없애기 - 로그아웃하려면
		return "redirect:/booklist";
	}

	// 정보수정
	@RequestMapping("/modifymember")
	public String modifymember(@RequestParam("m_no") int m_no, Model model) {
		memberVo member = memberDao.getDetailMember(m_no);
		if (member == null)
			return "redirect:/booklist";
		model.addAttribute("member", member);
		return "user/modify_member";
	}

	@RequestMapping("/modifymemberconfirm")
	public String modifymemberconfrim(memberVo memberVo) {
		if (memberVo.getM_pw() == null || memberVo.getM_pw().isEmpty()) {
			memberVo oldmember = memberDao.getDetailMember(memberVo.getM_no());
			memberVo.setM_pw(oldmember.getM_pw());
		} else {
			memberVo.setM_pw(passwordEncoder.encode(memberVo.getM_pw()));
		}
		memberDao.updateMember(memberVo);
		return "redirect:/booklist";
	}

	@RequestMapping("/findpassword")
	public String findpassword() {
		return "user/find_password";
	}

	@RequestMapping("/findpasswordconfirm")
	public String findpasswordconfirm(@RequestParam("m_id") String m_id, @RequestParam("m_mail") String m_mail) {
		memberVo member = memberDao.getMemberByIdMail(m_id, m_mail);
		
		
		if (member == null) {
			return "redirect:/findpassword";
		}
		
		System.out.print(member.getM_mail()+"-----------------------");
//
		String tempPw = UUID.randomUUID().toString().substring(0, 8);
//
		SimpleMailMessage message = new SimpleMailMessage();
		
		message.setTo(member.getM_mail());
		message.setSubject("[AITECH도서관 임시 비밀번호 안내");
		message.setText("[AITECH 도서관]의 비밀번호가 다음과 같이 초기화 되었습니다.\n임시비밀번호: " + tempPw
				+ "\n이 비밀번호로 로그인한 뒤, 정보수정 메뉴로 새 비밀번호로 변경해주세요.");

		try {
			mailSender.send(message);
		} catch (MailException e) {
			return "redirect:/findpassword";
		}

		memberDao.updatePassword(member.getM_no(), passwordEncoder.encode(tempPw));
		return "redirect:/loginmember";
	}
};
