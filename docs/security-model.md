# Security Model

## Controls

- Signed service-to-service requests
- Role-based analyst permissions
- Immutable incident audit records
- Secrets supplied only through environment variables

## Threat Assumptions

- External input is untrusted and must be validated.
- Credentials and secrets never belong in the repository.
- Automated findings require human review before consequential action.
- Logs must support investigation without exposing sensitive payloads.
