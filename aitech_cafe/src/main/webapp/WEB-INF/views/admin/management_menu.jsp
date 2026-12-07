<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
	<%@ include file="../include/header.jsp" %>
		<div class="d-flex justify-content-between align-items-center mb-4">
			<h2 class="mb-0">메뉴 관리</h2>
			<a href="registermenu" class="btn btn-dark">+ 메뉴 등록</a>
		</div>
		<table class="table table-bordered table-hover align-middle text-center bg-white">
			<thead class="table-dark">
				<tr>
					<th>번호</th>
					<th>사진</th>
					<th>메뉴명</th>
					<th>가격</th>
					<th>상태</th>
					<th>품절 처리</th>
					<th>관리</th>
				</tr>
			</thead>
			<tbody>
				<c:forEach var="menu" items="${menus}" varStatus="status">
					<tr>
						<td>${status.count}</td>
						<td><img src="${menu.mn_img}" style="width: 64px; height: 64px; object-fit: cover;"
								class="rounded" alt=""></td>
						<td>${menu.mn_name}</td>
						<td>${menu.mn_price}원</td>
						<td>
						<c:choose>
							<c:when test="${menu.mn_sale == 1}">
								<span class="badge bg-success">판매중</span>
							</c:when>
							<c:otherwise>
								<span class="badge bg-secondary">품절</span>
							</c:otherwise>
						</c:choose>
						</td>
						<td>
							<c:choose>
								<c:when test="${menu.mn_sale == 1}">
									<a href="togglemenusale?mn_no=${menu.mn_no}"
										class="btn btn-sm btn-outline-secondary">품절로 전환</a>
								</c:when>
								<c:otherwise>
									<a href="togglemenusale?mn_no=${menu.mn_no}"
										class="btn btn-sm btn-outline-success">판매 재개</a>
								</c:otherwise>
							</c:choose>
						</td>
						<td>
							<a href="modifymenu?mn_no=${menu.mn_no}" class="btn btn-sm btn-primary">수정</a>
							<a href="deletemenu?mn_no=${menu.mn_no}" class="btn btn-sm btn-danger"
								onclick="return confirm('[${menu.mn_name}] 메뉴를 삭제하시겠습니까?');">삭제</a>
						</td>
					</tr>
				</c:forEach>
			</tbody>
		</table>
		<%@ include file="../include/footer.jsp" %>