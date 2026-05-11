package truong.com.entity;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "TOT_NGHIEP")
@IdClass(TotNghiepId.class)
public class TotNghiep {

	@Id
	@Column(name = "SoCMND")
	private String sinhVien;

	@Id
	@Column(name = "MaTruong")
	private String truong;

	@Id
	@Column(name = "MaNganh")
	private String nganh;

	@Column(name = "HeTN", length = 50)
	private String heTN;

	@Column(name = "NgayTN")
	@Temporal(TemporalType.DATE)
	private Date ngayTN;

	@Column(name = "LoaiTN", length = 50)
	private String loaiTN;

	public TotNghiep() {
	}

	// Getter & Setter
	public String getSinhVien() {
		return sinhVien;
	}

	public void setSinhVien(String sinhVien) {
		this.sinhVien = sinhVien;
	}

	public String getTruong() {
		return truong;
	}

	public void setTruong(String truong) {
		this.truong = truong;
	}

	public String getNganh() {
		return nganh;
	}

	public void setNganh(String nganh) {
		this.nganh = nganh;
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
}