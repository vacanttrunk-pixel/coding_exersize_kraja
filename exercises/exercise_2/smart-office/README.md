# Smart Office — Console Application

**Smart Office** is a small, single-threaded Java console application that simulates meeting room configuration, booking, occupancy monitoring and device control (AC / lights) using a lightweight observer pattern.

This repository implements a clean package structure under `com.smartoffice` and provides command-line interactions for configuring rooms, booking/cancelling, and adjusting occupants. It is designed as a small demonstration project suitable for learning clean architecture, command pattern, and basic unit testing.

---

## Features

- Configure rooms and per-room capacity
- Book / cancel bookings with simple time parsing
- Add / remove occupants and control device state (AC / lights) via occupancy threshold
- Booking expiration handling
- Observer pattern for occupancy updates
- Clear command pattern for user actions

---

## Project layout

```
com.smartoffice/
 ├── Main.java
 ├── config/OfficeConfig.java
 ├── exception/SmartOfficeException.java
 ├── model/{Room, Booking, DeviceStatus}.java
 ├── service/{RoomService, BookingService}.java
 ├── commands/{Command, BookRoomCommand, CancelBookingCommand, AddOccupantCommand, ConfigureRoomsCommand}.java
 ├── observer/{OccupancyObserver, OccupancySensor, RoomController}.java
 └── util/InputUtil.java
```

Standard Maven layout is expected (source files under `src/main/java/com/smartoffice/...`).

---

## Requirements

- Java 17+ (recommended) or Java 11 (adjust `pom.xml` if needed)
- Maven 3.6+
- (Optional) Any IDE that supports Maven projects (IntelliJ IDEA, Eclipse, VS Code)

---

## Quick start (build & run)

From repository root:

```bash
# build
mvn -B clean package

# run (after building)
java -cp target/smart-office-1.0-SNAPSHOT.jar com.smartoffice.Main
```

Or run from your IDE by pointing to `com.smartoffice.Main`.

---

## Usage / Commands

When you start the app it prints usage hints. Example commands (type them when the app prompts):

```
Config room count 3
Config room max capacity 1 10
Add occupant 1 2
Remove occupant 1 1
Block room 1 09:00 60       # Book room 1 starting at local today 09:00 for 60 minutes
Cancel room 1
List rooms
List bookings
help | exit
```

### Example session

```
> Config room count 2
Office configured with 2 meeting rooms:Room 1,Room 2

> Config room max capacity 1 6
Room 1 maximum capacity set to 6.

> Block 1 09:00 60
Room 1 booked from 09:00 for 60 minutes.

> Add occupant 1 3
Room 1 is now occupied by 3 persons. AC and lights turned on.

> List rooms
Room 1: Capacity=6, Occupants=3
Room 2: Capacity=5, Occupants=0

> List bookings
Booking(Room 1 from 2025-10-01T09:00 to 2025-10-01T10:00)

> exit
Exiting. Goodbye.
```

(Actual timestamps depend on your system timezone and current date/time parsing fallback.)

---

## Notes & design decisions

- **Time parsing**: `BookingService` accepts `HH:mm` for today's time (local) or `yyyy-MM-dd HH:mm` for explicit datetime. Invalid formats fall back to `now`.
- **Occupancy threshold**: Configured in `OfficeConfig` (singleton). Default threshold = `2`.
- **Capacity enforcement**: `RoomService.changeOccupancy` enforces non-negative and capacity upper bound.
- **Booking overlap rule**: Bookings cannot overlap for the same room. Active bookings are considered during checks.
- **Observer**: `OccupancySensor` registers `RoomController` which toggles devices when occupancy crosses threshold.

---

## Contributing

Contributions welcome:

1. Fork the repo
2. Create a feature branch (`git checkout -b feat/awesome`)
3. Make tests + implementation
4. Open a PR with a clear description

Follow the existing code style (simple Java style). Unit tests should be in `src/test/java`.

---

## CI

A minimal GitHub Actions workflow is provided to build and run tests on each push/PR.

---

## License

This project is provided under the MIT License. See `LICENSE` for details.
