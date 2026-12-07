<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
	<%@ include file="../include/header.jsp" %>

		<form method="get" action="searchmenu" class="d-flex gap-2 mb-4">
			<input type="text" name="searchTxt" class="form-control" placeholder="메뉴명을 입력하세요" value="${searchTxt}">
			<button type="submit" class="btn btn-dark flex-shrink-0">검색</button>
		</form>
		<h3 class="mb-3">메뉴</h3>
		<div class="row">
			<c:forEach var="menu" items="${menus}">
				<div class="col-md-3 mb-4">
					<div class="card h-100">
						<div class="d-flex align-items-center justify-content-center bg-secondary-subtle text-secondary"
							style="height: 140px;">
							<img src="${menu.mn_img}" class="card-img-top" style="height: 140px; object-fit: cover;"
								alt="메뉴사진">
						</div>
						<div class="card-body text-center">
							<div class="mb-2">

								<c:choose>
									<c:when test="${menu.mn_sale == 1}">
										<span class="badge bg-success">판매중</span>
									</c:when>
									<c:otherwise>
										<span class="badge bg-secondary">품절</span>
									</c:otherwise>

								</c:choose>
							</div>
							<h5 class="card-title">${menu.mn_name}</h5>
							<p class="fw-bold mb-3">${menu.mn_price}</p>
							<c:choose>
								<c:when test="${menu.mn_sale == 1}">
									<div class="d-grid">
										<a href="orderform?mn_no=${menu.mn_no}" class="btn btn-warning fw-bold">주문하기</a>
									</div>
								</c:when>
								<c:otherwise>
									<div class="d-grid"><button class="btn btn-outline-secondary" disabled>품절</button>
									</div>
								</c:otherwise>
							</c:choose>
						</div>
					</div>
				</div>
			</c:forEach>
		</div>
		<%@ include file="../include/footer.jsp" %>