package edu.lab.food;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class MenuController {
  private final List<Map<String,Object>> menu = new CopyOnWriteArrayList<>(List.of(
    Map.of("id",1,"name","Margherita Pizza","price",249),
    Map.of("id",2,"name","Veg Burger","price",129),
    Map.of("id",3,"name","Pasta Alfredo","price",199)));

  @GetMapping("/menu")
  public List<Map<String,Object>> menu(@RequestParam(name = "delayMs", defaultValue = "0") long delayMs) throws InterruptedException {
    if (delayMs > 0) {
      Thread.sleep(Math.min(delayMs, 10000));
    }
    return menu;
  }

  @PostMapping("/orders")
  public Map<String,Object> order(@RequestBody Map<String,Object> body) {
    return Map.of("message","Demo order received","orderId","FOOD-"+System.currentTimeMillis(),"items",body.getOrDefault("items",List.of()));
  }

  @GetMapping("/slow")
  public Map<String,Object> slow(@RequestParam(name = "delayMs", defaultValue = "1500") long delayMs) throws InterruptedException {
    long bounded = Math.min(Math.max(delayMs, 0), 10000);
    Thread.sleep(bounded);
    return Map.of("status", "delayed", "delayMs", bounded);
  }

  @GetMapping("/error-test")
  public ResponseEntity<Map<String,String>> errorTest() {
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
      .body(Map.of("status", "error", "message", "Simulated 500 error for monitoring verification"));
  }

  @GetMapping("/health")
  public Map<String,String> health() { return Map.of("status","ok"); }
}

@RestController
class HealthController {
  @GetMapping("/health")
  public Map<String,String> health() { return Map.of("status","ok"); }
}
