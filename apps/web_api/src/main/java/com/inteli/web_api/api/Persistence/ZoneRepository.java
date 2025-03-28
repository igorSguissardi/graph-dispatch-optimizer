package com.inteli.web_api.api.Persistence;

import com.inteli.web_api.api.model_neo4j.Zone;

import org.springframework.data.neo4j.repository.Neo4jRepository;

import java.util.List;

public interface ZoneRepository extends Neo4jRepository<Zone, Long> {

    List<Zone> findByRelatedZonesId(Long zoneId);
}
