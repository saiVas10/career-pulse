package com.jobradar.job;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Component
public class DemoData implements CommandLineRunner {
    private final JobRepository jobs;
    public DemoData(JobRepository jobs) { this.jobs = jobs; }

    @Override public void run(String... args) {
        if (jobs.count() > 0) return;
        Instant now = Instant.now();
        List<Job> sample = List.of(
          job("Java Backend Engineer", "Acme Technologies", "Bangalore", "Hybrid", "2–5 years", "Java, Spring Boot, REST, SQL", "Build and maintain backend services.", "https://example.com/jobs/acme-java", now.minus(8, ChronoUnit.MINUTES)),
          job("DevOps Engineer", "CloudWorks", "Hyderabad", "On-site", "3–6 years", "AWS, Docker, Kubernetes, Jenkins", "Improve CI/CD and cloud infrastructure.", "https://example.com/jobs/cloudworks-devops", now.minus(35, ChronoUnit.MINUTES)),
          job("QA Automation Engineer", "Northstar Systems", "Bangalore", "Remote", "1–4 years", "Selenium, Java, API Testing", "Create automated test suites.", "https://example.com/jobs/northstar-qa", now.minus(2, ChronoUnit.HOURS)),
          job("Full Stack Developer", "PixelForge", "Hyderabad", "Hybrid", "2–4 years", "Java, React, PostgreSQL", "Develop customer-facing web applications.", "https://example.com/jobs/pixelforge-fullstack", now.minus(1, ChronoUnit.DAYS)),
          job("Cloud Support Associate", "Vertex Digital", "Bangalore", "On-site", "0–2 years", "Linux, AWS, Networking", "Support cloud workloads and operations.", "https://example.com/jobs/vertex-cloud", now.minus(3, ChronoUnit.DAYS))
        );
        jobs.saveAll(sample);
    }
    private Job job(String title, String company, String city, String mode, String exp,
                    String skills, String desc, String url, Instant posted) {
        return new Job(title, company, city, mode, exp, skills, desc, url, "DEMO", posted);
    }
}
