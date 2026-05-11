package truong.com.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import truong.com.entity.SinhVien;

public interface SinhVienRepository
        extends JpaRepository<SinhVien, String> {
	
	@Query("SELECT s FROM SinhVien s WHERE " +
	           "s.soCMND LIKE %:keyword% OR " +
	           "s.hoTen LIKE %:keyword% OR " +
	           "s.email LIKE %:keyword%")
	    List<SinhVien> searchByKeyword(@Param("keyword") String keyword);

}