package bai7.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import bai7.entity.Share;

@Repository
public interface ShareRepository extends JpaRepository<Share, Integer> {
    // Add custom queries if needed
}
