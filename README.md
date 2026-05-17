# University INTRANET Console Application

Java console implementation of the OOP project described in `OOP_ProjectReport_Final.docx`.

## Implemented Modules

- User hierarchy: `User`, `Student`, `ResearchStudent`, `Employee`, `Teacher`, `Lecturer`, `Professor`, `Manager`, `Admin`
- Research module: `Researcher`, `ResearchPaper`, `ResearchProject`
- Course and grading: `Course`, `Lesson`, `Mark`, `Transcript`
- Services: authentication, logging, registration, course management, mark management, research management, reporting
- Persistence: serialization via `DataStorage`
- Design patterns:
  - Singleton: `AuthenticationService`, `DataStorage`
  - Factory: `UserFactory`
  - Strategy: research paper comparators
  - Observer: `Logger`

## Package Layout

`src/intranet/app`  
`src/intranet/auth`  
`src/intranet/comparators`  
`src/intranet/course`  
`src/intranet/exceptions`  
`src/intranet/factory`  
`src/intranet/management`  
`src/intranet/registration`  
`src/intranet/reporting`  
`src/intranet/research`  
`src/intranet/storage`  
`src/intranet/users`

