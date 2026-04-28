package com.handloom.handloombackend.controller;

import com.handloom.handloombackend.entity.Feedback;
import com.handloom.handloombackend.repository.FeedbackRepository;
import com.handloom.handloombackend.repository.ProductRepository;
import com.handloom.handloombackend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/feedback")
@CrossOrigin(origins = "http://localhost:5173")
public class FeedbackController {

    @Autowired
    private FeedbackRepository feedbackRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductRepository productRepository;

    @PostMapping("/buyer/{buyerId}/product/{productId}")
    public Feedback addFeedback(
            @PathVariable Long buyerId,
            @PathVariable Long productId,
            @RequestBody Feedback feedback
    ) {
        var buyer = userRepository.findById(buyerId)
                .orElseThrow(() -> new RuntimeException("Buyer not found"));

        var product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        feedback.setBuyer(buyer);
        feedback.setProduct(product);
        feedback.setFeedbackDate(LocalDateTime.now());

        return feedbackRepository.save(feedback);
    }

    @GetMapping
    public List<Feedback> getFeedback() {
        return feedbackRepository.findAll();
    }

    @DeleteMapping("/{id}")
    public String deleteFeedback(@PathVariable Long id) {
        feedbackRepository.deleteById(id);
        return "Feedback deleted successfully";
    }
}