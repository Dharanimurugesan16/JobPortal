package proj.example.dem.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import proj.example.dem.model.AIMatchingScore;

public interface AIMatchingScoreRepository extends JpaRepository<AIMatchingScore, Long> {
}
