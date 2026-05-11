package truong.com.dto;

import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.util.Date;

public class SinhVienForm {

	@NotBlank(message = "Số CMND không được để trống")
	private String soCMND;

	@NotBlank(message = "Họ tên không được để trống")
	private String hoTen;

	@Email(message = "Email không hợp lệ")
	private String email;

	private String soDT;
	private String diaChi;

	@NotBlank(message = "Vui lòng chọn trường")
	private String maTruong;

	@NotBlank(message = "Vui lòng chọn ngành")
	private String maNganh;

	private String heTN;

	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private Date ngayTN;

	private String loaiTN;

	// ==================== THÔNG TIN CÔNG VIỆC (TÙY CHỌN) ====================
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private Date ngayVaoCongTy;

	private String maNganhCongViec;
	private String tenCongViec;
	private String tenCongTy;
	private String diaChiCongTy;
	private Integer thoiGianLamViec;

	public SinhVienForm() {
	}

	// ==================== GETTER & SETTER ====================

	public String getSoCMND() {
		return soCMND;
	}

	public void setSoCMND(String soCMND) {
		this.soCMND = soCMND;
	}

	public String getHoTen() {
		return hoTen;
	}

	public void setHoTen(String hoTen) {
		this.hoTen = hoTen;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getSoDT() {
		return soDT;
	}

	public void setSoDT(String soDT) {
		this.soDT = soDT;
	}

	public String getDiaChi() {
		return diaChi;
	}

	public void setDiaChi(String diaChi) {
		this.diaChi = diaChi;
	}

	public String getMaTruong() {
		return maTruong;
	}

	public void setMaTruong(String maTruong) {
		this.maTruong = maTruong;
	}

	public String getMaNganh() {
		return maNganh;
	}

	public void setMaNganh(String maNganh) {
		this.maNganh = maNganh;
	}

	public String getHeTN() {
		return heTN;
	}

	public void setHeTN(String heTN) {
		this.heTN = heTN;
	}

	public Date getNgayTN() {
		return ngayTN;
	}

	public void setNgayTN(Date ngayTN) {
		this.ngayTN = ngayTN;
	}

	public String getLoaiTN() {
		return loaiTN;
	}

	public void setLoaiTN(String loaiTN) {
		this.loaiTN = loaiTN;
	}

	// Getter & Setter cho phần Công Việc
	public Date getNgayVaoCongTy() {
		return ngayVaoCongTy;
	}

	public void setNgayVaoCongTy(Date ngayVaoCongTy) {
		this.ngayVaoCongTy = ngayVaoCongTy;
	}

	public String getMaNganhCongViec() {
		return maNganhCongViec;
	}

	public void setMaNganhCongViec(String maNganhCongViec) {
		this.maNganhCongViec = maNganhCongViec;
	}

	public String getTenCongViec() {
		return tenCongViec;
	}

	public void setTenCongViec(String tenCongViec) {
		this.tenCongViec = tenCongViec;
	}

	public String getTenCongTy() {
		return tenCongTy;
	}

	public void setTenCongTy(String tenCongTy) {
		this.tenCongTy = tenCongTy;
	}

	public String getDiaChiCongTy() {
		return diaChiCongTy;
	}

	public void setDiaChiCongTy(String diaChiCongTy) {
		this.diaChiCongTy = diaChiCongTy;
	}

	public Integer getThoiGianLamViec() {
		return thoiGianLamViec;
	}

	public void setThoiGianLamViec(Integer thoiGianLamViec) {
		this.thoiGianLamViec = thoiGianLamViec;
	}
}