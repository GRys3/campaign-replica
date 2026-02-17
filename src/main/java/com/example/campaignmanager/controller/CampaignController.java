package com.example.campaignmanager.controller;

import com.example.campaignmanager.entity.Campaign;
import com.example.campaignmanager.service.CampaignService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin
public class CampaignController {

    private  final CampaignService campaignService;

    public CampaignController(CampaignService campaignService) {
        this.campaignService = campaignService;
    }

    @GetMapping("/na")
    public  String dearNa() {
        return "Dear NA";
    }

    @GetMapping("/campaigns")
    public List<Campaign> getCampaigns() {
        return campaignService.findAllCampaigns();
    }

    @GetMapping("/campaigns/{id}")
    public Optional<Campaign> getCampaignById(@PathVariable Long id) {
        return campaignService.findCampaignById(id);
    }

    @PostMapping("/campaigns")
    public Campaign createCampaign(@RequestBody Campaign campaign) {
        return campaignService.createCampaign(campaign);
    }


}
