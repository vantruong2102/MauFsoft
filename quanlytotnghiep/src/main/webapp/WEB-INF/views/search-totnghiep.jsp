<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<html>
<head>
<title>Tìm kiếm Tốt Nghiệp & Việc Làm</title>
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
	width: 350px;
}

button {
	padding: 8px 16px;
}
</style>
</head>
<body>
	<h2>Tìm kiếm thông tin tốt nghiệp và việc làm</h2>

	<div class="search-box">
		<form action="${pageContext.request.contextPath}/search-totnghiep"
			method="get">
			<input type="text" name="keyword"
				placeholder="Nhập SoCMND, Họ tên hoặc Tên công ty..."
				value="${keyword}" />
			<button type="submit">Tìm kiếm</button>
			<a href="${pageContext.request.contextPath}/form">Nhập sinh viên
				mới</a>
		</form>
	</div>

	<c:if test="${not empty dsKetQua}">
		<h3>Kết quả tìm kiếm</h3>
		<table>
			<tr>
				<th>So CMND</th>
				<th>Họ Tên</th>
				<th>Ngành TN</th>
				<th>Trường TN</th>
				<th>Ngành Công Ty</th>
				<th>Tên Công Ty</th>
				<th>Thời Gian Làm Việc</th>
			</tr>
			<c:forEach var="row" items="${dsKetQua}">
				<tr>
					<td>${row[0]}</td>
					<td>${row[1]}</td>
					<td>${row[2]}</td>
					<td>${row[3]}</td>
					<td>${row[4]}</td>
					<td>${row[5]}</td>
					<td>${row[6]}</td>
				</tr>
			</c:forEach>
		</table>
	</c:if>

	<c:if test="${empty dsKetQua && keyword != null}">
		<p>Không tìm thấy kết quả nào.</p>
	</c:if>
</body>
</html>