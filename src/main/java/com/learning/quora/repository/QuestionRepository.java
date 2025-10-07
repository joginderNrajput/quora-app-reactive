package com.learning.quora.repository;

import com.learning.quora.models.Question;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Repository
public interface QuestionRepository extends ReactiveMongoRepository<Question, String> {

    //return the data in the form of stream - multiple data(Reactive Programming)
    Flux<Question> findByAuthorId(String authorId);

    //used to return the single data (Reactive Programming)
    Mono<Long> countByAuthorId(String authorId);

    Flux<Question> findByTitleContainingIgnoreCaseOrContentContainingIgnoreCase(
            String title, String content, Pageable pageable);

    @Query(value = "{'$or': [{'title': {'$regex': ?0, '$options': 'i'}}, {'content': {'$regex': ?0, '$options': 'i'}}]}",
            collation = "{ 'locale': 'en' }")
    Flux<Question> findByTitleOrContentRegex(String searchTerm, Pageable pageable);

    @Query("{'$or': [{'title': {'$regex': ?0, '$options': 'i'}}, {'content': {'$regex': ?0, '$options': 'i'}}]}")
    Flux<Question> findByTitleOrContentContainingIgnoreCase(String searchTerm, Pageable pageable);

    @Query(value = "{}", collation = "en")
    Flux<Question> findByCreatedAtGreaterThanOrderByCreatedAtAsc(LocalDateTime cursorTimeStamp, Pageable pageable);

    @Query(value = "{}", collation = "en")
    Flux<Question> findTop10ByOrderByCreatedAtAsc();
}
