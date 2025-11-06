package com.ibm.hellobatch.config;


import com.ibm.hellobatch.service.BrewCoffeeTasklet;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class BatchConfig {

    @Bean
    public Step brewStep(JobRepository jobRepository,
                         PlatformTransactionManager transactionManager,
                         BrewCoffeeTasklet tasklet) {
        return new StepBuilder("brew-step", jobRepository)
                .tasklet(tasklet, transactionManager)
                .build();
    }

    @Bean
    public Job brewJob(JobRepository jobRepository, Step brewStep) {
        return new JobBuilder("brew-job", jobRepository)
                .start(brewStep)
                .build();
    }
}

