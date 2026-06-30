package com.rahul.sdet.aut.controller;

import com.rahul.sdet.aut.dto.TestRecordDto;
import com.rahul.sdet.aut.service.TestRecordService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * Server-rendered UI for the Test Data Portal. Kept deliberately simple (Thymeleaf,
 * no JS framework) so Playwright locators are stable and the focus stays on
 * automation architecture rather than fighting a complex SPA.
 */
@Controller
@RequestMapping("/ui")
public class UiController {

    private final TestRecordService service;

    public UiController(TestRecordService service) {
        this.service = service;
    }

    @GetMapping("/records")
    public String listRecords(Model model, @RequestParam(required = false) String status) {
        model.addAttribute("records", status != null ? service.findByStatus(status) : service.findAll());
        model.addAttribute("statusFilter", status);
        return "records-list";
    }

    @GetMapping("/records/new")
    public String newRecordForm(Model model) {
        model.addAttribute("record", new TestRecordDto());
        return "record-form";
    }

    @PostMapping("/records")
    public String createRecord(@ModelAttribute TestRecordDto record) {
        service.create(record);
        return "redirect:/ui/records";
    }

    @GetMapping("/records/{id}/edit")
    public String editRecordForm(@PathVariable Long id, Model model) {
        model.addAttribute("record", service.findById(id));
        return "record-form";
    }

    @PostMapping("/records/{id}")
    public String updateRecord(@PathVariable Long id, @ModelAttribute TestRecordDto record) {
        service.update(id, record);
        return "redirect:/ui/records";
    }

    @PostMapping("/records/{id}/delete")
    public String deleteRecord(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/ui/records";
    }
}
