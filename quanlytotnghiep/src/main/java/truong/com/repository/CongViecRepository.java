package truong.com.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import truong.com.entity.CongViec;
import truong.com.entity.CongViecId;

public interface CongViecRepository
        extends JpaRepository<CongViec, CongViecId> {

}