<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<html>
<head>
<title>Nhập Sinh Viên Tốt Nghiệp</title>
<style>
body {
	font-family: Arial, sans-serif;
	max-width: 800px;
	margin: 20px auto;
}

.success {
	color: green;
	font-weight: bold;
}

input, select {
	padding: 8px;
	width: 300px;
}

button {
	padding: 10px 20px;
	font-size: 16px;
}
</style>
</head>
<body>
	<h2>Nhập thông tin sinh viên tốt nghiệp</h2>

	<c:if test="${not empty success}">
		<p class="success">${success}</p>
	</c:if>

	<form:form method="post"
		action="${pageContext.request.contextPath}/save"
		modelAttribute="sinhVienForm">

		<label>So CMND:</label>
		<br>
		<form:input path="soCMND" />
		<br>
		<br>

		<label>Họ tên:</label>
		<br>
		<form:input path="hoTen" />
		<br>
		<br>

		<label>Email:</label>
		<br>
		<form:input path="email" />
		<br>
		<br>

		<label>Số điện thoại:</label>
		<br>
		<form:input path="soDT" />
		<br>
		<br>

		<label>Địa chỉ:</label>
		<br>
		<form:input path="diaChi" />
		<br>
		<br>

		<label>Trường:</label>
		<br>
		<form:select path="maTruong">
			<form:option value="">-- Chọn trường --</form:option>
			<form:options items="${dsTruong}" itemValue="maTruong"
				itemLabel="tenTruong" />
		</form:select>
		<br>
		<br>

		<label>Ngành:</label>
		<br>
		<form:select path="maNganh">
			<form:option value="">-- Chọn ngành --</form:option>
			<form:options items="${dsNganh}" itemValue="maNganh"
				itemLabel="tenNganh" />
		</form:select>
		<br>
		<br>

		<label>Hệ tốt nghiệp:</label>
		<br>
		<form:input path="heTN" />
		<br>
		<br>

		<label>Ngày tốt nghiệp:</label>
		<br>
		<form:input path="ngayTN" type="date" />
		<br>
		<br>

		<label>Loại tốt nghiệp:</label>
		<br>
		<form:input path="loaiTN" />
		<br>
		<br>

		<hr>
		<h3>Thông tin việc làm (tùy chọn)</h3>

		<label>Ngày vào công ty:</label>
		<br>
		<form:input path="ngayVaoCongTy" type="date" />
		<br>
		<br>

		<label>Ngành làm việc:</label>
		<br>
		<form:select path="maNganhCongViec">
			<form:option value="">-- Chọn ngành --</form:option>
			<form:options items="${dsNganh}" itemValue="maNganh"
				itemLabel="tenNganh" />
		</form:select>
		<br>
		<br>

		<label>Tên công việc:</label>
		<br>
		<form:input path="tenCongViec" />
		<br>
		<br>

		<label>Tên công ty:</label>
		<br>
		<form:input path="tenCongTy" />
		<br>
		<br>

		<label>Địa chỉ công ty:</label>
		<br>
		<form:input path="diaChiCongTy" />
		<br>
		<br>

		<label>Thời gian làm việc (tháng):</label>
		<br>
		<form:input path="thoiGianLamViec" type="number" />
		<br>
		<br>

		<button type="submit">Lưu Thông Tin</button>
	</form:form>

	<br>
	<a href="${pageContext.request.contextPath}/">← Về Trang Chủ</a>

	<br>
	<br>
	<hr>
	<p>
		<a href="${pageContext.request.contextPath}/search-basic">→ Tìm
			kiếm thông tin sinh viên cơ bản</a> | <a
			href="${pageContext.request.contextPath}/search-totnghiep">→ Tìm
			kiếm tốt nghiệp và việc làm</a>
	</p>
</body>
</html>