package com.example.service;

import com.example.entity.Employee;
import com.example.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class ScheduledTasks {

    private static final Logger log = LoggerFactory.getLogger(ScheduledTasks.class);

    @Autowired
    private EmployeeRepository employeeRepository;

    // Run every day at 8 AM
    @Scheduled(cron = "0 0 8 * * ?")
    public void checkBirthdays() {
        log.info("Checking for employee birthdays today...");
        LocalDate today = LocalDate.now();
        
        List<Employee> employees = employeeRepository.findAll();
        for (Employee emp : employees) {
            if (emp.getDateOfBirth() != null && 
                emp.getDateOfBirth().getMonth() == today.getMonth() && 
                emp.getDateOfBirth().getDayOfMonth() == today.getDayOfMonth()) {
                
                log.info("Happy Birthday to {} {}!", emp.getFirstName(), emp.getLastName());
                // Here we would trigger a notification or send an email.
            }
        }
    }
}
