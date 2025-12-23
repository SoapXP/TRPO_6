package org.example.controller;

import org.example.model.*;
import org.example.repository.CategoryRepository;
import org.example.repository.UserRepository;

import org.example.repository.TeaItemRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;

import java.util.Optional;

@Controller
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;

    private final TeaItemRepository teaitemRepository;
    private final CategoryRepository categoryRepository;

    // Страница входа
    @GetMapping("/")
    public String loginPage(@RequestParam(value = "error", required = false) String error, Model model) {
        return "login";
    }

    // Страница регистрации
    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    // Обработка регистрации
    @PostMapping("/register")
    public String register(@RequestParam String name, @RequestParam String pass, @RequestParam String mail, Model model) {
        boolean userExists = userRepo.findByName(name).isPresent();

        if (userExists) {
            model.addAttribute("error", "Пользователь с таким именем уже существует");
            return "register";
        }

        UserEntity user = new UserEntity();
        user.setName(name);
        user.setPassword(passwordEncoder.encode(pass));
        user.setEmail(mail);
        user.setRole("USER");
        userRepo.resetAutoIncrement();
        userRepo.save(user);

        return "redirect:/login";
    }

    // Страница приветствия после входа
    @GetMapping("/welcome")
    public String userDashboard(HttpSession session, Model model) {
        String userName = (String) session.getAttribute("userName");
        model.addAttribute("userName", userName);
        model.addAttribute("hardware", teaitemRepository.findByDeletedFalse());
        model.addAttribute("software", categoryRepository.findByDeletedFalse());
        return "welcome";
    }

    @GetMapping("/admin")
    public String adminDashboard(HttpSession session, Model model) {
        String userName = (String) session.getAttribute("userName");
        model.addAttribute("userName", userName);
        model.addAttribute("hardware", teaitemRepository.findByDeletedFalse());
        model.addAttribute("software", categoryRepository.findByDeletedFalse());
        return "admin";
    }

    // Выход из системы
    @PostMapping("/logout")
    public String logout(HttpSession session) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null) {
            new SecurityContextLogoutHandler().logout(null, null, auth);
        }
        session.invalidate();
        return "redirect:/login?logout=true";
    }



    //_____________________________________Categoty___________________________________


    //Изменение разделов
    @GetMapping("/edit-category/{id}")
    public String editSectionForm(@PathVariable Integer id, Model model) {
        Optional<CategoryEntity> category = categoryRepository.findById(id);
        if (category.isPresent()) {
            model.addAttribute("category", category.get());
            return "edit-category";
        } else {
            return "redirect:/admin";
        }
    }

    @PostMapping("/edit-category/{id}")
    public String editSection(@PathVariable Integer id, @ModelAttribute CategoryEntity categoryDetails) {
        return categoryRepository.findById(id).map(category -> {
            category.setCategoryName(categoryDetails.getCategoryName());
            categoryRepository.save(category);
            return "redirect:/admin";
        }).orElseGet(() -> "redirect:/admin");
    }

    //Добавление разделов
    @GetMapping("/add-category")
    public String addSectionForm(Model model) {
        model.addAttribute("category", new CategoryEntity());
        return "add-category";
    }

    @PostMapping("/add-category")
    public String addSection(@ModelAttribute CategoryEntity category) {
        categoryRepository.save(category);
        return "redirect:/admin";
    }

    // Удаление секции через установку флага deleted
    @GetMapping("/delete-category/{id}")
    public String deleteSection2(@PathVariable Integer id) {
        return categoryRepository.findById(id).map(category -> {
            category.setDeleted(true); // Устанавливаем флаг удаления
            categoryRepository.save(category);
            return "redirect:/admin";
        }).orElseGet(() -> "redirect:/admin");
    }

    //_____________________________________teaitem___________________________________

    @GetMapping("/edit-teaitem/{id}")
    public String editTeaItemForm(@PathVariable Integer id, Model model) {
        Optional<TeaItemEntity> teaitem = teaitemRepository.findById(id);
        if (teaitem.isPresent()) {
            model.addAttribute("teaitem", teaitem.get());
            return "edit-teaitem";
        } else {
            return "redirect:/admin";
        }
    }

    @PostMapping("/edit-teaitem/{id}")
    public String editTeaItem(@PathVariable Integer id, @ModelAttribute TeaItemEntity teaitemDetails) {
        return teaitemRepository.findById(id).map(teaitem -> {
            teaitem.setTeaitenName(teaitemDetails.getTeaitenName());
            teaitem.setCategoryId(teaitemDetails.getCategoryId());
            teaitemRepository.save(teaitem);
            return "redirect:/admin";
        }).orElseGet(() -> "redirect:/admin");
    }

    @GetMapping("/add-teaitem")
    public String addTeaItemForm(Model model) {
        model.addAttribute("teaitem", new TeaItemEntity());
        return "add-teaitem";
    }

    @PostMapping("/add-teaitem")
    public String addTeaItem(@ModelAttribute TeaItemEntity teaitem, Model model) {
        // Проверяем, существует ли секция с указанным ID
        if (!categoryRepository.existsById(teaitem.getCategoryId())) {
            model.addAttribute("error", "Section with ID " + teaitem.getCategoryId() + " does not exist.");
            return "add-teaitem"; // Возвращаемся на страницу добавления продукта с сообщением об ошибке
        }

        // Если секция существует, сохраняем продукт
        teaitemRepository.save(teaitem);
        return "redirect:/admin";
    }

    @GetMapping("/delete-teaitem/{id}")
    public String deleteTeaItem(@PathVariable Integer id) {
        return teaitemRepository.findById(id).map(teaitem -> {
            teaitem.setDeleted(true); // Устанавливаем флаг удаления
            teaitemRepository.save(teaitem);
            return "redirect:/admin";
        }).orElseGet(() -> "redirect:/admin");
    }
    
}
