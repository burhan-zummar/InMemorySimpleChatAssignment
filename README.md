# In Memory Simple Chat Assignment

## Assignment Details

* A simple chat interface, similar to what you will see in many familiar mobile apps.

* The output contain all relevant code, tests, explanatory notes, plus any build scripts you would like to include.

## What is included

### Test Coverage

The solution developed “test-first”, have good unit tests, and core functionality is covered.

### Simplicity

Simple as an architectural virtue and a development practice.

### Self-explanatory code

The solution speaks for itself.

## The Problem Statement

Simple demo chat app that has some basic capabilities:

1. Type in a text message and press a send button. The message should appear in a list on the right side of the view.

2. Simulate a reply which appears magically after a 5 second delay. The message should appear on the left beneath the previous message.

## Features
- Send a message
- Simulated reply after 5 seconds
- Left/right aligned messages
- In-memory message storage

## Tech Stack
- Kotlin
- Jetpack Compose
- MVVM
- Coroutines + StateFlow

## FAQ

- **What other functionality is required?**  
  No other capabilities are required. This is not a trick question and there is no single correct answer. We prefer simple, well tested solutions over clever solutions. The complexity of your solution should reflect that of the problem.

- **How should persistence be handled?**  
  In-memory persistence is sufficient for the exercise.