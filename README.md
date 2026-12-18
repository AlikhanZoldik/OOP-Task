# OOP Task 1: Points and Shape

A Java console application that reads point coordinates from a file, builds `Point` objects from them, joins the points into a closed shape and calculates the shape's perimeter, longest side and average side.

## Task

- Fill the source file with 10 random coordinates.
- Read the file, create `Point` objects and form a shape from them.
- The `Point` class calculates the distance from the current point to a destination point.
- The `Shape` class calculates the perimeter and finds the longest and average sides.

## Project structure

| File | Purpose |
|------|---------|
| [Point.java](Point.java) | A point with `x` and `y` coordinates. `distance(Point dest)` returns the Euclidean distance to another point. |
| [Shape.java](Shape.java) | Stores a list of points. Calculates the perimeter, the longest side and the average side. |
| [MyApplication.java](MyApplication.java) | Entry point. Reads `source.txt`, creates the points, adds them to a `Shape` and prints the results. |
| [source.txt](source.txt) | Input data: 10 points, one `x y` pair per line. |

## How it works

1. `MyApplication` reads `source.txt` with a `Scanner`, two numbers at a time (`x` and `y`), and creates a `Point` from each pair.
2. Each point is added to the `Shape` in the order it appears in the file.
3. The shape is closed: its sides are the segments between consecutive points, plus the segment from the last point back to the first. With 10 points the shape has 10 sides.
4. Calculations:
   - **Distance** between two points: √((x₂ − x₁)² + (y₂ − y₁)²), computed with `Math.hypot`.
   - **Perimeter**: the sum of the lengths of all sides.
   - **Longest side**: the maximum side length.
   - **Average side**: perimeter ÷ number of sides.

## Input format

`source.txt` holds coordinates as decimal numbers with a dot as the separator, one point per line:

```
2.5 7.1
8.2 3.4
5.6 9.8
...
```

The program stops with an error if:
- a value is not a number;
- the last point has an `x` but no `y`;
- the file has fewer than 3 points, which is too few to form a shape.

## How to run

Requires JDK 8 or later. From the project folder:

```bash
javac *.java
java MyApplication
```

`source.txt` must be in the folder you run the program from.

## Example output

For the 10 points in the current `source.txt`:

```
Perimeter: 60.3658
Longest side: 8.0050
Average side: 6.0366
```
