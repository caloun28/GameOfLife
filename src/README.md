# Game of Life

--------------
## Content of work
- [Goal of this work](#goal-of-this-work)
- [Description](#description)
- [System requirements](#system-requirements)
- [Basic structure](#basic-structure)
- [Recommended tests](#recommended-tests)
- [User manual](#user-manual)
- [Conclusion](#conclusion)
## Goal of this work
The aim of this work is to create the Game of Life created by John Conway using `java.swing.*`. This game is supposed to simulate 
the survival of cells according to the given rules. The goal is to make it simple to use, flexible 
and should display every visual state of the simulation.

## Description
This program shows menus and rules as side windows. The main window contains a grid, where it renders 
individual cells that can be either alive or dead. In this window you can start, stop and view the individual 
steps of the game. The game offers you to select a predefined shape.

### Cell survival rules
1. Living cell with 2-3 living neighbours survives, otherwise it dies.
2. Dead cell with exactly 3 living neighbours comes back to life.
---
![Grid](../Grid_screen.png)
![Predefined shapes](../screenOfButtons.png)
---

### Algorithm `nextStep()`
This algorithm uses the rules to calculate the new state of each cell based on the current state of its neighbours.
#### 1. Creating new cell
- New `next` array that contains the updated grid state is created.
#### 2. For every cell on position x,y
- `getAliveNeigh` is called, which counts all alive neighbours cells that are alive


- `next` cells are set on alive or dead according to the rules


- current `cell` grid is overwritten with values from the temporary grid `next`.


- `repaint()` repaints the grid with the new values

## System requirements
For this program you will need:
- Language level: `Java 20`
- Openjdk-22: `Oracle OpenJDK version 22.0.1`

## Basic structure
- `cell:` Is a boolean array for alive cells. Each cell has its row and column position on the rendered grid.


- `MenuFrame and MenuPanel:` The MenuPanel is a graphic component that is displayed on MenuFrame. MenuPanel show the main
menu and option to go to the rules or game.


- `GamePanel, GridPanel and GameFrame:` GridPanel is a rectangle with rendered grid of cell. It's added to the GamePanel
which is a main graphic of the game shown on the GameFrame.


- `RulesFrame and RulesPanel:` RulesPanel is a graphic component that is shown on RulesFrame. RulesPanel displays basic 
rules of the game.


- `FrameState and FrameSwitcher:`FrameState is a class that is giving a state to a current frame. FrameSwitcher is using
the FrameState to switch between each frame.

## Recommended tests
#### 1. Creating a blinker
   - Select 3 cells in a row or in column. It should switch between horizontal and vertical placement with the same shape.
   
#### 2. Selecting text
   - Mark the rules text and try to delete it or rewrite it. It shouldn't be possible. 

## User Manual

### `Menu`
- `Rules button:` Redirects to rules frame.

- `Play button:` Switches to game frame.

### `Rules`
- `Menu button:` Brings you back to menu frame.

### `Game`
- `Selecting cells on the grid:` you can only select alive(cyan) and dead cells(white) by clicking on them.

- `Start/Stop:`Game starts or stops after the start/stop buttons are pressed.

- `Next step:` You can preview every next step with `NEXT STEP` button.

- `Predefined shapes:`There are 2 predefined shapes which you can use to see how the game works.

- `Clearing grid:`To clear grid, you need to click on the `CLEAR` button.
- `Menu button:` Switches to the menu frame.

## Conclusion
If I could choose another topic, I would choose this one again. It was easy and funny to do, during the work, the only 
problem I encountered was creating a cycle for browsing neighbouring cells. There was no problem with coming up with an 
original idea. I wanted to do the start/stop as one button, but it wouldn't be original. I also wanted to do more sophisticated 
shapes, but the game wouldn't be that simple as I wanted.