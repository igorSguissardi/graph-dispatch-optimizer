package com.inteli.web_api.api.controller;



import com.inteli.web_api.api.model_neo4j.Zone;
import com.inteli.web_api.api.Persistence.ZoneService; 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class ZoneController {

    private final ZoneService zoneService;

    @Autowired
    public ZoneController(ZoneService zoneService) {
        this.zoneService = zoneService;
    }

    // Endpoint para buscar zonas relacionadas.
    // Exemplo de URL: GET http://localhost:8080/zones/related?zoneId=1
    @GetMapping("/zones/related")
    public List<Zone> getRelatedZones(@RequestParam Long zoneId) {
        return zoneService.getZonesRelated(zoneId);
    }
}
