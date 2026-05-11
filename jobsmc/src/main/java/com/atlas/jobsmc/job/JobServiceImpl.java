package com.atlas.jobsmc.job;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class JobServiceImpl implements JobService {
    private JobRepository jobRepo;
    //private List<Job> jobs = new ArrayList<Job>();
    //private long maxId = -1;

    public JobServiceImpl(JobRepository jobRepository) {
        this.jobRepo = jobRepository;
    }

    @Override
    public List<Job> findAll() {
        return jobRepo.findAll();
    }

    @Override
    public void createJob(Job job) {
        job.setId(null);
        jobRepo.save(job);
    }

    @Override
    public Job findJob(Long id) {
        return jobRepo.findById(id).orElse(null);
        /*for (Job job : jobs) {
            if (job.getId().equals(id)) {
                return job;
            }
        }*/
        //return null;
    }

    @Override
    public boolean deleteJob(Long id) {
        if (jobRepo.existsById(id)) {
            jobRepo.deleteById(id);
            return true;
        }
        return false;
        /*Iterator<Job> jobIter = jobs.iterator();
        while(jobIter.hasNext()) {
            Job job = jobIter.next();
            if (job.getId().equals(id)) {
                jobIter.remove();
                return true;
            }
        }
        
        return false;*/
    }

    @Override
    public boolean updateJob(Long id, Job updJob) {
        if (jobRepo.existsById(id)) {
            updJob.setId(id);
            jobRepo.save(updJob);
            return true;
        }
        
        return false;
    }
}
