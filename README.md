[README.md](https://github.com/user-attachments/files/36265046/README.md)
<h1 align="center">Draw-America</h1>

<p align="center">
  <b>A Java Swing app that draws every U.S. county and shades it by population,<br>plus a command-line tool to look up and edit county data.</b>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-17%2B-orange?logo=openjdk&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/GUI-Swing%20%2F%20AWT-blue" alt="Swing">
  <img src="https://img.shields.io/badge/Counties-3%2C000%2B-8A8AEE" alt="Counties">
  <img src="https://img.shields.io/badge/Course-CS324E-bf5700" alt="CS324E">
</p>

<p align="center">
  <img width="2122" height="962" alt="Screenshot 2026-12-12 at 11 13 40 AM" src="https://github.com/user-attachments/assets/42a8f2d4-a065-4b69-a438-5ac4e0cbcbff" />
</p>

---

## Features

|---|---|
**Draws the whole U.S.** county coordinates by polygons |
**Population heat map**: (min–max normalized) |
**Look up population** by county FIPS code, by `state` + `county` name, or by state |
**Edit population** by FIPS or by `state` + `county`, saved straight back to the data file |

---

## How the map is drawn

```mermaid
flowchart LR
    A[countyCoords.txt<br/>FIPS · population · polygon] --> B[countyCoords<br/>parse + store]
    B --> C[drawAmerica<br/>find min/max, scale, flip Y]
    C --> D[Shade by population<br/>alpha = pop − min / max − min]
    D --> E[Draw polygon + black border]
```

1. Each county is parsed into `x` / `y` arrays (longitude / latitude).
2. The global min and max are used to scale everything to fit the window.
3. Y is flipped so north is up.
4. Fill color is `rgba(0, 0, 255, shade)`, where `shade` comes from the county's population relative to the least and most populated counties.

---

## Project structure

```
Draw-America/
1.drawAmerica.java      #Swing window + map rendering (main)
2.loadPopulation.java   #Console menu: view / update populations (main)
3.loadFIles.java        #Console menu: print raw data files (main)
4.countyCoords.java     #County model: FIPS, population, polygon coords
5.countyFips.java       #Reads countyFips.csv (FIPS → county, state)
6.stateFips.java        #Reads stateFips.csv (state code → state name)
7.countyCoords.txt      #3 lines per county: FIPS / population / coordinates
8.countyFips.csv        #ex. 01003,Baldwin County
9.stateFips.csv         #ex. 01,ALABAMA
```

### Data format

`countyCoords.txt` repeats a 3-line block for every county:

```
01001                                   ← county FIPS
55869                                   ← population
-86.917595,32.664169 -86.906403,32.536712 ...   ← polygon vertices (lon,lat)
```

---

## Getting started (how to download)

```bash
# 1. Clone
git clone https://github.com/LimeSquare-off/Draw-America.git
cd Draw-America

# 2. Compile
javac *.java

# 3a. Draw the map
java drawAmerica

# 3b. Or use the population lookup / editor
java loadPopulation
```

> Run from the folder that contains the three data files so they can be found.

---

## 💬 Console menu (`loadPopulation`)

```
Press 1  →  View population by county FIPS
Press 2  →  View population by county name + state
Press 3  →  View total population for a state
Press 4  →  Change population by county FIPS
Press 5  →  Change population by county name + state
Press 0  →  Exit
```

---

## Built with

- **Java**: core language, file I/O, collections
- **Swing / AWT**: `JFrame`, `JPanel`, `Graphics.fillPolygon`
- **Plain-text data**: county polygons, FIPS tables

---

<p align="center">Made with ☕ and a lot of polygons.</p>
