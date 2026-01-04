package ShortURL.demo.Controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ShortURL.demo.Services.URLService;

@RestController
@RequestMapping("/url")
@CrossOrigin("http://localhost:5173/")
public class UrlControllers {

    private URLService urlService;

    public UrlControllers(URLService urlService) {
        this.urlService = urlService;
    }

    @PostMapping("/shorten")
    public ResponseEntity<?> shortenURL(@RequestBody String url) {

        return new ResponseEntity<>(urlService.addURL(url), HttpStatus.OK);
    }

    @GetMapping()
    public ResponseEntity<?> getAllURL() {

        return new ResponseEntity<>(urlService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{shortUrl}")
    public ResponseEntity<?> getURL(@PathVariable String shortUrl) {

        return new ResponseEntity<>(urlService.getURL(shortUrl), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteURL(@PathVariable Long id) {

        return new ResponseEntity<>(urlService.deleteByID(id), HttpStatus.OK);
    }

    @PutMapping("/{shortUrl}")
    public ResponseEntity<?> updateURL(@PathVariable String shortUrl,
            @RequestBody String newUrl) {

        return new ResponseEntity<>(urlService.updateURL(shortUrl, newUrl),
                HttpStatus.OK);
    }

}
