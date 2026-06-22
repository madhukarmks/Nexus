# Sentry Integration

Provide `SENTRY_DSN` to the backend runtime to enable application error reporting.

Recommended production setup:

- Separate DSNs for backend and frontend
- Environment tagging by `dev`, `staging`, and `prod`
- Release version mapping from GitHub Actions build SHA
- Alert routing into the incident-management tool used by your platform team
