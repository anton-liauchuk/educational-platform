# 2. Integration events.
Date: 2020-03-04

## Status
Accepted

## Context
For implementing event-driven application, the platform should be available for communication with integration events.

## Decision
We will start from standard Spring Events classes: ApplicationListener, ApplicationEvent without dependency to external middleware component. We can add custom features to Spring functionality when it's needed.
todo: For now, all events will be stored in integration-events module. But this solution should be reviewed. Integration events should be published after successful transaction.
- https://devblogs.microsoft.com/cesardelatorre/domain-events-vs-integration-events-in-domain-driven-design-and-microservices-architectures/

## Course contract distribution

The course integration-event module is the unit of reuse and publication. Build its
versioned artifact without releasing the full monolith:

```powershell
.\gradlew.bat :courses:courses-integration-events:publishCourseEventsPublicationToContractReleasesRepository
```

This task writes the JAR, Maven POM, and Gradle metadata to
`courses/integration-events/build/contract-releases`. The current coordinate is
`com.educational.platform:courses-integration-events:0.1.0`.
Use a new publication version when releasing a contract change. Core monolith
modules can still use their existing Gradle project dependencies. The publication
task writes a local repository and does not upload an artifact to a remote service.
