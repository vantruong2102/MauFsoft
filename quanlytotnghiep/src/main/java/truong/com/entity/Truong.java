package truong.com.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "TRUONG")
public class Truong {

	@Id
	@Column(name = "MaTruong", length = 10)
	private String maTruong;

	@Column(name = "TenTruong", length = 100, nullable = false)
	private String tenTruong;

	@Column(name = "DiaChi", length = 200)
	private String diaChi;

	@Column(name = "SoDT", length = 15)
	private String soDT;

	public Truong() {
	}

	// Getter & Setter
	public String getMaTruong() {
		return maTruong;
	}

	public void setMaTruong(String maTruong) {
		this.maTruong = maTruong;
	}

	public String getTenTruong() {
		return tenTruong;
	}

	public void setTenTruong(String tenTruong) {
		this.tenTruong = tenTruong;
	}

	public String getDiaChi() {
		return diaChi;
	}

	public void setDiaChi(String diaChi) {
		this.diaChi = diaChi;
	}

	public String getSoDT() {
		return soDT;
	}

	public void setSoDT(String soDT) {
		this.soDT = soDT;
	}
}