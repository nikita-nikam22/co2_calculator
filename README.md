# CO2 Travel Calculator

A console-based Java application that calculates the CO2 emissions of
university and home-country travel.

The application asks the user to enter:

- the travel purpose;
- the transport mode;
- the distance in kilometres;
- the frequency of the journey;
- a specific car model when travelling by car.

The application records each travel segment, calculates its emissions, and
prints separate totals for university travel and home-country travel.

## Project structure

```text
co2_calculator/
|-- .github/workflows/ci.yml
|-- src/
|   |-- app/Co2EmissionCalc.java
|   |-- CarModel.java
|   |-- EmissionFactor.java
|   |-- Main.java
|   |-- TransportMode.java
|   |-- TravelEntry.java
|   `-- TravelPurpose.java
|-- test/
|   |-- CarmodelTest.java
|   |-- Co2EmissionTest.java
|   |-- EmissionfactorTest.java
|   `-- TravelEntryTest.java
|-- build.xml
|-- ivy.xml
`-- README.md
```

## How the application works

The application follows this sequence:

1. The user selects university travel or home-country travel.
2. The user enters the number of transport segments.
3. For each segment, the user selects a transport mode.
4. If the selected mode is a car, the user selects one of the available car
   models.
5. The user enters the distance and frequency.
6. The application calculates the emissions for the segment.
7. The result is added to the appropriate travel-purpose total.
8. The application prints the final university, home-country, and combined
   totals.

The main program is implemented in
[src/Main.java](src/Main.java). It uses a `Scanner` to read input from the
console.

## Calculation

The calculation is implemented in
[src/app/Co2EmissionCalc.java](src/app/Co2EmissionCalc.java):

```text
distance × frequency × emission factor ÷ 1000
```

- Distance is measured in kilometres.
- Frequency is the number of times that distance is counted.
- The emission factor is measured in grams of CO2 equivalent per kilometre.
- The result is converted from grams to kilograms.

For example, a journey of 100 km travelled twice with an emission factor of
80 g CO2e/km produces:

```text
100 × 2 × 80 ÷ 1000 = 16 kg CO2e
```

The application does not automatically add a return journey. A return journey
must be represented by doubling the distance or by entering another segment.

## Main classes

### `Main`

[src/Main.java](src/Main.java) controls the console interface and the complete
application workflow. It:

- reads user input;
- validates the selected purpose, transport mode, car, distance, and
  frequency;
- creates `TravelEntry` objects;
- maintains the university and home-country totals;
- prints the final report.

### `TravelPurpose`

[src/TravelPurpose.java](src/TravelPurpose.java) defines the two supported
purposes:

- `University`
- `Home_country`

### `TransportMode`

[src/TransportMode.java](src/TransportMode.java) defines the supported
transport modes:

- `WALKING`
- `BIKE`
- `CAR`
- `BUS`
- `TRAIN`
- `FLIGHT`

### `EmissionFactor`

[src/EmissionFactor.java](src/EmissionFactor.java) maps each transport mode to
an emission factor. The current factors are:

| Transport mode | Factor | Unit |
| --- | ---: | --- |
| Walking | 0 | g CO2e/km |
| Bike | 0 | g CO2e/km |
| Bus | 80 | g CO2e/km |
| Train | 40 | g CO2e/km |
| Flight | 250 | g CO2e/km |

The car mode does not use a fixed factor. A specific car model must be selected.

### `CarModel`

[src/CarModel.java](src/CarModel.java) stores a car's brand, model name, and
WLTP emission value. The application currently contains ten car models.

### `TravelEntry`

[src/TravelEntry.java](src/TravelEntry.java) represents one travel segment. It
stores the purpose, transport mode, distance, frequency, emission factor, and
calculated total.

## Sources and assumptions

The current emission factors and car values are implemented directly in the
source code. Their original sources have not yet been documented in this
repository.

Before publishing or submitting the calculator as an authoritative result,
the following information should be verified and added:

- the organization that published each value;
- the report or database title;
- the publication year;
- the relevant table or page;
- the exact URL;
- the date on which the source was checked;
- whether each value is per passenger-kilometre or per vehicle-kilometre;
- whether the value includes direct emissions only or lifecycle emissions;
- any conversion or rounding applied to the original value.

The current project assumes that:

- walking and cycling have zero direct operational emissions;
- bus and train values are used as passenger-kilometre factors;
- flight values are used as passenger-kilometre factors;
- frequency is a multiplier and does not represent a specific period unless
  the user defines one;
- the listed car values are suitable for the current calculator model.

These assumptions should be checked against reliable sources before the values
are presented as scientifically verified.

## Tests

The test suite is located in the
[test](test) directory:

- [CarmodelTest.java](test/CarmodelTest.java) tests the car model list and
  values.
- [Co2EmissionTest.java](test/Co2EmissionTest.java) tests the emission
  calculation.
- [EmissionfactorTest.java](test/EmissionfactorTest.java) tests the transport
  factor mapping.
- [TravelEntryTest.java](test/TravelEntryTest.java) tests the storage and
  calculation of travel entries.

The tests use JUnit 5.

## Build and run

The project uses Apache Ant. Java 23 is required.

Compile the project:

```text
ant compile
```

Run the application:

```text
ant run
```

Run the unit tests:

```text
ant test
```

Run mutation tests:

```text
ant mutation-test
```

Run static analysis with SpotBugs:

```text
ant spotbugs
```

Generate code metrics:

```text
ant metrics
```

## GitHub Actions

[.github/workflows/ci.yml](.github/workflows/ci.yml) defines a GitHub Actions
workflow that runs when changes are pushed to the `main` branch.

The workflow contains four jobs:

- **build**: compiles the application;
- **unit-test**: runs unit tests and mutation tests;
- **spotbugs**: performs static analysis;
- **metrics**: generates source-code metrics.

Reports are uploaded as workflow artifacts so they can be downloaded from the
GitHub Actions run page.

## GitHub repository

Repository:
[nikita-nikam22/co2_calculator](https://github.com/nikita-nikam22/co2_calculator)

On GitHub:

- **Code** contains the source files, tests, build configuration, and workflow.
- **Actions** displays the build, test, analysis, and metrics runs.
- **Commits** shows the development history.
- **Issues** can be used to record bugs and improvements.
- **Pull requests** can be used to review proposed changes before merging.

## Limitations

- Emission-factor sources are not yet documented.
- The application does not currently validate non-numeric console input.
- The program uses fixed values rather than a database or external API.
- The calculation does not include all possible lifecycle effects.
- The user interface is console-based rather than graphical.
