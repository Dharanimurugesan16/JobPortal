package proj.example.dem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import proj.example.dem.model.AIMatchingScore;
import proj.example.dem.repository.AIMatchingScoreRepository;

import java.util.List;

@Service
public class AIMatchingScoreService {

    @Autowired
    private final AIMatchingScoreRepository aiMatchingScoreRepository;
    public AIMatchingScoreService(AIMatchingScoreRepository aiMatchingScoreRepository) {
        this.aiMatchingScoreRepository = aiMatchingScoreRepository;
    }

    public AIMatchingScore createAIMatchingScore(AIMatchingScore aiMatchingScore) {
        return aiMatchingScoreRepository.save(aiMatchingScore);
    }

    public List<AIMatchingScore> getAllAIMatchingScores() {
        return aiMatchingScoreRepository.findAll();
    }

    
    public AIMatchingScore getAIMatchingScoreById(Long id) {
        return aiMatchingScoreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("AI Matching Score not found"));
    }

    // Update an existing AIMatchingScore
    public AIMatchingScore updateAIMatchingScore(Long id, AIMatchingScore updatedScore) {
        AIMatchingScore existingScore = aiMatchingScoreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("AI Matching Score not found"));

        existingScore.setMatchScore(updatedScore.getMatchScore());
        existingScore.setMissingSkills(updatedScore.getMissingSkills());
        existingScore.setSuggestedCourses(updatedScore.getSuggestedCourses());

        return aiMatchingScoreRepository.save(existingScore);
    }

    // Delete AIMatchingScore by ID
    public void deleteAIMatchingScore(Long id) {
        if (!aiMatchingScoreRepository.existsById(id)) {
            throw new RuntimeException("AI Matching Score not found");
        }
        aiMatchingScoreRepository.deleteById(id);
    }
}
