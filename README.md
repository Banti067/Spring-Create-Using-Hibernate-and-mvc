# SPRING CREATE USING HIBERNATE AND MVC

Hi, I built this project to understand **Spring MVC integrated with Hibernate ORM**, focusing purely on the **CREATE operation** using a clean layered architecture.

This project demonstrates how data flows from the **UI layer to the database** without writing manual SQL queries, using Hibernate ORM and annotation-based configuration.

<br>

The project is designed to help beginners clearly understand:
- Spring MVC request handling
- Hibernate ORM integration
- Layered architecture flow

<br><br>

## Project Overview

This is a simple Spring MVC application integrated with Hibernate that supports **only CREATE functionality**.

The goal of this project is **learning and clarity**, not full CRUD implementation.

<br>

## Technologies Used

<li>Java</li>
<li>Spring MVC</li>
<li>Hibernate ORM</li>
<li>JSP</li>
<li>MySQL</li>
<li>Maven</li>
<li>Apache Tomcat</li>

<br>

## What I Learned From This Project

<li>Spring MVC request–response lifecycle</li>
<li>Controller, Service, DAO separation</li>
<li>Hibernate entity mapping using annotations</li>
<li>Automatic table creation using Hibernate</li>
<li>Clean application flow without manual SQL</li>

<br>

## Application Architecture

The project follows a standard layered architecture:

<li>Controller Layer</li>
<li>Service Layer</li>
<li>Repository (DAO) Layer</li>
<li>Entity Layer</li>

<br>

## Application Flow

UI → Controller → Service → Repository → Hibernate → Database

This flow helps in maintaining clean separation of concerns and scalability.

<br>

## Configuration Details

<li>Database and Hibernate configurations are defined in <b>hibernate.cfg.xml</b></li>
<li>Entity mapping is done using annotations</li>
<li>Hibernate handles schema generation automatically</li>

<br>

## How to Run the Project

<li>Import the project into Eclipse or IntelliJ</li>
<li>Configure database credentials in <b>hibernate.cfg.xml</b></li>
<li>Build the project using Maven</li>
<li>Deploy on Apache Tomcat</li>
<li>Access the application and submit the form</li>

<br>

## Important Note

This project supports only the <b>CREATE</b> operation.  
Read, Update, and Delete functionalities are intentionally not implemented to keep the learning focused.

<br>

## Future Improvements

<li>Add Read, Update, and Delete operations</li>
<li>Add validation and exception handling</li>
<li>Add UI enhancements</li>
<li>Add REST API support</li>

<br>

## Author

<b>Banti</b>  
Java Developer | Spring MVC | Hibernate  

If you find this project helpful, feel free to star the repository and share feedback.
