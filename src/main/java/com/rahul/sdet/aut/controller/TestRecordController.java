package com.rahul.sdet.aut.controller;

import com.rahul.sdet.aut.dto.TestRecordDto;
import com.rahul.sdet.aut.service.TestRecordService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/records")
public class TestRecordController {

    private final TestRecordService service;

    public TestRecordController(TestRecordService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<TestRecordDto>> getAll(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String search
    ) {
        if (status != null) {
            return ResponseEntity.ok(service.findByStatus(status));
        }
        if (search != null) {
            return ResponseEntity.ok(service.search(search));
        }
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TestRecordDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<TestRecordDto> create(@Valid @RequestBody TestRecordDto dto) {
        TestRecordDto created = service.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TestRecordDto> update(@PathVariable Long id, @Valid @RequestBody TestRecordDto dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
