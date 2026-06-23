# Music Player - State Design Pattern

## Overview

This project demonstrates the State Design Pattern by implementing a simple music player.

The player can exist in one of three states:

* Playing
* Paused
* Stopped

Each state encapsulates its own behavior and controls the transition to other states.

---

## State Pattern Components

### Context

`MusicPlayer`

Maintains the current state and delegates operations to it.

### Abstract State

`State`

Defines the operations supported by every state:

* play()
* pause()
* resume()
* stop()

### Concrete States

* PlayingState
* PausedState
* StoppedState

Each state determines how an operation behaves and what the next state should be.

---

## State Transitions

```text
Stopped --play(song)--> Playing

Playing --pause()--> Paused

Paused --resume()--> Playing

Playing --stop()--> Stopped

Paused --stop()--> Stopped
```

---

## Why State Pattern?

Without the State Pattern, the music player would require multiple conditional checks based on the current state.

The State Pattern:

* Eliminates large if-else blocks
* Improves maintainability
* Encapsulates state-specific behavior
* Makes state transitions explicit

---

## Example Usage

```java
MusicPlayer player = new MusicPlayer();

Music song = new Music("Believer", 3);

player.play(song);
player.pause();
player.resume();
player.stop();
```

---

## Design Notes

Recording functionality is intentionally not included in the playback state machine.

Playback states are mutually exclusive:

* Playing
* Paused
* Stopped

Recording can coexist with any playback state and would be better modeled as a separate concern or a second state machine.

---

## Design Pattern Category

Behavioral Design Pattern

Reference: Gang of Four (GoF) - State Pattern
