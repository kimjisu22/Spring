<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
	<%@ include file="../include/header.jsp" %>

		<div class="row justify-content-center">
			<div class="col-md-6">
				<div class="shadow rounded-4 card p-4">
					<h4 class="mx-auto max-width">비밀번호 찾기</h4>
					<label class="form-label">아이디</label>
					<input type="text" name="m_id" class="form-control mb-2" placeholder="아이디를 입력하세요">

					<label class="form-label">이메일</label>
					<input type="text" name="m_email" class="form-control mb-3" placeholder="이메일 주소를 입력하세요">

					<div class="d-grid gap-2">
						<button class="btn btn-success">비밀번호 찾기</button>

					</div>
					<p class="text-center mt-4 mb-0">
						<a href="/loginmember" class="text-decoration-none fw-semibold">로그인</a>
						<a href="/findPassword" class="text-decoration-none fw-semibold ms-3">회원가입</a>
					</p>
				</div>
			</div>
		</div>  0
		<%@ include file="../include/footer.jsp" %>