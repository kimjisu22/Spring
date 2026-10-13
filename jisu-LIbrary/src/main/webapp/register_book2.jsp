<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
	<%@ include file="../include/header.jsp" %>

		<div class="row justify-content-center">
			<div class="col-md-6">
				<div class="card p-4">
					<h4 class="mx-auto max-width">도서 등록</h4>
					<div row mb-3>
						<label class="col-sm-3 col-from-label">도서명</label>
						<input type="text" name="m_id" class="form-control mb-2" placeholder="변경하시려면 새로운 비밀번호를 입력하세요">
					</div>

					<div row mb-3>
						<label class="col-sm-3 col-from-label">저자</label>
						<input type="text" name="m_id" class="form-control mb-2" placeholder="변경하시려면 새로운 비밀번호를 입력하세요">
					</div>

					<div row mb-3>
						<label class="col-sm-3 col-from-label">출판사</label>
						<input type="text" name="m_id" class="form-control mb-2">
					</div>

					<div row mb-3>
						<label class="col-sm-3 col-from-label">출판연도</label>
						<input type="text" name="m_id" class="form-control mb-2">
					</div>
					<div row mb-3>
						<label class="col-sm-3 col-from-label">ISBN</label>
						<input type="text" name="m_id" class="form-control mb-2">
					</div>
					<div row mb-3>
						<label class="col-sm-3 col-from-label">청구기호</label>
						<input type="text" name="m_id" class="form-control mb-2">
					</div>
					<div row mb-3>
						<label class="col-sm-3 col-from-label">대출가능여부</label>
						<input type="text" name="m_id" class="form-control mb-2">
					</div>
					<div class="text-center mt-3 gap-3">
						<button class="btn btn-success px-4 me-2">도서이미지</button>
						<button class="btn btn-secondary px-4">취소</button>
					</div>
				</div>

	<%@ include file="../include/footer.jsp" %>