package model;

public class Candidate {

    private String candidateId;
    private String name;

    public Candidate(String candidateId, String name) {
        this.candidateId = candidateId;
        this.name = name;
    }

    public String getCandidateId() {
        return candidateId;
    }

    public String getName() {
        return name;
    }
}