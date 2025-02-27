package dominio;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

public class DomainTests {

    @Test
    public void testAddress() {
        // Cria uma Zone para ser associada ao Address
        Zone zone = new Zone("Norte", 1);
        Address address = new Address(123456L, 654321L, "Rua A", "Cidade X", zone);
        
        // Verifica se os atributos foram atribuídos corretamente
        assertEquals(123456L, address.getLatitude());
        assertEquals(654321L, address.getLongitude());
        assertEquals("Rua A", address.getStreet());
        assertEquals("Cidade X", address.getCity());
        assertEquals(zone, address.getZone());
    }
    
    @Test
    public void testHomeBase() {
        // Cria um Address para a HomeBase
        Zone zone = new Zone("Sul", 2);
        Address address = new Address(111111L, 222222L, "Rua B", "Cidade Y", zone);
        HomeBase homeBase = new HomeBase(1, address);
        
        // Valida os atributos
        assertEquals(1, homeBase.getId());
        assertEquals(address, homeBase.getAddress());
    }
    
    @Test
    public void testWorker() {
        // Cria uma HomeBase para o Worker
        Zone zone = new Zone("Leste", 3);
        Address address = new Address(333333L, 444444L, "Rua C", "Cidade Z", zone);
        HomeBase homeBase = new HomeBase(2, address);
        Worker worker = new Worker("João", "Leste", 8, 17, homeBase);
        
        // Verifica os atributos do Worker
        assertEquals("João", worker.getName());
        assertEquals("Leste", worker.getRegion());
        assertEquals(8, worker.getInitHour());
        assertEquals(17, worker.getEndHour());
        assertEquals(homeBase, worker.getHomeBase());
    }
    
    @Test
    public void testService() {
        // Cria os objetos necessários para o Service
        Zone zoneAddress = new Zone("Oeste", 4);
        Address address = new Address(555555L, 666666L, "Rua D", "Cidade W", zoneAddress);
        
        Zone zoneWorker = new Zone("Centro", 5);
        Address workerAddress = new Address(777777L, 888888L, "Rua E", "Cidade V", zoneWorker);
        HomeBase homeBase = new HomeBase(3, workerAddress);
        Worker worker = new Worker("Maria", "Centro", 9, 18, homeBase);
        
        // Cria um Service com os dados
        Service service = new Service(1000L, 1100L, 1200L, 101, "Manutenção", "Região 1", "Concluído", 2, worker, address);
        
        // Verifica os atributos do Service
        assertEquals(1000L, service.getOccurrenceUnix());
        assertEquals(1100L, service.getInitUnix());
        assertEquals(1200L, service.getEndUnix());
        assertEquals(101, service.getTypeCode());
        assertEquals("Manutenção", service.getCategory());
        assertEquals("Região 1", service.getRegion());
        assertEquals("Concluído", service.getStatus());
        assertEquals(2, service.getSeverity());
        assertEquals(worker, service.getWorker());
        assertEquals(address, service.getAddress());
    }
    
    @Test
    public void testZone() {
        // Cria uma Zone e verifica seus atributos
        Zone zone = new Zone("Centro", 10);
        assertEquals("Centro", zone.getRegion());
        assertEquals(10, zone.getNumber());
    }
}
