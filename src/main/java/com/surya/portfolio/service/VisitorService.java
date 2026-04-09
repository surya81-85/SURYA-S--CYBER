package com.surya.portfolio.service;

import org.springframework.stereotype.Service;

import com.surya.portfolio.model.Visitor;
import com.surya.portfolio.repository.VisitorRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VisitorService {

    private final VisitorRepository visitorRepository;

    public long trackAndGet() {
        Visitor visitor = visitorRepository.findById("counter")
            .orElse(new Visitor());
        visitor.setCount(visitor.getCount() + 1);
        visitorRepository.save(visitor);
        return visitor.getCount();
    }
}