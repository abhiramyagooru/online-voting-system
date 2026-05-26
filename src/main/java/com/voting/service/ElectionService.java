package com.voting.service;

import com.voting.model.Candidate;
import com.voting.model.Election;
import com.voting.model.User;
import com.voting.model.Vote;
import com.voting.repository.CandidateRepository;
import com.voting.repository.ElectionRepository;
import com.voting.repository.UserRepository;
import com.voting.repository.VoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ElectionService {

    @Autowired
    private ElectionRepository electionRepository;
    
    @Autowired
    private CandidateRepository candidateRepository;
    
    @Autowired
    private VoteRepository voteRepository;
    
    @Autowired
    private UserRepository userRepository;

    public Election createElection(String title, String description) {
        Election election = new Election();
        election.setTitle(title);
        election.setDescription(description);
        return electionRepository.save(election);
    }

    public List<Election> getAllActiveElections() {
        return electionRepository.findByIsActiveTrue();
    }
    
    public List<Election> getAllElections() {
        return electionRepository.findAll();
    }
    
    public Election getElectionById(Long id) {
        return electionRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid election ID"));
    }

    public Candidate addCandidate(Long electionId, String candidateName) {
        Election election = getElectionById(electionId);
        Candidate candidate = new Candidate();
        candidate.setName(candidateName);
        candidate.setElection(election);
        return candidateRepository.save(candidate);
    }

    @Transactional
    public void castVote(Long userId, Long candidateId) {
        Candidate candidate = candidateRepository.findById(candidateId)
            .orElseThrow(() -> new IllegalArgumentException("Invalid candidate ID"));
        
        Election election = candidate.getElection();
        if (!election.isActive()) {
            throw new IllegalStateException("Election is not active");
        }

        if (voteRepository.existsByUserIdAndElectionId(userId, election.getId())) {
            throw new IllegalStateException("User has already voted in this election");
        }

        User user = userRepository.findById(userId).orElseThrow();
        Vote vote = new Vote(user, election);
        voteRepository.save(vote);

        candidate.setVoteCount(candidate.getVoteCount() + 1);
        candidateRepository.save(candidate);
    }
}
