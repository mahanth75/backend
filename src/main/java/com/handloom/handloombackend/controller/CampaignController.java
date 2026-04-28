package com.handloom.handloombackend.controller;

import com.handloom.handloombackend.entity.Campaign;
import com.handloom.handloombackend.repository.CampaignRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/campaigns")
@CrossOrigin(origins = "http://localhost:5173")
public class CampaignController {

    @Autowired
    private CampaignRepository campaignRepository;

    @PostMapping
    public Campaign createCampaign(@RequestBody Campaign campaign) {
        return campaignRepository.save(campaign);
    }

    @GetMapping
    public List<Campaign> getCampaigns() {
        return campaignRepository.findAll();
    }

    @PutMapping("/{id}")
    public Campaign updateCampaign(@PathVariable Long id, @RequestBody Campaign updated) {
        Campaign campaign = campaignRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Campaign not found"));

        campaign.setCampaignName(updated.getCampaignName());
        campaign.setPlatform(updated.getPlatform());
        campaign.setTargetAudience(updated.getTargetAudience());
        campaign.setDescription(updated.getDescription());
        campaign.setStartDate(updated.getStartDate());
        campaign.setEndDate(updated.getEndDate());
        campaign.setBudget(updated.getBudget());
        campaign.setStatus(updated.getStatus());

        return campaignRepository.save(campaign);
    }

    @DeleteMapping("/{id}")
    public String deleteCampaign(@PathVariable Long id) {
        campaignRepository.deleteById(id);
        return "Campaign deleted successfully";
    }
}