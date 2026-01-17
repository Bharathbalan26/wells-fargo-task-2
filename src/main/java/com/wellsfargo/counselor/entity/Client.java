package com.wellsfargo.counselor.entity;

import jakarta.persistence.*;

@Entity
public class client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long clientId;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @ManyToOne
    @JoinColumn(name = "advisor_id")
    private Advisor advisor;

    // No-args constructor
    public client() {}

    // All-args constructor
    public client(String firstName, String lastName, Advisor advisor) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.advisor = advisor;
    }

    // Getters and Setters
    public Long getClientId() { return clientId; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public Advisor getAdvisor() { return advisor; }
    public void setAdvisor(Advisor advisor) { this.advisor = advisor; }
}