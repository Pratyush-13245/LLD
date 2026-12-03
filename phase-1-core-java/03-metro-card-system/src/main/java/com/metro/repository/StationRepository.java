package com.metro.repository;

import com.metro.model.Station;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StationRepository {
    private final Map<String, Station> stations = new HashMap<>();

    public void save(Station station) {
        stations.put(station.getId(), station);
    }

    public Station findById(String stationId) {
        return stations.get(stationId);
    }
    public List<Station> findAll() {
        List<Station> stationList = stations.values().stream().collect(Collectors.toList());
        return stationList;
    }
}
