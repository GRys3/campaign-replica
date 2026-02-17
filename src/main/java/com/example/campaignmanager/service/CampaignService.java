package com.example.campaignmanager.service;

import com.example.campaignmanager.entity.Campaign;
import com.example.campaignmanager.repository.CampaignRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CampaignService {

    private final CampaignRepository campaignRepository;

    public CampaignService(CampaignRepository campaignRepository) {
        this.campaignRepository = campaignRepository;
    }

    public List<Campaign> findAllCampaigns() {
        return campaignRepository.findAll();
    }

    public Optional<Campaign> findCampaignById(Long id) {
        return campaignRepository.findById(id);
    }

    public Campaign createCampaign(Campaign campaign) {
        return campaignRepository.save(campaign);
    }
}
