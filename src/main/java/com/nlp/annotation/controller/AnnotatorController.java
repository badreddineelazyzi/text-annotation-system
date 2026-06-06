package com.nlp.annotation.controller;

import com.nlp.annotation.domain.entity.User;
import com.nlp.annotation.service.AnnotatorService;
import com.nlp.annotation.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Admin-scoped controller for annotator account management.
 * All endpoints are protected under /admin/** by Spring Security.
 */
@Controller
@RequestMapping("/admin/annotators")
@RequiredArgsConstructor
public class AnnotatorController {

    private final AnnotatorService annotatorService;
    private final UserService userService;

    // ── List ────────────────────────────────────────────────
    @GetMapping
    public String listAnnotators(Model model) {
        model.addAttribute("annotators", annotatorService.getAnnotatorsList());
        return "annotators/list";
    }

    // ── Add (show form) ────────────────────────────────────
    @GetMapping("/add")
    public String showAddForm() {
        return "annotators/add";
    }

    // ── Add (process form) ─────────────────────────────────
    @PostMapping("/add")
    public String addAnnotator(@RequestParam String username,
                               @RequestParam String email,
                               @RequestParam String password,
                               RedirectAttributes redirectAttributes) {
        try {
            userService.createAnnotator(username, password, email);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Annotator '" + username + "' created successfully!");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/admin/annotators/add";
        }
        return "redirect:/admin/annotators";
    }

    // ── Edit (show form) ───────────────────────────────────
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model,
                               RedirectAttributes redirectAttributes) {
        User user = userService.findById(id).orElse(null);
        if (user == null) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Annotator not found with id: " + id);
            return "redirect:/admin/annotators";
        }
        model.addAttribute("annotator", user);
        return "annotators/edit";
    }

    // ── Edit (process form) ────────────────────────────────
    @PostMapping("/edit/{id}")
    public String editAnnotator(@PathVariable Long id,
                                @RequestParam String username,
                                @RequestParam String email,
                                @RequestParam(required = false) String password,
                                RedirectAttributes redirectAttributes) {
        try {
            userService.updateAnnotator(id, username, email, password);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Annotator '" + username + "' updated successfully!");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/admin/annotators/edit/" + id;
        }
        return "redirect:/admin/annotators";
    }

    // ── Delete ─────────────────────────────────────────────
    @PostMapping("/delete/{id}")
    public String deleteAnnotator(@PathVariable Long id,
                                  RedirectAttributes redirectAttributes) {
        try {
            userService.deleteAnnotator(id);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Annotator deleted successfully.");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/admin/annotators";
    }
}
