package com.hcltech.psms;

import java.time.LocalDate;
import java.util.Arrays;

import com.hcltech.psms.config.DatabaseConfig;
import com.hcltech.psms.entity.DeliveryMode;
import com.hcltech.psms.entity.ProjectScope;
import com.hcltech.psms.service.ProjectService;
import com.hcltech.psms.service.impl.ProjectServiceImpl;

public class Test {
	public static void main(String[] args) {
		try {
			// Test database connection first
			DatabaseConfig.testConnection();

			ProjectService projectService = new ProjectServiceImpl();

			// Create a test project
			ProjectScope project = new ProjectScope("Advanced Java Programming", "Dr. Smith",
					Arrays.asList("Java", "Multithreading", "Design Patterns", "JDBC"), LocalDate.of(2024, 2, 1),
					LocalDate.of(2024, 4, 30), DeliveryMode.HYBRID, 30,
					Arrays.asList("Weekly assignments", "Final project", "Code review"),
					Arrays.asList("Week 6: Mid-term exam", "Week 12: Project presentation"),
					Arrays.asList("Internet connectivity", "Software compatibility"),
					"Advanced level training for experienced developers");

			projectService.addProject(project);
			System.out.println("✓ Project created successfully!");

			// Test duplicate project title
			ProjectScope duplicateProject = new ProjectScope("Advanced Java Programming", // Same title
					"Another Trainer", Arrays.asList("Java"), LocalDate.of(2024, 3, 1), LocalDate.of(2024, 5, 30),
					DeliveryMode.ONLINE, 20, Arrays.asList("Assignment"),
					Arrays.asList("Milestone"), Arrays.asList("Risk"), "Duplicate project");
			projectService.addProject(duplicateProject);
		} catch (Exception e) {
			System.out.println("✗ Unexpected error: " + e.getMessage());
			e.printStackTrace();
		}
	}
}