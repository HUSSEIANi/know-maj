# KnowMaj

KnowMaj is a Java desktop application developed during summer training. It helps students explore university majors and interact with experienced professionals through major-specific questions and answers.

## Features

- Student and experienced-professional sign-up and login flows
- Faculty and major browsing
- Major details, images, and video links
- Questions from students and responses from experienced professionals
- SQL Server data access through DAO classes

## Technology

- Java Swing
- Microsoft SQL Server and JDBC
- MigLayout
- Timing Framework

## Local configuration

Database credentials are intentionally not included in this repository. Before running the application, define these environment variables in your shell or IDE:

    KNOWMAJ_DB_URL
    KNOWMAJ_DB_USERNAME
    KNOWMAJ_DB_PASSWORD

For example, in PowerShell:

    $env:KNOWMAJ_DB_URL = "jdbc:sqlserver://localhost:1433;databaseName=knowmaj;encrypt=true;trustServerCertificate=true"
    $env:KNOWMAJ_DB_USERNAME = "your_username"
    $env:KNOWMAJ_DB_PASSWORD = "your_password"

The database schema and data are not included. The application expects SQL Server tables for users, experienced professionals, majors, questions, answers, and videos.

## Dependencies

The original project was created in NetBeans and relies on these external libraries:

- Microsoft JDBC Driver for SQL Server
- MigLayout
- Timing Framework

Install those libraries in your IDE or migrate the project to Maven or Gradle before building on a new machine. The project entry point is knowmaj.MainPage.

## Repository hygiene

Generated build output, downloaded image caches, local NetBeans configuration, and credentials are excluded from version control.
