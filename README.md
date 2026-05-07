# Database Config Reader Project

## Student Details

| Field         | Details                          |
|---------------|----------------------------------|
| Name          | Shaheen Mulla                   |
| USN           | 2BL24CS419                       |
| Branch        | Computer Science & Engineering   |
| Semester      | VI Semester                      |
| Subject       | Advanced Java Programming        |
| Problem No.   | PROBLEM 01                       |

## Problem Statement

This is a Hello User Greeting web application built using Java Servlets. The application accepts the user’s First Name and Last Name through an HTML form. After submitting the form, the servlet processes the request and displays a personalized greeting message along with the current server date and time.

The project demonstrates the use of doPost() method, form handling, request parameter processing, input validation, and dynamic HTML response generation using Servlets.

## Technologies Used

- Java (Servlets)
- HTML
- Apache Tomcat 9
- Eclipse IDE

## How to Run This Project

1. Clone this repository or download the ZIP.
2. Import the project into Eclipse as a Dynamic Web Project.
3. Add Apache Tomcat as the server in Eclipse.
4. Right-click project → Run As → Run on Server.
5. Open browser and go to: http://localhost:8080/HelloUserGreetingPage/index.html
## Screenshots

### Input Form
![Input Form]
<img width="1152" height="610" alt="image" src="https://github.com/user-attachments/assets/7cc801a4-7fc4-4d90-8999-301b67cedab2" />



### Output / Result Page
![Output Page]
<img width="1144" height="612" alt="image" src="https://github.com/user-attachments/assets/72be96ad-31ed-4685-9651-a3640b492518" />




## Servlet Concept Practiced

This project demonstrates the use of the **ServletConfig** interface to read initialization parameters (`<init-param>`) from the `web.xml` deployment descriptor. This approach allows developers to configure servlet-specific settings (like database credentials or service endpoints) externally, making the application more flexible and easier to maintain without recompiling the source code.
