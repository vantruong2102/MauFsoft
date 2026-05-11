package truong.com.entity;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "CONG_VIEC")
@IdClass(CongViecId.class)
public class CongViec {

    @Id
    @Column(name = "SoCMND")
    private String soCMND;

    @Id
    @Temporal(TemporalType.DATE)
    @Column(name = "NgayVaoCongTy")
    private Date ngayVaoCongTy;

    @Column(name = "MaNganh")
    private String maNganh;

    @Column(name = "TenCongViec")
    private String tenCongViec;

    @Column(name = "TenCongTy")
    private String tenCongTy;

    @Column(name = "DiaChiCongTy")
    private String diaChiCongTy;

    @Column(name = "ThoiGianLamViec")
    private Integer thoiGianLamViec;

    public CongViec() {
    }

    public String getSoCMND() {
        return soCMND;
    }

    public void setSoCMND(String soCMND) {
        this.soCMND = soCMND;
    }

    public Date getNgayVaoCongTy() {
        return ngayVaoCongTy;
    }

    public void setNgayVaoCongTy(Date ngayVaoCongTy) {
        this.ngayVaoCongTy = ngayVaoCongTy;
    }

    public String getMaNganh() {
        return maNganh;
    }

    public void setMaNganh(String maNganh) {
        this.maNganh = maNganh;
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