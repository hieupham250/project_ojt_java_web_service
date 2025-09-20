package ra.edu.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import ra.edu.entity.Banner;

import java.util.Optional;

public interface BannerRepository extends JpaRepository<Banner, Integer> {
    Page<Banner> findByIsDeletedFalse(Pageable pageable);
    boolean existsByTitleIgnoreCaseAndIsDeletedFalse(String title);
    Optional<Banner> findByIdAndIsDeletedFalse(Integer id);
}
