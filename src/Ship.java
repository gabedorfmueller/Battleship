package battleship;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Ship {
    private final int size;
    private final List<Coordinate> coordinates = new ArrayList<>();
    private final Set<Coordinate> hits = new HashSet<>();

    public Ship(int size) {
        this.size = size;
    }

    public int getSize() {
        return size;
    }

    public void addCoordinate(Coordinate c) {
        coordinates.add(c);
    }

    public List<Coordinate> getCoordinates() {
        return coordinates;
    }

    public boolean occupies(Coordinate c) {
        return coordinates.contains(c);
    }

    public void registerHit(Coordinate c) {
        if (occupies(c)) {
            hits.add(c);
        }
    }

    public boolean isSunk() {
        return hits.size() == coordinates.size();
    }
}