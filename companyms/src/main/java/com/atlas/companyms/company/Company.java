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
    private List<Long> jobsIds;

    //@JsonIgnore
    private List<Long> reviewsIds;

    public List<Long> getReviewsIds() {
        return reviewsIds;
    }

    public void setReviewsIds(List<Long> reviews) {
        this.reviewsIds = reviews;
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

    public List<Long> getJobsIds() {
        return jobsIds;
    }

    public void setJobsIds(List<Long> jobs) {
        this.jobsIds = jobs;
    }

    public Company() {
        
    }
}
