package com.jobradar.job;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin
public class JobController {
    private final JobRepository jobs;

    public JobController(JobRepository jobs) {
        this.jobs = jobs;
    }

    @GetMapping
    public List<Job> list(@RequestParam(required = false) String city,
                          @RequestParam(required = false) String q) {
        return jobs.search(blankToNull(city), blankToNull(q));
    }

    @GetMapping("/stats")
    public Map<String, Long> stats() {
        return Map.of(
            "total", jobs.count(),
            "bangalore", (long) jobs.search("Bangalore", null).size(),
            "hyderabad", (long) jobs.search("Hyderabad", null).size()
        );
    }

    private String blankToNull(String value) {
        return value == null || value.isBlank() || value.equalsIgnoreCase("all")
            ? null
            : value.trim();
    }
}
