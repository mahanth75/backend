package com.handloom.handloombackend.repository;

import com.handloom.handloombackend.entity.Campaign;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CampaignRepository extends JpaRepository<Campaign, Long> {
}