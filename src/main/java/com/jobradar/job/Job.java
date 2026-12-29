package com.jobradar.job;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "jobs", uniqueConstraints = @UniqueConstraint(columnNames = "sourceUrl"))
public class Job {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false) private String title;
    @Column(nullable = false) private String company;
    @Column(nullable = false) private String city;
    private String workMode;
    private String experience;
    private String skills;
    @Column(length = 2000) private String description;
    @Column(nullable = false, unique = true) private String sourceUrl;
    private String source;
    private Instant postedAt;
    private Instant firstSeenAt;

    protected Job() {}
    public Job(String title, String company, String city, String workMode, String experience,
               String skills, String description, String sourceUrl, String source, Instant postedAt) {
        this.title = title; this.company = company; this.city = city; this.workMode = workMode;
        this.experience = experience; this.skills = skills; this.description = description;
        this.sourceUrl = sourceUrl; this.source = source; this.postedAt = postedAt;
        this.firstSeenAt = Instant.now();
    }
    public Long getId(){return id;} public String getTitle(){return title;}
    public String getCompany(){return company;} public String getCity(){return city;}
    public String getWorkMode(){return workMode;} public String getExperience(){return experience;}
    public String getSkills(){return skills;} public String getDescription(){return description;}
    public String getSourceUrl(){return sourceUrl;} public String getSource(){return source;}
    public Instant getPostedAt(){return postedAt;} public Instant getFirstSeenAt(){return firstSeenAt;}
}
