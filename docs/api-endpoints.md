# NexusHR REST API

Base URL: `/api/v1`

## Authentication

- `POST /auth/signup`
- `POST /auth/login`
- `POST /auth/refresh`
- `POST /auth/logout`
- `GET /auth/me`

## Employees

- `GET /employees`
- `POST /employees`
- `GET /employees/{employeeId}`
- `PUT /employees/{employeeId}`
- `POST /employees/{employeeId}/documents`
- `POST /employees/{employeeId}/onboard`
- `POST /employees/{employeeId}/offboard`
- `POST /employees/{employeeId}/approve`

## Departments

- `GET /departments`
- `POST /departments`

## Attendance & Leave

- `GET /attendance`
- `POST /attendance/check-in`
- `POST /attendance/check-out`
- `POST /attendance/biometric-sync`
- `GET /attendance/analytics`
- `GET /leaves`
- `POST /leaves`
- `POST /leaves/{leaveRequestId}/approve`
- `POST /leaves/{leaveRequestId}/reject`

## Payroll

- `GET /payroll`
- `POST /payroll/generate`
- `GET /payroll/{payrollId}`
- `GET /payroll/{payrollId}/payslip`
- `GET /payroll/export`

## Performance

- `GET /goals`
- `POST /goals`
- `PUT /goals/{goalId}`
- `GET /reviews`
- `POST /reviews`
- `POST /reviews/{reviewId}/feedback`
- `GET /performance/analytics`

## AI Workforce Intelligence

- `GET /ai/attrition-risk/{employeeId}`
- `GET /ai/engagement-score/{employeeId}`
- `GET /ai/skill-gap/{employeeId}`
- `POST /ai/workforce-plan`
- `GET /ai/dashboard`

## Notifications

- `GET /notifications`
- `POST /notifications/announcements`
- `POST /notifications/reminders`
- `POST /notifications/email`
- `POST /notifications/sms`

## Dashboards

- `GET /dashboard/admin`
- `GET /dashboard/manager`
- `GET /dashboard/employee`

