# Prüfungsaufgabe Programmierung 1

## Hintergrund

In dieser Aufgabe lesen Sie einen Datensatz mit unterschiedlichen Informationen über Studierende - insbesondere die GPA-Scores (repräsentativ für die Prüfungsleistung) vor und nach Ablauf des Semesters, die psychische Belastung und die Nutzung von KI - ein und berechnen einige grundlegende Metriken.

Den Datensatz mit einigen weiteren Details dazu finden Sie auf kaggle: [Impact of AI on Students](https://www.kaggle.com/datasets/laveshjadon/ai-impact-on-students?resource=download). Die relevante Datei befindet sich auch direkt in diesem Repository unter [data/ai_student_impact.csv](data/ai_student_impact.csv), Sie brauchen also nichts selber von kaggle herunterladen. Der Link ist rein informativ, falls Sie sich weitere Hintergrundinformationen anschauen wollen. 

## Benotung

Die Aufgabe ist wie die Übungsaufgaben aufgebaut. Es gibt wieder automatisierte Tests, die Sie über die Test-Klassen oder im Gradle-Menü über Tasks->Verification->Test ausführen können.

Zusätzlich gibt es in der Klasse `Main` eine `main`-Methode mit einer beispielhaften Anwendung des Codes.

Wie in den Übungen besprochen ist die Grundvoraussetzung zum Bestehen der Prüfung ein lauffähiges Programm. Das bedeutet:

- Die Tests müssen ohne Fehler durchlaufen (wie aus den Übungen bekannt: Die Tests müssen nicht alle erfolgreich durchlaufen, aber sie müssen ohne Fehler startbar sein = alle Methoden müssen zumindest als syntaktisch korrektes Skelett implementiert sein)
- Die `main`-Methode in der `Main`-Klasse muss sich ohne Exception ausführen lassen

Sollten diese beiden Bedingungen nicht erfüllt sein, gilt die Prüfung als "nicht bestanden".

Insgesamt gibt es für die Prüfung 100 Punkte. Davon gibt es 90 Punkte für den Code, diese verteilen sich wie folgt auf die Klassen:

| Klasse      | Punkte |
|-------------|--------|
| Student     | 50     |
| StudentList | 40     |

Jeder erfolgreiche Test gibt dabei 5 Punkte. 

Zusätzlich gibt es noch zwei Anwendungsfragen, für die es auch jeweils 5 Punkte gibt.

## Abgabe

Die Abgabe erfolgt über Moodle. Sie müssen in Moodle fristgerecht:

- Die Datei `Student.java` hochladen
- Die Datei `StudentList.java` hochladen
- Im Freitextfeld die Anwendungsfragen beantworten

# Aufgabenstellung

## Programmieraufgaben

### Student

Implementieren Sie zunächst eine Klasse `Student`, die eine einzelne Person (= eine Zeile aus der Datei ai_student_impact.csv) darstellt. Diese Klasse soll die folgenden Methoden haben:

- `public Student(String line)`: Constructor, der eine Zeile aus der Datei ai_student_impact.csv übergeben bekommt. Es sollen die folgenden Felder aus der Zeile extrahiert werden (Hinweis: die `split()`-Methode im String hilft Ihnen, die einzelnen Werte in der Zeile sind kommagetrennt und die erste Zeile der Datei listet auf, in welcher Reihenfolge die Informationen in jeder Zeile stehen):
    - `String majorCategory`
    - `String yearOfStudy`
    - `double preSemesterGPA`
    - `double postSemesterGPA`
    - `double skillRetention`
    - `double weeklyAIHours`
    - `double traditionalStudyHours`
    - `int perceivedAIDependency`
    - `int anxietyLevel`
- Die folgenden Getter für die o.g. Attribute:
    - `public String getYearOfStudy()`
    - `public String getMajorCategory()`
    - `public double getPreSemesterGPA()`
    - `public double getPostSemesterGPA()` 
    - `public double getWeeklyAIHours()`
    - `public double getTraditionalStudyHours()` 
    - `public int getPerceivedAIDependency()`
    - `public double getSkillRetention()`
    - `public int getAnxietyLevel()`

### StudentList

Die Klasse `StudentList` verwaltet eine Liste von `Student`-Objekten. Ich empfehle Ihnen, hierfür ein Attribut `ArrayList<Student> students` zu verwenden.

Außerdem ist die `StudentList` für die Berechnung einiger Metriken, das Erstellen gefilterter Teillisten und das Einlesen der csv-Datei zuständig.

Die Klasse `StudentList` soll die folgenden Methoden haben:

- `public StudentList()`: Leerer Constructor
- `public StudentList(String datafilepath)`: Constructor, der die Datei mit dem übergebenen Pfad einliest, für jede Zeile (bis auf die erste Header-Zeile) ein `Student`-Objekt erstellt, und jedes der `Student`-Objekte in einer internen Liste speichert. Sollten Sie das mit einer eigenen `main`-Methode testen wollen: Bei der Ausführung des Programms aus IDEA heraus müssen Sie Pfade relativ zum Projektordner angeben, siehe Zeile 4 in der `Main`-Klasse. 
- `public int getNumStudents()`: Gibt die Anzahl der `Student`-Objekte in der internen Liste zurück.
- `public double getAveragePreSemesterGPA()`: Gibt den Durchschnitt der `preSemesterGPA`-Werte aller `Student`-Objekte in der Liste zurück.
- `public double getAveragePostSemesterGPA()`: Gibt den Durchschnitt der `postSemesterGPA`-Werte aller `Student`-Objekte in der Liste zurück.
- `public double getAverageGPAChange()`: Gibt den Durchschnitt der Differenzen der `postSemesterGPA`-Werte und der `preSemesterGPA`-Werte aller `Student`-Objekte in der Liste zurück - also den Durchschnitt der Veränderung der Prüfungsleistung im Semester. 
- `public double getAverageSkillRetention()`: Gibt den Durchschnitt der `skillRetention`-Werte aller `Student`-Objekte in der Liste zurück.
- `public StudentList getListWithAIHours(double maxAIHours, boolean under)`: Gibt eine neue `StudentList` zurück. Diese soll nur diejenigen `Student`-Objekte aus der Liste enthalten, bei denen der `weeklyAIHours`-Wert größer (falls `under` `false` ist) oder kleiner (falls `under` `true` ist) als `maxAIHours` ist.
- `public StudentList getListWithStudyHours(double maxStudyHours, boolean under)`:  Gibt eine neue `StudentList` zurück. Diese soll nur diejenigen `Student`-Objekte aus der Liste enthalten, bei denen der `traditionalStudyHours`-Wert größer (falls `under` `false` ist) oder kleiner (falls `under` `true` ist) als `maxStudyHours` ist.

## Anwendungsfragen

Beantworten Sie in dem Freitextfeld die folgenden Fragen:

- Führen Sie die `main`-Methode aus der `Main`-Klasse aus. Welche Ausgabe bekommen Sie? Geben Sie eine kurze Interpretation der ausgegebenen Werte an (hier gibt es keine "falsche" oder "richtige" Interpretation, die Interpretation soll nur plausibel sein und zeigen, dass Sie sich die Werte angeschaut haben).
- Denken Sie sich eine andere Filterkombination aus und vergleichen Sie auf eine ähnliche Art, wie in der `main`-Methode vorgegeben, diese nach Ihren eigenen Kriterien ausgewählten Studierendengruppen. Geben Sie die Ausgabe Ihres Codes an sowie eine kurze Interpretation der ausgegebenen Werte.
