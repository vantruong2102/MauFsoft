package truong.com.entity;

import java.io.Serializable;
import java.util.Objects;

public class TotNghiepId implements Serializable {

	private String sinhVien;
	private String truong;
	private String nganh;

	public TotNghiepId() {
	}

	public TotNghiepId(String sinhVien, String truong, String nganh) {
		this.sinhVien = sinhVien;
		this.truong = truong;
		this.nganh = nganh;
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

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (!(o instanceof TotNghiepId that))
			return false;
		return Objects.equals(sinhVien, that.sinhVien) && Objects.equals(truong, that.truong)
				&& Objects.equals(nganh, that.nganh);
	}

	@Override
	public int hashCode() {
		return Objects.hash(sinhVien, truong, nganh);
	}
}