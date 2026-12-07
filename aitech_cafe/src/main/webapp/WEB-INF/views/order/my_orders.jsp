<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
	<%@ include file="../include/header.jsp" %>
		<h2 class="text-center mb-4">내 주문</h2>
		<table class="table table-bordered table-hover align-middle text-center bg-white">
			<thead class="table-dark">
				<tr>
					<th>번호</th>
					<th>메뉴</th>
					<th>수량</th>
					<th>단가</th>
					<th>총액</th>
					<th>요청사항</th>
					<th>주문일시</th>
					<th>상태</th>
					<th>취소</th>
				</tr>
			</thead>
			<tbody>
				<c:forEach var="order" items="${orders}" varStatus="status">
				<tr>
					<td>${status.count}</td>
					<td>${order.mn_name}</td>
					<td>${order.o_qty}</td>
					<td>${order.mn_price}</td>
					<td>${order.mn_price * order.o_qty}</td>
					<td>${order.o_req}</td>
					<td>${order.o_reg_date}</td>
					<td>
						<c:choose>
							<c:when test="${order.o_status == 1}">
								<span class="badge bg-primary">주문됨 1</span>
							</c:when>
							<c:when test="${order.o_status == 2}">
								<span class="badge bg-warning text-dark">준비중 2</span>
							</c:when>
							<c:when test="${order.o_status == 3}">
								<span class="badge bg-success">완료 3</span>
							</c:when>
							<c:otherwise>
								<span class="badge bg-secondary">취소 4</span>
							</c:otherwise>
						</c:choose>
					</td>
					<td>
						<c:if test="${order.o_status == 1}">
						<a href="cancelorder?o_no=${order.o_no}" class="btn btn-sm btn-outline-danger"
							onclick="return confirm('주문을 취소하시겠습니까?');">취소</a>
						</c:if>
					</td>
				</tr>
				</c:forEach>
			</tbody>
		</table>
		<p class="text-muted" style="font-size: 13px;">※ 취소는 "주문됨" 상태에서만 가능합니다.</p>
		<%@ include file="../include/footer.jsp" %>