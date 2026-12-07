Kathi Péter  

## Feladat leírása

Készítsünk programot, amellyel a közismert amőba játék következő változatát játszhatjuk. Adott egy n × n-es tábla, amelyen a két játékos felváltva X, illetve O jeleket helyez el. Csak olyan mezőre tehetünk jelet, amely még üres. A játék akkor ér véget, ha betelik a tábla (döntetlen), vagy valamelyik játékos kirak 5 egymással szomszédos jelet vízszintesen, függőlegesen vagy átlósan. A program minden lépésnél jelezze, hogy melyik játékos következik, és a tábla egy üres mezőjét kijelölve helyezhessük el a megfelelő jelet. A kiszúrás a játékban az, hogy ha egy játékos eléri a 3 egymással szomszédos jelet, akkor a program automatikusan törli egy jelét egy véletlenszerűen kiválasztott pozícióról (nem biztos, hogy a hármasból), ha pedig 4 egymással szomszédos jelet ér el, akkor pedig kettőt. A program biztosítson lehetőséget új játék kezdésére a táblaméret megadásával (6×6, 10×10, 14×14), és ismerje fel, ha vége a játéknak. Ekkor jelenítse meg, hogy melyik játékos győzött (ha nem lett döntetlen), majd kezdjen automatikusan új játékot.

## program tervezete

A feladatot a Model-View mintára készítettem el. Létrehoztam egy AmobaModel osztályt, ami nem ismeri a grafikus felületet, kizárólag a játék logikáját, szabályait tartalmazza. A MainFrame osztály felelős a grafikus felület megjelenítéséért, illetve a felhasználóval történő interakciók kezeléséért. A kettő osztályt a ModelListener interfész köti össze, úgy hogy a modell értesíti a nézetet, ha egy mező megváltozott vagy vége a játéknak. Ezt a MainFrame osztály valósítja meg. Ez biztosítja, hogy a játék logikája és a grafikus felület független maradjon egymástól.

## osztálydiagram

![osztálydiagram](osztalydiagram.png)

## típusok osztályleírása

* **Player:** Felsorolási típus. Egy mező állapotát reprezentálja, aszerint, hogy ki áll rajta.
* **Point:** Segédosztály, amely egy mező koordinátáit tárolja, illetve getterekkel visszaadja azokat.
* **ModelListener:** Interfész, ez köti össze a modellt és a nézetet. Két eseményt definiál: egy mező állapotának megváltozását és a játék végét.
* **AmobaModel:** Ez az osztály a játék modellje. Ez felelős a játék logikájáért és a szabályokért. Kétdimenziós tömbben tárolja a mezők állapotát, a pálya méretét, üres mezők számát, illetve, hogy melyik játékos következik. Ezen felül felelős egy játékbeli lépés végrehajtásáért, a vonalhosszak meghatározásáért, a bábuk véletlenszerű törléséért és értesíti a MainFrame osztályt az esetleges változásokról.
* **MainFrame:** A JFrame osztály leszármazottja. Létrehozza a grafikus felületet, illetve kezeli a felhasználói interakciókat. Implementálja a ModelListener interfészt, ezzel biztosítva, hogy a szabályok miatti változás látható is legyen.

## Esemény-Eseménykezelő párosítások és tevékenységek

A programban kettőféle eseménykezelés történik. Az egyik a felhasználói felület komponenseinek eseményei, a másik pedig a modell által kiváltott események.

| Kiváltó esemény | Eseménykezelő | Tevékenység rövid leírása |
| --- | --- | --- |
| Új játék menüpontok kiválasztása | A menüpontokhoz rendelt lambda kifejezés | Példányosít egy új modellt, a megfelelő páylamérettel, majd újrarajzolja a grafikus felületet |
| Játéktábla mezőjére kattintás | A gombhoz rendelt lambda kifejezés | Meghívja a AmobaModel.step metódust, majd frissíti a státuszsor szövegét |
| Mező állapotának megváltozása a modellben | MainFrame.fieldChanged metódus | Frissíti a megfelelő mező színét és feliratát |
| Játék vége esemény a modellben | MainFrame.gameOver metódus | Felugró ablakban jelzi a játék kimenetelét majd új játékot indít a jelenlegi páylamérettel |
