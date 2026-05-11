package truong.com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import truong.com.entity.SinhVien;
import truong.com.entity.TotNghiep;
import truong.com.repository.SinhVienRepository;
import truong.com.repository.TotNghiepRepository;

import java.util.List;

@Service
public class SinhVienService {

	@Autowired
	private SinhVienRepository sinhVienRepository;

	@Autowired
	private TotNghiepRepository totNghiepRepository;

	// Tìm kiếm sinh viên cơ bản
	public List<SinhVien> searchSinhVienBasic(String keyword) {
		if (keyword == null || keyword.trim().isEmpty()) {
			return sinhVienRepository.findAll();
		}
		return sinhVienRepository.searchByKeyword(keyword.trim());
	}

	// Tìm kiếm thông tin tốt nghiệp + việc làm
	public List<Object[]> searchTotNghiepVaCongViec(String keyword) {
		return totNghiepRepository.searchTotNghiepVaCongViec(keyword);
	}
}