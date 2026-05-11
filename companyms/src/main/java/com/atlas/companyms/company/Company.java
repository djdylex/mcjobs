package com.atlas.companyms.company;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "company_table")
public class Company {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;

    //@JsonIgnore
    private List<Integer> jobsIds;

    //@JsonIgnore
    private List<Integer> reviewIds;

    public List<Integer> getReviews() {
        return reviewIds;
    }

    public void setReviews(List<Integer> reviews) {
        this.reviewIds = reviews;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String desc) {
        this.description = desc;
    }

    public List<Integer> getJobs() {
        return jobsIds;
    }

    public void setJobs(List<Integer> jobs) {
        this.jobsIds = jobs;
    }

    public Company() {
        
    }
}
