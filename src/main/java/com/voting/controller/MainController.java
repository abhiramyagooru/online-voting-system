package com.voting.controller;

import com.voting.model.Election;
import com.voting.security.CustomUserDetails;
import com.voting.service.ElectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class MainController {

    @Autowired
    private ElectionService electionService;

    @GetMapping("/")
    public String home(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        if (userDetails.getUser().getRole().equals("ROLE_ADMIN")) {
            return "redirect:/admin";
        }
        
        model.addAttribute("elections", electionService.getAllActiveElections());
        return "user";
    }

    @PostMapping("/vote")
    public String castVote(@AuthenticationPrincipal CustomUserDetails userDetails, 
                           @RequestParam Long candidateId) {
        try {
            electionService.castVote(userDetails.getUser().getId(), candidateId);
            return "redirect:/?success";
        } catch (Exception e) {
            return "redirect:/?error=" + e.getMessage();
        }
    }

    @GetMapping("/results")
    public String results(Model model) {
        model.addAttribute("elections", electionService.getAllElections());
        return "results";
    }
}
