package com.rahul.sdet.aut.service;

import com.rahul.sdet.aut.domain.TestRecord;
import com.rahul.sdet.aut.dto.TestRecordDto;
import com.rahul.sdet.aut.exception.RecordNotFoundException;
import com.rahul.sdet.aut.repository.TestRecordRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TestRecordService {

    private final TestRecordRepository repository;

    public TestRecordService(TestRecordRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<TestRecordDto> findAll() {
        return repository.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public TestRecordDto findById(Long id) {
        TestRecord record = repository.findById(id)
                .orElseThrow(() -> new RecordNotFoundException(id));
        return toDto(record);
    }

    @Transactional
    public TestRecordDto create(TestRecordDto dto) {
        TestRecord entity = new TestRecord(
                dto.getRecordName(),
                dto.getStatus() != null ? dto.getStatus() : "PENDING",
                dto.getDescription(),
                dto.getOwner()
        );
        TestRecord saved = repository.save(entity);
        return toDto(saved);
    }

    @Transactional
    public TestRecordDto update(Long id, TestRecordDto dto) {
        TestRecord existing = repository.findById(id)
                .orElseThrow(() -> new RecordNotFoundException(id));
        existing.setRecordName(dto.getRecordName());
        existing.setDescription(dto.getDescription());
        existing.setOwner(dto.getOwner());
        if (dto.getStatus() != null) {
            existing.setStatus(dto.getStatus());
        }
        TestRecord saved = repository.save(existing);
        return toDto(saved);
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RecordNotFoundException(id);
        }
        repository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<TestRecordDto> findByStatus(String status) {
        return repository.findByStatus(status).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<TestRecordDto> search(String keyword) {
        return repository.searchByName(keyword).stream().map(this::toDto).toList();
    }

    private TestRecordDto toDto(TestRecord r) {
        return new TestRecordDto(
                r.getId(), r.getRecordName(), r.getStatus(), r.getDescription(),
                r.getOwner(), r.getCreatedAt(), r.getUpdatedAt()
        );
    }
}
