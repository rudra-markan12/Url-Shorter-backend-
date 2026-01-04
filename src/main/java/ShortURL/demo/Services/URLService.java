package ShortURL.demo.Services;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

import org.springframework.stereotype.Service;

import ShortURL.demo.Entity.URLEntity;
import ShortURL.demo.Repos.URLRepo;

@Service
public class URLService {

    private static final String allchar = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final int len = 6;
    private URLRepo urlRepo;

    public URLService(URLRepo urlRepo) {
        this.urlRepo = urlRepo;
    }

    public URLEntity addURL(String url) {
        String shortcode = genrateshortcode();

        URLEntity urlEntity = new URLEntity();
        urlEntity.setUrl(url);
        urlEntity.setShortUrl(shortcode);
        urlEntity.setCreatedAt(LocalDateTime.now());
        urlEntity.setUpdatedAt(LocalDateTime.now());

        return urlRepo.save(urlEntity);
    }

    public List<URLEntity> getAll() {
        return urlRepo.findAll();
    }

    public URLEntity getURL(String shortUrl) {
        URLEntity url = urlRepo.findByShortUrl(shortUrl).orElse(null);
        if (url == null) {
            throw new RuntimeException("URL not found");
        }
        return url;
    }

    public String deleteByID(Long id) {

        urlRepo.deleteById(id);
        return "URL deleted successfully";
    }

    public URLEntity updateURL(String shortUrl, String newUrl) {

        URLEntity urlEntity = urlRepo.findByShortUrl(shortUrl).orElse(null);
        if (urlEntity == null) {
            throw new RuntimeException("URL not found");
        }
        urlEntity.setUrl(newUrl);
        urlEntity.setUpdatedAt(LocalDateTime.now());
        return urlRepo.save(urlEntity);

    }

    public String genrateshortcode() {
        Random random = new Random();
        String str = new String();
        int attempts = 0;
        while (true) {

            StringBuilder src = new StringBuilder();

            for (int i = 0; i < len; i++) {
                src.append(allchar.charAt(random.nextInt(allchar.length())));
            }
            str = src.toString();
            attempts++;
            if (urlRepo.findByShortUrl(str) == null) {
                break;
            }

            if (attempts > 10000) {
                throw new RuntimeException("Unable to generate unique short code");
            }
            break;

        }

        return str;
    }

}
