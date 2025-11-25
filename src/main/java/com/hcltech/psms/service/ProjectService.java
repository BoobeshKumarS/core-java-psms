package com.hcltech.psms.service;

import com.hcltech.psms.entity.ProjectScope;
import com.hcltech.psms.exception.*;
import java.util.List;

public interface ProjectService {
    void addProject(ProjectScope project) throws DuplicateProjectException, 
                                                InvalidDateRangeException, 
                                                IncompleteScopeException;
    List<ProjectScope> getAllProjects();
    ProjectScope getProjectById(Long id) throws ProjectNotFoundException;
    List<ProjectScope> getProjectsByTrainer(String trainerName);
    void updateProject(ProjectScope project) throws ProjectNotFoundException, 
                                                   InvalidDateRangeException,
                                                   MissingRemarksException,
                                                   IncompleteScopeException;
    void deleteProject(Long id) throws ProjectNotFoundException;
    List<ProjectScope> sortProjectsByTitle();
    List<ProjectScope> sortProjectsByDate();
    List<ProjectScope> sortProjectsByStatus();
    void exportToCSV(String filename);
    void importFromCSV(String filename);
    boolean projectTitleExists(String title);
}