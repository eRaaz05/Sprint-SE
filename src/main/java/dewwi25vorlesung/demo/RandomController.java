package dewwi25vorlesung.demo;

import java.util.concurrent.ThreadLocalRandom;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RandomController {

    @GetMapping("/random")
    public ResponseEntity<Integer> getRandomNumber() {
        int value = ThreadLocalRandom.current().nextInt();
        return ResponseEntity.ok(value);
    }
}
