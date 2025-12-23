package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.repository.CategoryRepository;
import org.example.repository.TeaItemRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.example.model.TeaItemEntity;
import org.example.model.CategoryEntity;

import java.util.List;
import java.util.Optional;

import org.example.model.UserEntity;

import org.example.repository.UserRepository;


@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ApiController {

    private final UserRepository userRepository;

    private final TeaItemRepository teaitemRepository;
    private final CategoryRepository categoryRepository;


    //_______________________________________________

    // Create a new user
    @PostMapping("/users")
    public UserEntity createUser(@RequestBody UserEntity user) {
        return userRepository.save(user);
    }

    // Get all users
    @GetMapping("/users")
    public List<UserEntity> getAllUsers() {
        return userRepository.findAll();
    }

    // Get a single user by ID
    @GetMapping("/users/{id}")
    public ResponseEntity<UserEntity> getUserById(@PathVariable Integer id) {
        Optional<UserEntity> user = userRepository.findById(id);
        return user.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Update an existing user
    @PutMapping("/users/{id}")
    public ResponseEntity<UserEntity> updateUser(@PathVariable Integer id, @RequestBody UserEntity userDetails) {
        return userRepository.findById(id).map(user -> {
            user.setName(userDetails.getName());
            user.setPassword(userDetails.getPassword());
            user.setEmail(userDetails.getEmail());
            return ResponseEntity.ok(userRepository.save(user));
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Delete a user
    @DeleteMapping("/users/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Integer id) {
        return userRepository.findById(id).map(user -> {
            userRepository.delete(user);
            return ResponseEntity.ok().<Void>build();
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }


    //________________________________________________Periphery________________________________________

    // Create a new teaitem
    @PostMapping("/teaitem")
    public TeaItemEntity createPeriphery(@RequestBody TeaItemEntity teaitem) {
        return teaitemRepository.save(teaitem);
    }

    // Get all teaitems
    @GetMapping("/teaitem")
    public List<TeaItemEntity> getAllPeriphery() {
        return teaitemRepository.findAll();
    }

    // Get a single teaitem by ID
    @GetMapping("/teaitem/{id}")
    public ResponseEntity<TeaItemEntity> getPeripheryById(@PathVariable Integer id) {
        Optional<TeaItemEntity> teaitem = teaitemRepository.findById(id);
        return teaitem.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Update an existing teaitem
    @PutMapping("/teaitem/{id}")
    public ResponseEntity<TeaItemEntity> updatePeriphery(@PathVariable Integer id, @RequestBody TeaItemEntity teaitemDetails) {
        return teaitemRepository.findById(id).map(teaitem -> {
            teaitem.setTeaitenName(teaitemDetails.getTeaitenName());
            teaitem.setCategoryId(teaitemDetails.getCategoryId());
            return ResponseEntity.ok(teaitemRepository.save(teaitem));
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Delete a teaitem
    @DeleteMapping("/teaitem/{id}")
    public ResponseEntity<Void> deletePeriphery(@PathVariable Integer id) {
        return teaitemRepository.findById(id).map(teaitem -> {
            teaitemRepository.delete(teaitem);
            return ResponseEntity.ok().<Void>build();
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    //____________________________________________________

    // Create a new category
    @PostMapping("/category")
    public CategoryEntity createCategory(@RequestBody CategoryEntity category) {
        return categoryRepository.save(category);
    }

    // Get all category
    @GetMapping("/category")
    public List<CategoryEntity> getAllCategorys() {
        return categoryRepository.findAll();
    }

    // Get a single category by ID
    @GetMapping("/category/{id}")
    public ResponseEntity<CategoryEntity> getCategoryById(@PathVariable Integer id) {
        Optional<CategoryEntity> category = categoryRepository.findById(id);
        return category.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Update an existing category
    @PutMapping("/category/{id}")
    public ResponseEntity<CategoryEntity> updateCategory(@PathVariable Integer id, @RequestBody CategoryEntity categoryDetails) {
        return categoryRepository.findById(id).map(category -> {
            category.setCategoryName(categoryDetails.getCategoryName());
            return ResponseEntity.ok(categoryRepository.save(category));
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Delete a category
    @DeleteMapping("/category/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Integer id) {
        return categoryRepository.findById(id).map(category -> {
            categoryRepository.delete(category);
            return ResponseEntity.ok().<Void>build();
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

}
