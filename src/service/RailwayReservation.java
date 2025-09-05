package service;

import model.Passenger;
import java.util.*;

public class RailwayReservation {
    private BerthPool lb = new BerthPool("LB", 21, 1);
    private BerthPool mb = new BerthPool("MB", 21, 101);
    private BerthPool ub = new BerthPool("UB", 21, 201);

    private Queue<Passenger> racQueue = new LinkedList<>();
    private Queue<Passenger> wlQueue = new LinkedList<>();
    private Map<Integer, Passenger> confirmed = new HashMap<>();

    private int pnrCounter = 5000;

    public int bookTicket(Passenger p) {
        int pnr = pnrCounter++;
        p.setPnr(pnr);

        if (p.isChild()) {
            p.setStatus("CHILD");
            return pnr;
        }

        // Preference and senior/female priority
        if ((p.isSenior() || p.femaleAlone()) && lb.hasFree()) {
            allocate(p, lb);
        } else if (p.wantsLower() && lb.hasFree()) {
            allocate(p, lb);
        } else if (mb.hasFree()) {
            allocate(p, mb);
        } else if (ub.hasFree()) {
            allocate(p, ub);
        } else if (racQueue.size() < 18) {
            p.setStatus("RAC");
            racQueue.add(p);
        } else if (wlQueue.size() < 10) {
            p.setStatus("WL");
            wlQueue.add(p);
        } else {
            p.setStatus("NOT AVAILABLE");
        }
        return pnr;
    }

    private void allocate(Passenger p, BerthPool pool) {
        int seatNo = pool.allocateSeat();
        p.setStatus("CONFIRMED");
        p.setBerthType(pool.getType());
        p.setSeatNo(seatNo);
        confirmed.put(seatNo, p);
    }

    public void cancelTicket(int pnr) {
        Passenger toCancel = null;
        for (Passenger p : confirmed.values()) {
            if (p.getPnr() == pnr) { toCancel = p; break; }
        }

        if (toCancel != null) {
            confirmed.remove(toCancel.getSeatNo());
            getPool(toCancel.getBerthType()).releaseSeat(toCancel.getSeatNo());

            if (!racQueue.isEmpty()) {
                Passenger fromRac = racQueue.poll();
                allocate(fromRac, getPool(toCancel.getBerthType()));
                if (!wlQueue.isEmpty()) {
                    Passenger fromWl = wlQueue.poll();
                    fromWl.setStatus("RAC");
                    racQueue.add(fromWl);
                }
            }
        }
    }

    private BerthPool getPool(String type) {
        switch (type) {
            case "LB": return lb;
            case "MB": return mb;
            case "UB": return ub;
        }
        return null;
    }

    public void showAvailability() {
        System.out.printf("LB=%d MB=%d UB=%d | RAC=%d WL=%d\n",
                lb.freeCount(), mb.freeCount(), ub.freeCount(),
                racQueue.size(), wlQueue.size());
    }

    public void printChart() {
        System.out.println("=== Confirmed ===");
        for (Passenger p : confirmed.values()) System.out.println(p);
        System.out.println("=== RAC ===");
        for (Passenger p : racQueue) System.out.println(p);
        System.out.println("=== WL ===");
        for (Passenger p : wlQueue) System.out.println(p);
    }
}
