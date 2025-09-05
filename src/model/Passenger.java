package model;

public class Passenger {
    private String name;
    private int age;
    private char gender;
    private String pref; // LB/MB/UB/SL/SU/NA

    private String status; // CONFIRMED / RAC / WL / CHILD
    private String berthType;
    private Integer seatNo;
    private Integer pnr;

    public Passenger(String name, int age, char gender, String pref) {
        this.name = name;
        this.age = age;
        this.gender = Character.toUpperCase(gender);
        this.pref = pref == null ? "NA" : pref.toUpperCase();
    }

    // Helper methods
    public boolean isChild() { return age < 5; }
    public boolean isSenior() { return age >= 60; }
    public boolean femaleAlone() { return gender == 'F'; }
    public boolean wantsLower() { return "LB".equals(pref); }

    // Getters & Setters
    public String getName() { return name; }
    public int getAge() { return age; }
    public char getGender() { return gender; }
    public String getPref() { return pref; }
    public void setStatus(String status) { this.status = status; }
    public String getStatus() { return status; }
    public void setBerthType(String berthType) { this.berthType = berthType; }
    public String getBerthType() { return berthType; }
    public void setSeatNo(Integer seatNo) { this.seatNo = seatNo; }
    public Integer getSeatNo() { return seatNo; }
    public void setPnr(Integer pnr) { this.pnr = pnr; }
    public Integer getPnr() { return pnr; }

    @Override
    public String toString() {
        if ("CONFIRMED".equals(status)) {
            return String.format("%s (%d,%c) -> CONFIRMED [%s-%d]",
                    name, age, gender, berthType, seatNo);
        } else {
            return String.format("%s (%d,%c) -> %s", name, age, gender, status);
        }
    }
}
