package com.magia.sistemamisterios.batch;

import com.magia.sistemamisterios.model.datoMagico;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.configuration.annotation.JobBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableBatchProcessing
public class BatchConfig {

    private final JobBuilderFactory jobBuilderFactory;
    private final StepBuilderFactory stepBuilderFactory;

    public BatchConfig(JobBuilderFactory jobBuilderFactory,
                       StepBuilderFactory stepBuilderFactory) {
        this.jobBuilderFactory = jobBuilderFactory;
        this.stepBuilderFactory = stepBuilderFactory;
    }

    @Bean
    public Job jobDatosMagicos() {
        return jobBuilderFactory.get("jobDatosMagicos")
                .start(stepDatosMagicos())
                .build();
    }

    @Bean
    public Step stepDatosMagicos() {
        return stepBuilderFactory.get("stepDatosMagicos")
                .<datoMagico, datoMagico>chunk(2)
                .reader(new datoMagicoReader())
                .processor(new DatoMagicoProcessor())
                .writer(new DatoMagicoWriter())
                .build();
    }
}