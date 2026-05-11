package truong.com.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import truong.com.entity.Nganh;

public interface NganhRepository
        extends JpaRepository<Nganh, String> {

}