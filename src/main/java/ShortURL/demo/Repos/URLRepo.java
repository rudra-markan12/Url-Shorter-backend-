package ShortURL.demo.Repos;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ShortURL.demo.Entity.URLEntity;

@Repository
public interface URLRepo extends JpaRepository<URLEntity, Long> {
   Optional<URLEntity> findByShortUrl(String shortUrl);
}
