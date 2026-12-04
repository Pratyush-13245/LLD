package com.metro.repository;

import com.metro.model.Station;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class StationRepository {
    private final Map<String, Station> stations = new HashMap<>();

    public void save(Station station) {
        stations.put(station.getId(), station);
    }

    public Optional<Station> findById(String stationId) {
        return Optional.ofNullable(stations.get(stationId));
    }

    public List<Station> findAll() {
        return List.copyOf(stations.values());   // read-only copy
    }
}
