package be.skenteridis.restaurant.service;

import be.skenteridis.restaurant.model.MenuItem;
import be.skenteridis.restaurant.model.Restaurant;
import be.skenteridis.restaurant.repository.MenuItemRepository;
import be.skenteridis.restaurant.repository.RestaurantRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestaurantService {
    private final RestaurantRepository restaurantRepository;
    private final MenuItemRepository menuItemRepository;
    public RestaurantService(RestaurantRepository restaurantRepository, MenuItemRepository menuItemRepository) {
        this.restaurantRepository = restaurantRepository;
        this.menuItemRepository = menuItemRepository;
    }
    public List<Restaurant> getRestaurants() {
        return restaurantRepository.findAll();
    }
    public Restaurant addRestaurant(Restaurant restaurant) {
        return restaurantRepository.save(restaurant);
    }
    public MenuItem addMenuItem(Long restaurantId, MenuItem menuItem) {
        Restaurant restaurant = restaurantRepository.findById(restaurantId).orElse(null);
        if(restaurant == null) return null;
        restaurant.addMenuItem(menuItem);
        return menuItemRepository.save(menuItem);
    }
    public List<MenuItem> getMenuItemsByRestaurantId(Long id) {
        Restaurant restaurant = restaurantRepository.findById(id).orElse(null);
        return restaurant == null ? null : restaurant.getMenuItems();
    }
    public boolean removeItem(Long restaurantId, Long id) {
        Restaurant restaurant = restaurantRepository.findById(restaurantId).orElse(null);
        if(restaurant == null) return false;
        MenuItem item = menuItemRepository.findById(id).orElse(null);
        if(item == null) return false;
        restaurant.removeMenuItem(item);
        menuItemRepository.delete(item);
        return true;
    }
}
