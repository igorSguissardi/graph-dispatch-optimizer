package com.gale_shapley_algorithm.Persistence;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.neo4j.driver.AuthTokens;
import org.neo4j.driver.Driver;
import org.neo4j.driver.GraphDatabase;
import org.neo4j.driver.QueryConfig;

public class Zone {

  private Driver driver;
  final String dbUri = "neo4j+s://5888eb18.databases.neo4j.io";
  final String dbUser = "neo4j";
  final String dbPassword = "LNbDsu2Zx2ZfMkOEYx3fcBELCL-t2AkLJZGmaW2WmUo";

  public Zone() {
    this.driver = GraphDatabase.driver(dbUri, AuthTokens.basic(dbUser, dbPassword));
  }

  public List<Integer> getZonesRelated(Integer zoneId) {
    List<Integer> relatedZones = new ArrayList<>();
    String query = "MATCH (:Zone {id: $zoneId})-[:HAS_CURRENCY]->(related:Zone) RETURN related.id AS id";
    var result = driver.executableQuery(query)
            .withParameters(Map.of("zoneId", zoneId))
            .withConfig(QueryConfig.builder().withDatabase("neo4j").build())
            .execute();

    var records = result.records();
    records.forEach(record -> {
        relatedZones.add(record.get("id").asInt());
    });
    return relatedZones;
  }
}
