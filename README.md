# Sentinel AI

Sentinel AI analyzes streaming network telemetry and prioritizes suspicious behavior with an explainable anomaly-detection pipeline.

> Portfolio concept project focused on practical AI and cybersecurity workflows.

## Core Features

- Streaming packet and flow feature ingestion
- Behavior-based anomaly scoring
- Analyst dashboard with explainable alerts
- Incident evidence export and audit trail

## Technology

`python` | `pytorch` | `kafka` | `fastapi` | `docker` | `postgresql`

## Architecture

1. Kafka receives normalized network events.
1. FastAPI exposes alert and investigation APIs.
1. PyTorch inference workers calculate anomaly scores.
1. PostgreSQL stores incidents, evidence, and analyst decisions.

## Security Principles

- Signed service-to-service requests
- Role-based analyst permissions
- Immutable incident audit records
- Secrets supplied only through environment variables

## Project Status

This repository contains a portfolio-ready system design and metadata set. The scope is intentionally limited to a demonstrable concept rather than a production deployment.

## License

MIT License
