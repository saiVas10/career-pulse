package com.jobradar.job;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long> {

    @Query("select j from Job j where " +
           "(:city is null or lower(j.city) = lower(:city)) and " +
           "(:q is null or lower(concat(j.title, ' ', j.company, ' ', coalesce(j.skills, ''))) " +
           "like lower(concat('%', :q, '%'))) " +
           "order by j.postedAt desc")
    List<Job> search(@Param("city") String city, @Param("q") String q);

    boolean existsBySourceUrl(String sourceUrl);
}
