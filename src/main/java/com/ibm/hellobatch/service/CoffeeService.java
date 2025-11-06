package com.ibm.hellobatch.service;

import com.ibm.hellobatch.model.Coffee;
import com.ibm.hellobatch.repository.CoffeeRepository;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoffeeService {

    private final JobLauncher jobLauncher;
    private final Job brewJob;
    private final CoffeeRepository coffeeRepository;

    public CoffeeService(JobLauncher jobLauncher, Job brewJob, CoffeeRepository coffeeRepository) {
        this.jobLauncher = jobLauncher;
        this.brewJob = brewJob;
        this.coffeeRepository = coffeeRepository;
    }

    public List<Coffee> brewCoffees(List<Coffee> coffees) throws Exception {
        for (Coffee coffee : coffees) {
            JobParameters params = new JobParametersBuilder()
                    .addString("name", coffee.getName())
                    .addString("roast", coffee.getRoast())
                    .addString("origin", coffee.getOrigin())
                    .addLong("run.id", System.nanoTime())
                    .toJobParameters();

            jobLauncher.run(brewJob, params);
        }
        return coffeeRepository.findAll();
    }
}

