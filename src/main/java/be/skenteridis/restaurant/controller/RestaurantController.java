package be.skenteridis.restaurant.controller;

import be.skenteridis.restaurant.model.MenuItem;
import be.skenteridis.restaurant.model.Restaurant;
import be.skenteridis.restaurant.service.RestaurantService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/restaurants")
public class RestaurantController {
    private final RestaurantService service;
    public RestaurantController(RestaurantService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<?> getAllRestaurants() {
        List<Restaurant> restaurants = service.getRestaurants();
        return restaurants.isEmpty() ? ResponseEntity.noContent().build()
                : ResponseEntity.ok(restaurants);
    }
    @PostMapping
    public ResponseEntity<?> addRestaurant(@RequestBody Restaurant restaurant) {
        return ResponseEntity.ok(service.addRestaurant(restaurant));
    }
    @GetMapping("/{id}/menu")
    public ResponseEntity<?> getMenuItems(@PathVariable Long id) {
        List<MenuItem> items = service.getMenuItemsByRestaurantId(id);
        return items == null ? ResponseEntity.status(404).body("Restaurant not found!") :
                (items.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(items));
    }
    @PostMapping("/{id}/menu")
    public ResponseEntity<?> addMenuItem(@PathVariable Long id, @RequestBody MenuItem item) {
        MenuItem resultItem = service.addMenuItem(id, item);
        return resultItem == null ? ResponseEntity.status(404).body("Restaurant not found!")
                : ResponseEntity.ok(resultItem);
    }
    @DeleteMapping("/{restaurantId}/menu/{menuItemId}")
    public ResponseEntity<?> removeMenuItem(@PathVariable Long restaurantId, @PathVariable Long menuItemId) {
        return service.removeItem(restaurantId, menuItemId) ? ResponseEntity.ok("Item removed successfully!")
                : ResponseEntity.status(404).body("Restaurant or Item not found!");
    }
}
