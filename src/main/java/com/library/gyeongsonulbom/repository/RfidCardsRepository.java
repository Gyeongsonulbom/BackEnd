package com.library.gyeongsonulbom.repository;

import com.library.gyeongsonulbom.entity.RfidCards;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RfidCardsRepository extends JpaRepository<RfidCards, Long> {
    boolean existsByUID(String uid);

    Optional<RfidCards> findByUID(String uid);
}
