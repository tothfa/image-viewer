# Statikus HTML Képgaléria Generátor

Egy egyszerű Java alkalmazás, amely rekurzívan bejár egy megadott könyvtárszerkezetet, és statikus HTML képgalériát generál a benne található képekből.

## Főbb funkciók
- **Támogatott formátumok:** `.jpg`, `.jpeg`, `.png` (kis- és nagybetűtől függetlenül).
- **Hierarchikus navigáció:** Minden mappában létrehoz egy `index.html` tartalomjegyzéket *Start Page* és szülőmappa (`..`) hivatkozásokkal.
- **Képnézegető oldalak:** Minden képhez külön `.html` oldal készül előző/következő lapozással és a mappába való visszalépéssel.
- **Teljes hordozhatóság:** Kizárólag relatív linkeket használ, így a generált galéria bárhová áthelyezhető.

## Használat

### Fordítás
```bash
javac *.java
```

### Futtatás
Add meg parancssori argumentumként a feldolgozandó gyökérkönyvtár elérési útját:
```bash
java Main /utvonal/a/kepekhez
```

## Makefile parancsok
- `make` – kilistázza a Makefile tartalmát.
- `make clean` – rekurzívan törli az összes generált `.html` fájlt az aktuális mappából és almappáiból.
- `make clean DIR=/utvonal/a/mappahoz` – csak a megadott mappából törli a `.html` fájlokat.
