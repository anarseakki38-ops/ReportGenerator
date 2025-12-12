package org.example.config;

import lombok.Data;

@Data
public class SystemSettings {
    private String sqlInFolder;
    private String sqlOutFolder;
    private String sqlLogFolder;
    private String fromDate;
    private String toDate;
    private String cronTime;

    private String dbUrl;
    private String dbUsername;
    private String dbPassword;
    private String dbDriver;
}