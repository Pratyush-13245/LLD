
package com.metro.model;

public class Station {

    private final String id;
    private final String name;
    private final int zone;

    public Station(String id, String name, int zone) {
        this.id = id;
        this.name = name;
        this.zone = zone;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getZone() {
        return zone;
    }
}
