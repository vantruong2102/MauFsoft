package truong.com.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import truong.com.entity.Truong;

public interface TruongRepository
        extends JpaRepository<Truong, String> {

}