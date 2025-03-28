package com.inteli.web_api.api.Persistence;

//import com.inteli.web_api.api.Persistence.ZoneRepository;
import com.inteli.web_api.api.model_neo4j.Zone;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ZoneService {

    private final ZoneRepository zoneRepository;

    @Autowired
    public ZoneService(ZoneRepository zoneRepository) {
        this.zoneRepository = zoneRepository;
    }

    // Método que busca e retorna as zonas relacionadas com base no zoneId
    public List<Zone> getZonesRelated(Long zoneId) {
        return zoneRepository.findByRelatedZonesId(zoneId);
    }
}
