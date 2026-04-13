package edu.pzks.opensource.dish;


/*
@author   AlexAT
@project   websecurity
@class  DishRestController
@version  1.0.0
@since 18.03.2025 - 16.56
*/

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/dishes")
@RequiredArgsConstructor
public class DishRestController {
    private final DishService dishService;

    @GetMapping
    @PreAuthorize("hasAnyRole('client_user', 'client_admin')")
    public List<Dish> getAll() {
        return dishService.getAll();
    }


    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('client_user', 'client_admin')")
    public Dish showOneById(@PathVariable String id) {
        return dishService.getById(id);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('client_admin', 'client_superadmin')")
    public Dish insert(@RequestBody Dish Dish) {
        return dishService.create(Dish);
    }

    @PostMapping("/many")
    @PreAuthorize("hasAnyRole('client_admin', 'client_superadmin')")
    public List<Dish> insertMultiple(@RequestBody List<Dish> dishes) {
        return dishService.createMany(dishes);
    }

    @PutMapping
    @PreAuthorize("hasAnyRole('client_admin', 'client_superadmin')")
    public Dish edit(@RequestBody Dish Dish) {
        return dishService.update(Dish);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('client_superadmin')")
    public void delete(@PathVariable String id) {
        dishService.delById(id);
    }

    @DeleteMapping("/clear-all")
    @PreAuthorize("hasAnyRole('client_superadmin')")
    public void clearAllDishes() {
        dishService.deleteAll();
    }

    // lab2. endpoints for req
    @GetMapping("/category/{category}")
    @PreAuthorize("hasAnyRole('client_user', 'client_admin', 'client_superadmin')")
    public List<Dish> getDishByCategory(@PathVariable String category) {
        return dishService.getByCategory(category);
    }

    @GetMapping("/most-expensive")
    @PreAuthorize("hasAnyRole('client_admin', 'client_superadmin')")
    public Dish getMostExpensiveMeal() {
        return dishService.getMostExpensive();
    }

    @GetMapping("/low-calorie/{maxCalories}")
    @PreAuthorize("hasAnyRole('client_admin', 'client_superadmin')")
    public List<Dish> getLowCalorieMeals(@PathVariable int maxCalories) {
        return dishService.getByCaloriesLowerThan(maxCalories);
    }
}
