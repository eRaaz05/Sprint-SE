package dewwi25vorlesung.demo;

import java.util.concurrent.ThreadLocalRandom;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import dewwi25vorlesung.demo.api.RandomControllerApi;

@RestController
public class RandomController implements RandomControllerApi {

    @Override
    public ResponseEntity<Integer> getRandomNumber() {
        int value = ThreadLocalRandom.current().nextInt();
        return ResponseEntity.ok(value);
    }
}
