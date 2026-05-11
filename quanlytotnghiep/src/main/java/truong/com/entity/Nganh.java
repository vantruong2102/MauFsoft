package truong.com.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "NGANH")
public class Nganh {

	@Id
	@Column(name = "MaNganh", length = 10)
	private String maNganh;

	@Column(name = "TenNganh", length = 100, nullable = false)
	private String tenNganh;

	@Column(name = "LoaiNganh", length = 50)
	private String loaiNganh;

	public Nganh() {
	}

	public String getMaNganh() {
		return maNganh;
	}

	public void setMaNganh(String maNganh) {
		this.maNganh = maNganh;
	}

	public String getTenNganh() {
		return tenNganh;
	}

	public void setTenNganh(String tenNganh) {
		this.tenNganh = tenNganh;
	}

	public String getLoaiNganh() {
		return loaiNganh;
	}

	public void setLoaiNganh(String loaiNganh) {
		this.loaiNganh = loaiNganh;
	}
}