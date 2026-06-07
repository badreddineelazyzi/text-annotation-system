package com.nlp.annotation.controller;

import com.nlp.annotation.domain.entity.Dataset;
import com.nlp.annotation.service.DatasetService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Admin-scoped controller for dataset management.
 * All endpoints are protected under /admin/** by Spring Security.
 */
@Controller
@RequestMapping("/admin/datasets")
@RequiredArgsConstructor
public class DatasetController {

    private final DatasetService datasetService;

    // ── List ────────────────────────────────────────────────
    @GetMapping
    public String listDatasets(Model model) {
        model.addAttribute("datasets", datasetService.getDatasetsList());
        return "datasets/list";
    }

    // ── Create (show form) ─────────────────────────────────
    @GetMapping("/create")
    public String showCreateForm() {
        return "datasets/create";
    }

    // ── Create (process form) ──────────────────────────────
    @PostMapping("/create")
    public String createDataset(@RequestParam String name,
                                @RequestParam(required = false) String description,
                                @RequestParam String classesList,
                                @RequestParam("file") MultipartFile file,
                                RedirectAttributes redirectAttributes) {
        try {
            datasetService.createDataset(name, description, classesList, file);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Dataset '" + name + "' created successfully!");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/admin/datasets/create";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Failed to upload file: " + e.getMessage());
            return "redirect:/admin/datasets/create";
        }
        return "redirect:/admin/datasets";
    }

    // ── Detail ──────────────────────────────────────────────
    @GetMapping("/{id}")
    public String datasetDetail(@PathVariable Long id,
                                @RequestParam(defaultValue = "0") int page,
                                @RequestParam(defaultValue = "20") int size,
                                Model model,
                                RedirectAttributes redirectAttributes) {
        Dataset dataset = datasetService.findById(id).orElse(null);
        if (dataset == null) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Dataset not found with id: " + id);
            return "redirect:/admin/datasets";
        }
        model.addAttribute("dataset", dataset);
        model.addAttribute("textPairs", datasetService.getTextPairsPage(id, page, size));
        model.addAttribute("annotatorProgress", datasetService.getAnnotatorProgress(id));
        return "datasets/detail";
    }

    // ── Unassign annotator ──────────────────────────────────
    @PostMapping("/{id}/unassign/{annotatorId}")
    public String unassignAnnotator(@PathVariable Long id,
                                    @PathVariable Long annotatorId,
                                    RedirectAttributes redirectAttributes) {
        datasetService.unassignAnnotator(id, annotatorId);
        redirectAttributes.addFlashAttribute("successMessage",
                "Annotator unassigned successfully. Existing annotations are preserved.");
        return "redirect:/admin/datasets/" + id;
    }

    // ── Delete ──────────────────────────────────────────────
    @PostMapping("/delete/{id}")
    public String deleteDataset(@PathVariable Long id,
                                RedirectAttributes redirectAttributes) {
        try {
            datasetService.deleteDataset(id);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Dataset deleted successfully along with all associated data.");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Failed to delete dataset: " + e.getMessage());
        }
        return "redirect:/admin/datasets";
    }
}
