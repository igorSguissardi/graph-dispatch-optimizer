package com.gale_shapley_algorithm.Persistence;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.neo4j.driver.AuthTokens;
import org.neo4j.driver.Driver;
import org.neo4j.driver.GraphDatabase;
import org.neo4j.driver.QueryConfig;

/**
 * Classe responsável por gerenciar a conexão com o banco de dados Neo4j e executar consultas relacionadas às zonas.
 * 
 * <p>
 * Essa classe utiliza o driver do Neo4j para estabelecer conexão com o banco de dados e fornece métodos para
 * recuperar zonas relacionadas a um identificador de zona, através de queries específicas.
 * </p>
 */
public class Zone {

  private Driver driver;
  final String dbUri = "neo4j+s://5888eb18.databases.neo4j.io";
  final String dbUser = "neo4j";
  final String dbPassword = "LNbDsu2Zx2ZfMkOEYx3fcBELCL-t2AkLJZGmaW2WmUo";

  /**
   * Construtor que inicializa o driver do Neo4j utilizando as credenciais e a URI especificadas.
   */
  public Zone() {
    this.driver = GraphDatabase.driver(dbUri, AuthTokens.basic(dbUser, dbPassword));
  }

  /**
   * Recupera as zonas relacionadas a partir de um identificador de zona.
   * 
   * <p>
   * Esse método executa uma consulta no banco de dados Neo4j que busca zonas relacionadas a partir 
   * da relação {@code HAS_CURRENCY} entre nós do tipo Zone, filtrando pelo {@code id} especificado.
   * </p>
   *
   * @param zoneId o identificador da zona para a qual se deseja obter as zonas relacionadas
   * @return uma lista de inteiros representando os identificadores das zonas relacionadas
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
