# Dental Clinic Simulator

A discrete event simulation of a dental clinic, with a JavaFX user interface.
Set up the clinic, watch patients move through the rooms, and compare the results.

| Set up | Running | Results |
|---|---|---|
| ![Set up the clinic: service times per room and the patient mix](docs/screenshots/setup.jpg) | ![Simulation running: patients (teeth) moving between rooms, live utilization](docs/screenshots/running.jpg) | ![Results: average wait, time in clinic, utilization per service point](docs/screenshots/results.jpg) |

Patients arrive at random times and come for one of three reasons:

| Visit reason | Route through the clinic |
|---|---|
| Tooth pain | Reception → X-ray → Dentist → Reception |
| Cleaning | Reception → Hygienist → Reception |
| Check-up | Reception → Dentist → Reception |

## Running

Requires **Java 21** and **Maven**.

```
mvn          # build and start the simulator
mvn test     # run the JUnit tests
```

## Database (optional)

Each finished run can be saved to MariaDB. The simulator also works without the database.

1. Create the tables: `mariadb -u root -p < docs/create-database.sql`
2. Create a `.env` file in the project folder:
   ```
   DB_URL=jdbc:mariadb://localhost:3306/dental_clinic_sim
   DB_USER=your_user
   DB_PASSWORD=your_password
   ```

## Documentation

- **Javadoc:** https://users.metropolia.fi/~anastatk/simulator-docs/index.html
- Build it locally with `mvn javadoc:javadoc` and open `docs/apidocs/index.html`.

## Structure (MVC)

| Package | Contents |
|---|---|
| `simu.framework` | General three-phase simulation engine (clock, events, event list) |
| `simu.model` | The dental clinic: patients, service points, visit reasons |
| `simu.data` | Saves runs to the database |
| `controller` | Connects the engine and the UI |
| `view` | JavaFX screens: Set up, Running and Results |

## Team

A team project for the Object-Oriented Programming course at Metropolia University of Applied Sciences.

@gesk-u · @NikaDeg

**My part (NikaDeg):** the core model classes (Customer, ServicePoint, visit reasons and event types), passing the Set up form to the engine with validation messages, the speed and skip controls, and saving finished runs to MariaDB.

Mirrored from [gesk-u/SimulatorGUI](https://github.com/gesk-u/SimulatorGUI). The full commit history is kept.
