<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="../include/header.jsp"%>
    <div class="card shadow rounded-4">
        <div class="card-body p-5">
            <h3 class="card-title text-center mb-4">메뉴 등록</h3>
            <form method="post" action="registermenuconfirm" enctype="multipart/form-data">
                <label class="form-label">메뉴명</label>
                <input type="text" name="mn_name" class="form-control mb-3" placeholder="메뉴명을 입력하세요" required>

                <label class="form-label">가격(원)</label>
                <input type="number" name="mn_price" class="form-control mb-3" placeholder="숫자만 입력하세요" required>

                <label class="form-label">설명</label>
                <textarea name="mn_desc" class="form-control mb-3" rows="3" placeholder="메뉴 소개"></textarea>

                <label class="form-label">메뉴 사진</label>
                <input type="file" name="mn_img_file" class="form-control mb-4">

                <div class="d-flex justify-content-center gap-3">
                    <button type="submit" class="btn btn-dark px-4">등록</button>
                    <a href="managementmenu" class="btn btn-secondary px-4">취소</a>
                </div>
            </form>
        </div>
    </div>
<%@ include file="../include/footer.jsp"%>