package com.example.lostandfound.controller;

import com.example.lostandfound.model.Request;
import com.example.lostandfound.model.RequestStatus;
import com.example.lostandfound.repository.RequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/requests")
public class RequestController {
    @Autowired
    private RequestRepository requestRepository;

    @GetMapping
    public List<Request> all() { return requestRepository.findAll(); }

    @PostMapping
    public Request create(@RequestBody Request r) {
        r.setStatus(RequestStatus.PENDING);
        r.setRequestedAt(LocalDateTime.now());
        return requestRepository.save(r);
    }

    @PutMapping("/{id}/approve")
    public Request approve(@PathVariable Long id) {
        Request r = requestRepository.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
        r.setStatus(RequestStatus.APPROVED);
        return requestRepository.save(r);
    }

    @PutMapping("/{id}/reject")
    public Request reject(@PathVariable Long id) {
        Request r = requestRepository.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
        r.setStatus(RequestStatus.REJECTED);
        return requestRepository.save(r);
    }
}
