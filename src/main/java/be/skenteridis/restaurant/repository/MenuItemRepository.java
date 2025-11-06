package be.skenteridis.restaurant.repository;

import be.skenteridis.restaurant.model.MenuItem;
import be.skenteridis.restaurant.model.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {}
