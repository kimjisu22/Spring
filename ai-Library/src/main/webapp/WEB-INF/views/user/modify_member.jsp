<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
	<%@ taglib prefix="c" uri="jakarta.tags.core" %>
		<%@ include file="../include/header.jsp" %>

			<div class="row justify-content-center">
				<div class="col-md-6">
					<div class="card p-4">
						<h4 class="mx-auto max-width">회원 정보 수정</h4>
						<form method="post" action="modifymemberconfirm" data-validate>
							<input type="hidden" name="m_no" value="${member.m_no}">
							<div row mb-3>
								<label class="col-sm-3 col-from-label">ID</label>
								<div class="col-sm-9">
									<input type="text" name="m_id" class="form-control mb-2" value="${member.m_id}"
										readonly="readonly" data-label="아이디">
								</div>
							</div>

							<div row mb-3>
								<label class="col-sm-3 col-from-label">비밀번호</label>
								<input type="text" name="m_pw" class="form-control mb-2"
									placeholder="변경하시려면 새로운 비밀번호를 입력하세요" data-label="비밀번호">
							</div>

							<div row mb-3>
								<label class="col-sm-3 col-from-label">비밀번호 확인</label>
								<input type="text" name="m_pwconfirm" class="form-control mb-2" data-label="비밀번호 확인">
							</div>

							<div row mb-3>
								<label class="col-sm-3 col-from-label">성명</label>
								<input type="text" name="m_name" class="form-control mb-2" data-label="성명" value="${member.m_name}">
							</div>
							<div class="row mb-3">
								<label class="col-sm-3 col-from-label">성별</label>
								<div class="col-sm-9 d-flex align-items-center">
									<div class="form-check form-check-inline">
										<input type="radio" name="m_gender" value="M" id="genderM"
											class="form-check-input" ${member.m_gender=='M' ? 'checked' : '' }>
										<label for="genderM" class="from-check-label">남</label>
									</div>
									<div class="form-check from-check-inline">
										<input type="radio" name="m_gender" value="F" id="genderF"
											class="form-check-input" ${member.m_gender=='F' ? 'checked' : '' }>
										<label for="genderF" class="from-check-label">여</label>
									</div>
								</div>
							</div>
							<div row mb-3>
								<label class="col-sm-3 col-from-label">e-mail</label>
								<input type="text" name="m_mail" class="form-control mb-2" data-label="이메일" value="${member.m_mail}">
							</div>
							<div row mb-3>
								<label class="col-sm-3 col-from-label">전화번호</label>
								<input type="text" name="m_phone" class="form-control mb-2" data-label="전화번호" value="${member.m_phone}">
							</div>
							<div class="text-center mt-3 gap-3">
								<button type="submit" class="btn btn-success px-4 me-2">수정</button>
								<a class="btn btn-secondary px-4">취소</a>
							</div>
						</form>
					</div>
					<script src="/js/validation.js"></script>
					<script src="/js/register_memeber.js"></script>
					<%@ include file="../include/footer.jsp" %>