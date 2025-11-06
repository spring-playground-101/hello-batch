package com.ibm.hellobatch.service;


import com.ibm.hellobatch.model.Coffee;
import com.ibm.hellobatch.repository.CoffeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.StepContribution;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class BrewCoffeeTasklet implements Tasklet {

    private static final Logger log = LoggerFactory.getLogger(BrewCoffeeTasklet.class);
    private final CoffeeRepository coffeeRepository;

    public BrewCoffeeTasklet(CoffeeRepository coffeeRepository) {
        this.coffeeRepository = coffeeRepository;
    }

    @Override
    public RepeatStatus execute(StepContribution contribution, ChunkContext chunkContext) {
        Map<String, Object> params = chunkContext.getStepContext().getJobParameters();
        String name   = (String) params.getOrDefault("name", "Batch Brew");
        String roast  = (String) params.getOrDefault("roast", "medium");
        String origin = (String) params.getOrDefault("origin", "Unknown");

        Coffee saved = coffeeRepository.save(new Coffee(name, roast, origin));
        log.info("☕ Brewed and saved coffee id={}, name='{}', roast='{}', origin='{}'",
                saved.getId(), saved.getName(), saved.getRoast(), saved.getOrigin());

        long count = coffeeRepository.count();
        log.info("Total coffees in repository: {}", count);

        return RepeatStatus.FINISHED;
    }
}
