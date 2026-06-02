**Test Plan for Migrated Java Project**
=====================================

### Unit Test Inventory

| Class/Function | Description | Expected Result |
| --- | --- | --- |
| `PassInApplication` | Main application class | No errors during startup |
| `ExceptionEntityHandler` | Exception handling class | Correct HTTP status codes and error responses |
| `AttendeeController` | Attendee controller class | Correct attendee badge and check-in responses |
| `AttendeeService` | Attendee service class | Correct attendee badge and check-in logic |
| `CheckInService` | Check-in service class | Correct check-in logic |

### Automated Test Plan

#### Integration/API Checks

| Test Case | Description | Expected Result |
| --- | --- | --- |
| API endpoint /attendees/{attendeeId}/badge | Correct attendee badge response | Attendee badge response with correct data |
| API endpoint /attendees/{attendeeId}/check-in | Correct check-in response | 201 Created with correct URI |
| API endpoint /events/{eventId} | Correct event response | Event response with correct data |

#### Regression Suite

| Test Case | Description | Expected Result |
| --- | --- | --- |
| Attendee already exists | Attendee already exists in the system | 409 Conflict response |
| Attendee not found | Attendee does not exist in the system | 404 Not Found response |
| Event full | Event is full and cannot accept more attendees | 400 Bad Request response |
| Event not found | Event does not exist in the system | 404 Not Found response |

### Manual Test Cases

| Test Case | Description | Steps | Expected Result |
| --- | --- | --- | --- |
| Register attendee and check-in | Register attendee and check-in | 1. Register attendee with valid data <br> 2. Check-in attendee with valid data | Attendee badge response with correct data and 201 Created response |
| Check-in attendee with existing badge | Check-in attendee with existing badge | 1. Register attendee with valid data <br> 2. Check-in attendee with existing badge | 409 Conflict response |
| Get attendee badge with non-existent attendee | Get attendee badge with non-existent attendee | 1. Try to get attendee badge with non-existent attendee ID | 404 Not Found response |

### Version-Migration Focus

| Test Case | Description | Expected Result |
| --- | --- | --- |
| Dependency version changes | Check for dependency version changes | No errors during startup and correct functionality |
| Runtime version changes | Check for runtime version changes | No errors during startup and correct functionality |
| Database schema changes | Check for database schema changes | Correct data retrieval and storage |
| API endpoint changes | Check for API endpoint changes | Correct API endpoint responses |