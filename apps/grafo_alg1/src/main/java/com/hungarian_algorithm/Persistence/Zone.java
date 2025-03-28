package com.hungarian_algorithm.Persistence;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.neo4j.driver.AuthTokens;
import org.neo4j.driver.Driver;
import org.neo4j.driver.GraphDatabase;
import org.neo4j.driver.QueryConfig;

/**
 * A classe {@code Zone} provê métodos para interagir com o banco de dados Neo4j
 * e obter informações relacionadas a zonas.
 * <p>
 * Exemplo: Obter zonas relacionadas a uma zona específica.
 * </p>
 */
public class Zone {

  private Driver driver;
  final String dbUri = "neo4j+s://5888eb18.databases.neo4j.io";
  final String dbUser = "neo4j";
  final String dbPassword = "LNbDsu2Zx2ZfMkOEYx3fcBELCL-t2AkLJZGmaW2WmUo";

    /**
     * Constrói uma instância de {@code Zone} e inicializa o driver do Neo4j.
     */
    public Zone() {
        this.driver = GraphDatabase.driver(dbUri, AuthTokens.basic(dbUser, dbPassword));
    }

    /**
     * Obtém uma lista de zonas relacionadas à zona especificada.
     * <p>
     * Executa a query para buscar zonas que possuem uma relação (HAS_CURRENCY)
     * com a zona informada.
     * </p>
     *
     * @param zoneId O identificador da zona para a qual se deseja buscar as zonas relacionadas.
     * @return Uma lista de inteiros representando os identificadores das zonas relacionadas.
     */
    public List<Integer> getZonesRelated(Integer zoneId) {
        List<Integer> relatedZones = new ArrayList<>();
        String query = "MATCH (:Zone {id: $zoneId})-[:HAS_CURRENCY]->(related:Zone) RETURN related.id AS id";
        var result = driver.executableQuery(query)
                .withParameters(Map.of("zoneId", zoneId))
                .withConfig(QueryConfig.builder().withDatabase("workerassignment").build())
                .execute();

        var records = result.records();
        records.forEach(record -> {
            relatedZones.add(record.get("id").asInt());
        });
        return relatedZones;
    }
}
