package com.voting.controller;

import com.voting.model.Election;
import com.voting.service.ElectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private ElectionService electionService;

    @GetMapping
    public String adminDashboard(Model model) {
        model.addAttribute("elections", electionService.getAllElections());
        return "admin";
    }

    @PostMapping("/elections")
    public String createElection(@RequestParam String title, @RequestParam String description) {
        electionService.createElection(title, description);
        return "redirect:/admin";
    }

    @PostMapping("/elections/{electionId}/candidates")
    public String addCandidate(@PathVariable Long electionId, @RequestParam String candidateName) {
        electionService.addCandidate(electionId, candidateName);
        return "redirect:/admin";
    }
}
