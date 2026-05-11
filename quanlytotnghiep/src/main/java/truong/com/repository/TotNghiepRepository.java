package truong.com.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import truong.com.entity.TotNghiep;
import truong.com.entity.TotNghiepId;

public interface TotNghiepRepository
        extends JpaRepository<TotNghiep, TotNghiepId> {
	
	@Query(value = """
	        SELECT 
	            s.SoCMND, s.HoTen, 
	            t.MaNganh as MaNganhTN, t.MaTruong,
	            cv.MaNganh as MaNganhCV, cv.TenCongTy, cv.ThoiGianLamViec
	        FROM SINHVIEN s
	        LEFT JOIN TOT_NGHIEP t ON s.SoCMND = t.SoCMND
	        LEFT JOIN CONG_VIEC cv ON s.SoCMND = cv.SoCMND
	        WHERE :keyword = '' 
	           OR s.SoCMND LIKE '%' + :keyword + '%'
	           OR s.HoTen LIKE '%' + :keyword + '%'
	           OR cv.TenCongTy LIKE '%' + :keyword + '%'
	        """, nativeQuery = true)
	    List<Object[]> searchTotNghiepVaCongViec(@Param("keyword") String keyword);

}