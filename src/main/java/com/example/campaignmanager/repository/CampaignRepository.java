package com.example.campaignmanager.repository;

import com.example.campaignmanager.entity.Campaign;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CampaignRepository
    extends JpaRepository<Campaign, Long> {
    }
