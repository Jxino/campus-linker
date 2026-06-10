# Architecture

## Overview

Sentinel AI analyzes streaming network telemetry and prioritizes suspicious behavior with an explainable anomaly-detection pipeline.

## Data Flow

1. Kafka receives normalized network events.
1. FastAPI exposes alert and investigation APIs.
1. PyTorch inference workers calculate anomaly scores.
1. PostgreSQL stores incidents, evidence, and analyst decisions.

## Design Goals

- Keep security decisions explainable and reviewable.
- Separate ingestion, analysis, and presentation concerns.
- Preserve evidence integrity without retaining unnecessary sensitive data.
- Allow individual components to scale independently.
