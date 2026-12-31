# Project Plan

Create a Dessert Recipes application using Jetpack Compose. The app must be large-screen friendly, utilizing a List-Detail flow suitable for tablets and phones. Include a grid of recipe cards, showing the recipe image and title. Tapping a recipe should open a detail view with a large "hero" image at the top, with ingredients and cooking instructions below it. Note: The user specifically requires support for tablets, large screens, and a responsive/adaptive List-Detail flow.

## Project Brief

# Project Brief: Dessert Recipes App

## Features
1. **Recipe Grid View**: A visually appealing grid displaying dessert recipes, featuring a thumbnail image and title for each item.
2. **Recipe Detail View**: A comprehensive screen for each recipe containing a prominent "hero" image at the top, followed by a list of ingredients and step-by-step cooking instructions.
3. **Adaptive List-Detail Flow**: A responsive user interface that seamlessly transitions between a single-pane navigation flow on mobile phones and a side-by-side list-and-detail view on tablets and large screens.

## High-Level Technical Stack
* **Language**: Kotlin
* **UI Framework**: Jetpack Compose
* **Navigation**: Jetpack Navigation 3 (State-driven navigation approach)
* **Adaptive Layouts**: Compose Material Adaptive library (specifically leveraging List-Detail pane scaffolding for large screens)
* **Asynchronous Operations**: Kotlin Coroutines (for off-main-thread tasks and state management)
* **Image Loading**: Coil (Compose-compatible library for loading and caching remote or local recipe images)

## Implementation Steps

