package proj.example.dem.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import proj.example.dem.model.AIMatchingScore;
import proj.example.dem.service.AIMatchingScoreService;

import java.util.List;

@RestController
@RequestMapping("/api/aimatchingscore")
public class AIMatchingScoreController {

    private final AIMatchingScoreService aiMatchingScoreService;

    public AIMatchingScoreController(AIMatchingScoreService aiMatchingScoreService) {
        this.aiMatchingScoreService = aiMatchingScoreService;
    }

    // Get all AI Matching Scores
    @GetMapping("/get")
    public List<AIMatchingScore> getAllAIMatchingScores() {
        return aiMatchingScoreService.getAllAIMatchingScores();
    }

    // Get AI Matching Score by ID
    @GetMapping("/{id}")
    public ResponseEntity<AIMatchingScore> getAIMatchingScoreById(@PathVariable Long id) {
        AIMatchingScore score = aiMatchingScoreService.getAIMatchingScoreById(id);
        return ResponseEntity.ok(score);
    }

    // Create a new AI Matching Score (without ID in request body)
    @PostMapping("/post")
    public ResponseEntity<AIMatchingScore> createAIMatchingScore(@RequestBody AIMatchingScore aiMatchingScore) {
        AIMatchingScore newScore = aiMatchingScoreService.createAIMatchingScore(aiMatchingScore);
        return ResponseEntity.ok(newScore);
    }

    // Update an existing AI Matching Score
    @PutMapping("/{id}")
    public ResponseEntity<AIMatchingScore> updateAIMatchingScore(@PathVariable Long id, @RequestBody AIMatchingScore updatedScore) {
        AIMatchingScore updated = aiMatchingScoreService.updateAIMatchingScore(id, updatedScore);
        return ResponseEntity.ok(updated);
    }

    // Delete an AI Matching Score
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAIMatchingScore(@PathVariable Long id) {
        aiMatchingScoreService.deleteAIMatchingScore(id);
        return ResponseEntity.noContent().build();
    }
}
