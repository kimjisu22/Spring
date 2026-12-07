<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
	<%@ include file="../include/header.jsp" %>
		<h2 class="text-center mb-4">주문 현황판</h2>
		<table class="table table-bordered table-hover align-middle text-center bg-white">
			<thead class="table-dark">
				<tr>
					<th>주문번호</th>
					<th>메뉴</th>
					<th>수량</th>
					<th>요청사항</th>
					<th>주문자</th>
					<th>주문일시</th>
					<th>상태</th>
					<th>처리</th>
				</tr>
			</thead>
			<tbody>
				<c:forEach var="order" items="${orders}">
					<tr>
						<td>${order.o_no}</td>
						<td>${order.mn_name}</td>
						<td>${order.o_qty}</td>
						<td>${order.o_req}</td>
						<td>${order.m_name}</td>
						<td>${order.o_reg_date}</td>
						<td>
							<c:choose>
								<c:when test="${order.o_status == 1}">
									<span class="badge bg-primary">주문됨</span>
								</c:when>
								<c:when test="${order.o_status == 2}">
									<span class="badge bg-warning text-dark">준비중</span>
								</c:when>
								<c:when test="${order.o_status == 3}">
									<span class="badge bg-success">완료</span>
								</c:when>
								<c:otherwise><span class="badge bg-secondary">취소</span></c:otherwise>
							</c:choose>
						</td>
						<td>
							<c:choose>
								<c:when test="${order.o_status == 1}">
									<a href="startorder?o_no=${order.o_no}" class="btn btn-sm btn-warning fw-bold">준비시작</a>
								</c:when>
								<c:when test="${order.o_status == 2}">
									<a href="startorder?o_no=${order.o_no}" class="btn btn-sm btn-success">완료</a>
								</c:when>
							</c:choose>
						</td>
					</tr>
				</c:forEach>
			</tbody>
		</table>
		<%@ include file="../include/footer.jsp" %>