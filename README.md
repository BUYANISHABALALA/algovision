# AlgoVision

A Java Swing desktop app that animates sorting and searching algorithms step by step, so you can watch how each one works.

## Status

Work in progress. The project setup, the step model and Bubble Sort are done and tested. The playback engine and the user interface are not built yet, so there is nothing to run as an app for now.

## Roadmap

- [x] Project setup (Maven, JUnit 5, GitHub)
- [x] Step model (`Step`, `StepType`)
- [x] Algorithm interface and Bubble Sort, with tests
- [ ] Playback engine and controls
- [ ] Main window and visualisation panel
- [ ] The other five sorts, counters, speed control and custom input
- [ ] Searching (linear and binary), info panel and theme
- [ ] Demo GIF and v1.0 release

## Planned features

- Sorting: Bubble, Selection, Insertion, Merge, Quick and Heap sort
- Searching: Linear and Binary search
- Playback controls: start, pause, resume, step and reset, with a speed slider
- Live counters for comparisons, swaps and passes
- Custom array input and random generation
- An info panel showing each algorithm's complexity
- Later: graph algorithms (BFS, DFS, Dijkstra) and tree traversals

## How it works

Each algorithm runs once, on a copy of the array, and records every action it takes as a list of steps. A playback controller then replays those steps one at a time, and a custom-painted panel draws the array after each step. Because the algorithms contain no Swing code and never change the caller's array, they can be tested on their own.

## Project structure

```
com.algovision
├── model        Step and StepType: one recorded action
├── algorithm    the Algorithm interface and the sorting algorithms
├── controller   (planned) replays steps with a timer
└── ui           (planned) the Swing window and drawing panel
```

## Built with

- Java 17
- Maven
- JUnit 5
- Swing

## Getting started

Requirements: JDK 17 or newer and Apache Maven. Developed with Temurin 17 and Maven 3.10.1.

```
git clone https://github.com/BUYANISHABALALA/algovision.git
cd algovision
mvn test
```

## Why I'm building this

I'm a computer engineering student, and I'm building this to understand how algorithms really work and to practise writing and testing Java.