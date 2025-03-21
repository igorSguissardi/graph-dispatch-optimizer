package com.inteli.web_api.api.model_neo4j;

import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Relationship;



import java.util.List;

/**
 * Classe que representa a Zona (Zone) no contexto do Neo4j.
 */
@Node
public class Zone {

    @Id
    private Long id;  // ID da Zona no banco de dados Neo4j
    
    private String region;
    private int number;

    @Relationship(type = "HAS_CURRENCY")
    private List<Zone> relatedZones;  // Relacionamento com outras zonas

    /**
     * Constrói um objeto Zone com a região, número e zonas relacionadas.
     *
     * @param region a região da zona
     * @param number o número associado à zona
     */
    public Zone(String region, int number) {
        this.region = region;
        this.number = number;
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public List<Zone> getRelatedZones() {
        return relatedZones;
    }

    public void setRelatedZones(List<Zone> relatedZones) {
        this.relatedZones = relatedZones;
    }
}
