package com.jcondotta.cards.processing.infrastructure.adapters.output.repository;

import com.jcondotta.cards.processing.infrastructure.adapters.output.repository.entity.CardEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SpringBankTransferRepository extends JpaRepository<CardEntity, UUID> {

}
