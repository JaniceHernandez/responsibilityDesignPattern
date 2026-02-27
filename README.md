# Automated Waste Management System

This project implements an automated waste management system using the **Chain of Responsibility** design pattern. The system efficiently handles different types of waste containers, ensuring that each type of waste is collected and disposed of by the appropriate collector.

## Overview

Municipalities and cities face challenges in efficiently collecting and disposing of waste. This system automates the process by triggering the appropriate waste collector based on the type and capacity of each container.

## UML Class Diagram
<img width="1686" height="1290" alt="responsibilityPattern UML Diagram" src="https://github.com/user-attachments/assets/e5176fa8-704e-4aeb-b2b9-7feb5a35e04a" />

## Components

The elements of the **Chain of Responsibility** design pattern in this system include:

### Request
- Represents the action or operation that needs to be performed.
- In this system, the request is a **WasteContainer** that needs collection and disposal.

### Handler
- An object that can process the request.
- In this system, the **WasteCollector** interface defines the handler behavior, deciding whether it can process the waste container or pass it along the chain.

### Chain
- A series of handlers linked together.
- In this system, the **WasteCollectionChain** connects multiple collectors (Organic, Recyclable, Hazardous) in a defined sequence.

### Client
- The object that initiates the request.
- In this system, the **AutomatedWasteManagement** main class acts as the client, sending containers into the chain for processing.

### Concrete Handlers
- Specific implementations of the handler interface with logic to process requests.
- In this system:
  - **OrganicWasteCollector** – handles organic waste containers.
  - **RecyclableWasteCollector** – handles recyclable waste containers.
  - **HazardousWasteCollector** – handles hazardous waste containers.

### Context
- The environment in which handlers operate, possibly including additional information required for processing.
- In this system, the context is the **set of waste containers** with their type and capacity, which the collectors use to determine collection actions.
