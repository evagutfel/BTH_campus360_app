# Campus360

[![Android CI](https://github.com/bth-dipt-pa1469/h25-team18-campus360/actions/workflows/android.yml/badge.svg)](https://github.com/bth-dipt-pa1469/h25-team18-campus360/actions/workflows/android.yml)

## Introduction

This app aims to bring a clear overview of BTH to it´s users. It will feature accessible routes as well
as the quickest possible route the user can take to get from one place to another. This app is made
for everyone, from visitors to students, it´s function is appealing to anyone who finds themselves 
lost in BTH.

TODO: Add one or more screenshots of the app, when you finalized the UI.
This will be completed in assignment 2.

## Architecture Overview

TODO: Add simple diagram that explains the architecture.
This will be completed in assignment 2.

## User Stories

| **#** | **As a <type of user>** | **I want/need to <perform a task>**                                | **so that <achieve some goal>**                                                  | **Acceptance Criteria**                   |
| ----- | ------- |--------------------------------------------------------------------|----------------------------------------------------------------------------------|-------------------------------------------|
| US1   | As a user, | I want to search for a lecture room by name or number,             | so that I can arrive on time without confusion.                                  | Return the building letter and pin on a map |
| US1   | As a user, | I want to search for a lecture room by name or number,             | so that I can arrive on time without confusion.                                  | Return the building letter and pin on a map |
| US2   | As a user, | I want to filter locations based on their type,                    | so that I have an overview of all meeting rooms.                                 | Have attributes for all rooms, filter based on that in a list |
| US3   | As a user, | I want visual navigation instructions for a location,              | so that I know in which direction I have to go.                                  | Use icons (arrows, clocks, etc) instead of language |
| US4   | As a user, | I want to explore points of interest like the library or cafeteria | so that I can experience campus life.                                            | Have “POI” attribute that is a popular meeting place (Starbucks machine, EXPEN, etc)                                          |
| US5   | As a user, | I want to search for all rooms on a floor                          | so that I can familiarise myself with all the rooms                              | After specifying a building, view all its floors and lecture halls floor by floor                                          |
| US6   | As a user, | I want to be able to search with different arguments               | so that I can specify if I’m wheelchair-bound, in bad weather                    | The path taken needs to take the arguments into account                                          |
| US7   | As a user, | I want to know where the lifts and ramps are                       | so that I can navigate BTH if I have an ability impairment                       | Use icons and detailed descriptions                                          |
| US8   | As a user, | I want to know the capacity of the place I want to arrive at       | so that I can distinguish visually if I am in the correct location upon arrival  | Have a categorical (S,M,L) representation of capacity for all rooms                                          |

### Development Status

Track the development status of the app.

Use
[ ] for not implemented
[x] for implemented.

[ ] US1

[ ] US2

[ ] US3

[ ] US4

[ ] US5

[ ] US6

[ ] US7

[ ] US8

## How to Use

### Build

TODO: Explain how the whole app can be build as an APK.
This will be completed in next assignments.

### Test

```sh
./gradlew test --rerun-tasks
```

### Run

TODO: Explain how to run the app on device or emulator.
This will be completed in next assignments.

## License
This project is licensed under the MIT License – see the [LICENSE](LICENSE.md) file for details.
