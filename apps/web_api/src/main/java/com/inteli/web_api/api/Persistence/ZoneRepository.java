package com.inteli.web_api.api.Persistence;

import com.inteli.web_api.api.model_neo4j.Zone;

import org.springframework.data.neo4j.repository.Neo4jRepository;

import java.util.List;

/**
 * Repositório para a entidade {@link Zone} que fornece operações CRUD e consultas customizadas
 * sobre o banco de dados Neo4j.
 *
 * <p>
 * Esta interface estende {@link Neo4jRepository} para aproveitar as funcionalidades padrão
 * de persistência, além de definir métodos específicos, como a busca por zonas relacionadas a partir
 * de um identificador de zona.
 * </p>
 */
public interface ZoneRepository extends Neo4jRepository<Zone, Long> {

    /**
     * Encontra todas as zonas que possuem uma relação com a zona cujo identificador é informado.
     *
     * @param zoneId o identificador da zona relacionada
     * @return uma lista de instâncias de {@link Zone} que estão relacionadas à zona especificada
     */
    List<Zone> findByRelatedZonesId(Long zoneId);
}
