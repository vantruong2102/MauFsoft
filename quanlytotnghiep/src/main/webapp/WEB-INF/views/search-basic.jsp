<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<html>
<head>
<title>Tìm kiếm Sinh Viên</title>
<style>
body {
	font-family: Arial, sans-serif;
	margin: 20px;
}

table {
	width: 100%;
	border-collapse: collapse;
	margin-top: 20px;
}

th, td {
	border: 1px solid #ccc;
	padding: 10px;
	text-align: left;
}

th {
	background-color: #f0f0f0;
}

.search-box {
	margin-bottom: 20px;
}

input[type="text"] {
	padding: 8px;
	width: 300px;
}

button {
	padding: 8px 16px;
}
</style>
</head>
<body>
	<h2>Tìm kiếm thông tin sinh viên</h2>

	<div class="search-box">
		<form action="${pageContext.request.contextPath}/search-basic"
			method="get">
			<input type="text" name="keyword"
				placeholder="Nhập SoCMND, Họ tên hoặc Email..." value="${keyword}"
				style="width: 400px;" />
			<button type="submit">Tìm kiếm</button>
			<a href="${pageContext.request.contextPath}/form">Nhập sinh viên
				mới</a>
		</form>
	</div>

	<c:if test="${not empty dsSinhVien}">
		<h3>Danh sách các sinh viên (${dsSinhVien.size()} sinh viên)</h3>
		<table>
			<tr>
				<th>So CMND</th>
				<th>Họ Tên</th>
				<th>Email</th>
				<th>Số ĐT</th>
				<th>Địa Chỉ</th>
			</tr>
			<c:forEach var="sv" items="${dsSinhVien}">
				<tr>
					<td>${sv.soCMND}</td>
					<td>${sv.hoTen}</td>
					<td>${sv.email}</td>
					<td>${sv.soDT}</td>
					<td>${sv.diaChi}</td>
				</tr>
			</c:forEach>
		</table>
	</c:if>

	<c:if test="${empty dsSinhVien && keyword != null}">
		<p>Không tìm thấy sinh viên nào phù hợp.</p>
	</c:if>
</body>
</html>