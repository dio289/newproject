package com.manufacture.ops.modules.pm.service;

import com.manufacture.ops.common.config.SpringContextHolder;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;

public class PreventiveMaintenanceJob implements Job {

    @Override
    public void execute(JobExecutionContext context) throws JobExecutionException {
        SpringContextHolder.getBean(PmService.class).generateTasksIfDue();
    }
}
