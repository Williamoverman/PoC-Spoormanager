# Spoormanager Applicatie - Technische Documentatie

**Naam:** William Overman

**Studentnummer:** 568354

**Repository:** [GitLab link](https://gitlab.com/saxionnl/hbo-ict/2.1-complex-data-structures/2025-26/ehi2v.sa/07)

---

## Referenties

Bij sommige datastructuren heb ik een referentie gebruikt om mij te helpen bij het implementeren, hieronder staan welke bronnen/prompt ik heb gebruikt

- HashMap implementatie: https://codingtechroom.com/question/implement-custom-hashmap-java
- AVL Tree: https://claude.ai/share/ec966d81-a9c8-4f67-96af-0f2d296324d2
- Heap: https://www.geeksforgeeks.org/java/heap-implementation-in-java/

---

## Klassendiagram

![Klassendiagram Applicatie](klassendiagramApplicatie.svg)

---

## Overzicht Applicatieklassen

| Klasse | Broncode | Wat doet het? |
|--------|----------|---------------|
| **Main** | [Main.java](../src/nl/saxion/cds/Main.java) | Start alles |
| **RailwayNetwork** | [RailwayNetwork.java](../src/nl/saxion/cds/application/RailwayNetwork.java) | Laadt stations + sporen, berekent routes |
| **Station** | [Station.java](../src/nl/saxion/cds/application/Station.java) | Station met naam, code, plek |
| **Track** | [Track.java](../src/nl/saxion/cds/application/Track.java) | Verbinding tussen 2 stations |
| **Coordinate** | [Coordinate.java](../src/nl/saxion/cds/application/Coordinate.java) | Plek op aarde (lat, lon) |
| **RoutePanel** | [RoutePanel.java](../src/nl/saxion/cds/application/panel/RoutePanel.java) | Tekent kaart + routes |
| **StationInformationPanel** | [StationInformationPanel.java](../src/nl/saxion/cds/application/panel/StationInformationPanel.java) | Zoek station op naam |
| **StationReader** | [StationReader.java](../src/nl/saxion/cds/csv/StationReader.java) | Leest stations.csv |
| **TracksReader** | [TracksReader.java](../src/nl/saxion/cds/csv/TracksReader.java) | Leest tracks.csv |

---

## Gedetailleerde Klassendocumentatie

### RailwayNetwork

**Bron:** [RailwayNetwork.java](../src/nl/saxion/cds/application/RailwayNetwork.java)

#### Constructor `RailwayNetwork(...)`

Laadt alles uit CSV.

- **SaxGraph** `graph`  
  *Waarom?* Netwerk -> stations + verbindingen.  
  *Hoe snel?* O(1) om verbinding toe te voegen.

- **SaxHashMap** `stationByCode`  
  *Waarom?* Zoek station op code -> direct gevonden.  
  *Hoe snel?* O(1) lookup.

- **SaxList** `allStations`  
  *Waarom?* Alle stations op een rij.  
  *Hoe snel?* O(N) om alles door te lopen.

#### `loadStations(...)` / `loadTracks(...)`

- **SaxList** (van reader)  
  *Waarom?* Regels één voor één toevoegen.  
  *Hoe snel?* O(1) per regel -> totaal O(N).

#### `searchStations(...)`

- **SaxList** (resultaat)  
  *Waarom?* Alle gevonden stations in een lijst.  
  *Hoe snel?* O(N) -> kijk naar elk station.

#### `shortestPath(...)`

- **SaxList** (pad)  
  *Waarom?* Pad -> lijstje met stappen.  
  *Hoe snel?* O(K) -> K = aantal stukken in route.

#### `roundTrip(...)`

- **SaxQueue** (meerdere paden)  
  *Waarom?* Eerst pad 1, dan pad 2, etc.  
  *Hoe snel?* O(1) om pad toe te voegen of te pakken.

#### `minimumCostSpanningTree()`

- **SaxGraph** (MCST)  
  *Waarom?* Alle stations verbonden, zo weinig mogelijk spoor.  
  *Hoe snel?* O(E log V) -> E = sporen, V = stations.

#### `getPathLength(...)`

- **SaxList** (pad)  
  *Waarom?* Tel alle stukjes op.  
  *Hoe snel?* O(K) -> K = aantal stukken in pad.

---

### RoutePanel

**Bron:** [RoutePanel.java](../src/nl/saxion/cds/application/panel/RoutePanel.java)

#### `calcPositions()`

- **SaxList** `stationX`, `stationY`  
  *Waarom?* Voor elk station een plek op scherm.  
  *Hoe snel?* O(N) -> 1 keer per station.

#### `selectStation(...)`

- **SaxList** `selected`  
  *Waarom?* Gekozen stations bewaren.  
  *Hoe snel?* O(N) of O(1) ligt aan of je round trip of van a naar b kiest.

- **SaxList** `path`  
  *Waarom?* Route tekenen.  
  *Hoe snel?* O(K) -> K = stukken in route.

- **SaxQueue** `tripPaths`  
  *Waarom?* Rondreis: pad 1, pad 2, etc.  
  *Hoe snel?* O(1) om pad te pakken.

#### `drawPath(...)`

- **SaxList** (pad) + **SaxList** (stations)  
  *Hoe snel?* O(K × N) -> voor elk stuk spoor zoek je station (kan beter).

#### `drawMCST(...)`

- **SaxGraph** `mcst`  
  *Waarom?* Alle groene lijnen tekenen.  
  *Hoe snel?* O(V + E) -> 1 keer per station + spoor.

---

### StationInformationPanel

**Bron:** [StationInformationPanel.java](../src/nl/saxion/cds/application/panel/StationInformationPanel.java)

#### `handleStationSearch()`

- **SaxList** `currentMatches`  
  *Waarom?* Alle stations die passen bij zoekwoord.  
  *Hoe snel?* O(N) -> 1 keer door alle stations.

#### `createSelectionButtons()`

- **SaxList** `selectionButtons`  
  *Waarom?* Knoppen maken voor elk gevonden station.  
  *Hoe snel?* O(M) -> M = aantal gevonden stations.

---

### CSV Readers (`readAll()`)

- **SaxList**  
  *Waarom?* Regels uit bestand -> lijst.  
  *Hoe snel?* O(N) -> 1 object per regel.

---

## Waarom geen AVL Tree, MinHeap of Stack in de *applicatie*?

> **Let op:** Ik gebruik **wel** `SaxHeap` (minheap) en `SaxStack` **in de `SaxGraph` klasse**.  
> Maar **in mijn applicatie code (RailwayNetwork, RoutePanel, etc.) gebruik ik ze niet**.

| Structuur | Waarom *niet* gebruikt in app? |
|---------|-------------------------------|
| **AVL Tree** | Ik zoek stations op **code** `SaxHashMap` is **O(1)**, AVL zou **O(log N)** zijn -> langzamer. |
| **MinHeap** | Wordt al gebruikt **in `SaxGraph`**. In mijn code hoef ik alleen resultaat te tonen. |
| **Stack** | In app alleen lijsten -> volgorde is genoeg, geen LIFO nodig. |

---

## Conclusie

Ik gebruik:

- **SaxGraph** -> netwerk + slimme routes
- **SaxHashMap** -> station op code -> direct gevonden (O(1))
- **SaxList** -> dingen op een rij -> makkelijk doorlopen (O(N))
- **SaxQueue** -> rondreis paden -> netjes op volgorde (O(1))

Alles is simpel, snel genoeg en duidelijk.