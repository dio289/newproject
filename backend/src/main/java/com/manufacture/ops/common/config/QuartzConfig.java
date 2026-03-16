package com.manufacture.ops.common.config;

import com.manufacture.ops.modules.pm.service.PreventiveMaintenanceJob;
import org.quartz.JobDetail;
import org.quartz.SimpleTrigger;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.quartz.JobDetailFactoryBean;
import org.springframework.scheduling.quartz.SimpleTriggerFactoryBean;

@Configuration
public class QuartzConfig {

    @Bean
    public JobDetailFactoryBean pmJobDetail() {
        JobDetailFactoryBean factoryBean = new JobDetailFactoryBean();
        factoryBean.setJobClass(PreventiveMaintenanceJob.class);
        factoryBean.setDescription("Generate preventive maintenance tasks");
        factoryBean.setDurability(true);
        factoryBean.setName("preventiveMaintenanceJob");
        return factoryBean;
    }

    @Bean
    public SimpleTriggerFactoryBean pmTrigger(JobDetail pmJobDetail) {
        SimpleTriggerFactoryBean factoryBean = new SimpleTriggerFactoryBean();
        factoryBean.setJobDetail(pmJobDetail);
        factoryBean.setRepeatInterval(1000L * 60 * 60 * 12);
        factoryBean.setRepeatCount(SimpleTrigger.REPEAT_INDEFINITELY);
        return factoryBean;
    }
}
