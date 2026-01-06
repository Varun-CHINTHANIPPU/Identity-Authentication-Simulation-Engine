# Identity & Authentication Simulation Engine

## Overview
This project is a Java-based simulation engine designed to model common identity and access management (IAM) scenarios. It focuses on authentication flows, authorization checks, and failure conditions typically encountered in real-world systems.

The goal of the project is to practice troubleshooting access issues and documenting IAM-related incidents using realistic log output.

## Features
- Simulated authentication flows
- Single Sign-On (SSO) success and failure scenarios
- Authorization and role-mismatch checks
- Token validation and expiration handling
- Session timeout simulation
- Access-denied scenarios with detailed logging

## Error Scenarios Simulated
- Invalid or expired tokens
- Session expiration
- Authorization failures due to insufficient permissions
- SSO login failures
- Mismatched user roles or claims

## Logging
The engine generates structured logs to represent:
- Authentication failures
- Token-related errors
- Session lifecycle events
- Authorization denials

These logs are used to practice:
- IAM troubleshooting
- Root cause analysis
- Access issue documentation

## Purpose
This project is intended for learning and demonstration purposes. It helps build familiarity with identity systems, access control concepts, and common IAM failure patterns without relying on a live authentication provider.

## Technologies Used
- Java
- Object-oriented design principles
- Console-based logging and simulation
