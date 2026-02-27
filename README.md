# Automated Waste Management System

This project implements an automated waste management system using the **Chain of Responsibility** design pattern. The system efficiently handles different types of waste containers, ensuring that each type of waste is collected and disposed of by the appropriate collector.

## Overview

Municipalities and cities face challenges in efficiently collecting and disposing of waste. This system automates the process by triggering the appropriate waste collector based on the type and capacity of each container.

## UML Class Diagram


## Components

### WasteContainer
- Represents a waste container with a specific type (e.g., Organic, Recyclable, Hazardous) and a capacity.
- Methods:
  - `getType()` - Returns the type of waste.
  - `getCapacity()` - Returns the current capacity of the container.

### WasteCollector (Interface)
- Defines the standard interface for all waste collectors in the chain.
- Methods:
  - `setNextCollector(WasteCollector nextCollector)` - Sets the next handler in the chain.
  - `collect(WasteContainer container)` - Handles the collection of a waste container if applicable.

### Concrete Waste Collectors
- **OrganicWasteCollector** - Handles containers of type "Organic".
- **RecyclableWasteCollector** - Handles containers of type "Recyclable".
- **HazardousWasteCollector** - Handles containers of type "Hazardous".
- Each collector checks if it can handle the container; if not, it passes it to the next collector in the chain.

### WasteCollectionChain
- Initializes and links all concrete waste collectors in a chain.
- Method:
  - `collectWaste(WasteContainer container)` - Starts the collection process by sending the container through the chain.

### Main Class: AutomatedWasteManagement
- Simulates the waste collection process by creating waste containers and passing them through the `WasteCollectionChain`.
- Demonstrates how containers are handled by the appropriate collectors.
