/**
 * Módulo/Classe: Zone
 * Responsabilidade: Consultar, no banco Neo4j, as zonas relacionadas (vinculadas)
 * a uma dada zona, retornando seus identificadores.
 */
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

  /**
   * Construtor da classe Zone.
   * Inicializa o driver de conexão com o banco Neo4j usando credenciais definidas.
   */
  public Zone() {
    this.driver = GraphDatabase.driver(dbUri, AuthTokens.basic(dbUser, dbPassword));
  }

  /**
   * Retorna uma lista de identificadores de zonas relacionadas a uma zona principal.
   * A relação é definida pela aresta :HAS_CURRENCY no grafo do Neo4j.
   * @param zoneId ID da zona principal para a qual se desejam zonas relacionadas
   * @return Lista de inteiros representando as zonas relacionadas
   */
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
