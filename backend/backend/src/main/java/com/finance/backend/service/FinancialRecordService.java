package com.finance.backend.service;

import com.finance.backend.dto.request.FinancialRecordRequest;
import com.finance.backend.dto.response.FinancialRecordResponse;
import com.finance.backend.model.FinancialRecord;
import com.finance.backend.model.User;
import com.finance.backend.model.enums.TransactionType;
import com.finance.backend.repository.FinancialRecordRepository;
import com.finance.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FinancialRecordService {

    private final FinancialRecordRepository recordRepository;
    private final UserRepository userRepository;

    public FinancialRecordResponse create(FinancialRecordRequest request) {
        User currentUser = getCurrentUser();

        FinancialRecord record = FinancialRecord.builder()
                .amount(request.getAmount())
                .type(TransactionType.valueOf(request.getType().toUpperCase()))
                .category(request.getCategory())
                .date(request.getDate())
                .notes(request.getNotes())
                .createdBy(currentUser)
                .build();

        return toResponse(recordRepository.save(record));
    }

    public List<FinancialRecordResponse> getAll() {
        return recordRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public FinancialRecordResponse getById(Long id) {
        return toResponse(recordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found")));
    }

    public FinancialRecordResponse update(Long id, FinancialRecordRequest request) {
        FinancialRecord record = recordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found"));

        record.setAmount(request.getAmount());
        record.setType(TransactionType.valueOf(request.getType().toUpperCase()));
        record.setCategory(request.getCategory());
        record.setDate(request.getDate());
        record.setNotes(request.getNotes());

        return toResponse(recordRepository.save(record));
    }

    public void delete(Long id) {
        recordRepository.deleteById(id);
    }

    public List<FinancialRecordResponse> getByType(String type) {
        return recordRepository.findByType(TransactionType.valueOf(type.toUpperCase()))
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public List<FinancialRecordResponse> getByCategory(String category) {
        return recordRepository.findByCategory(category)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    private User getCurrentUser() {
        String username = SecurityContextHolder.getContext()
                .getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public FinancialRecordResponse toResponse(FinancialRecord record) {
        FinancialRecordResponse response = new FinancialRecordResponse();
        response.setId(record.getId());
        response.setAmount(record.getAmount());
        response.setType(record.getType().name());
        response.setCategory(record.getCategory());
        response.setDate(record.getDate());
        response.setNotes(record.getNotes());
        response.setCreatedBy(record.getCreatedBy() != null ?
                record.getCreatedBy().getUsername() : null);
        return response;
    }
}