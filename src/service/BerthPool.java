package service;

import java.util.TreeSet;

public class BerthPool {
    private String type;
    private TreeSet<Integer> freeSeats;

    public BerthPool(String type, int capacity, int startNo) {
        this.type = type;
        this.freeSeats = new TreeSet<>();
        for (int i = 0; i < capacity; i++) {
            freeSeats.add(startNo + i);
        }
    }

    public boolean hasFree() { return !freeSeats.isEmpty(); }

    public int allocateSeat() { return freeSeats.pollFirst(); }

    public void releaseSeat(int seatNo) { freeSeats.add(seatNo); }

    public int freeCount() { return freeSeats.size(); }

    public String getType() { return type; }
}
