package inteli;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Representa um serviço de atendimento, incluindo informações sobre a ocorrência,
 * categoria, região, status, severidade, trabalhador responsável e endereço.
 */
public class Service {

    private String noteId;
    private ZonedDateTime occurrenceUnix;
    private long initUnix;
    private long endUnix;
    private int typeCode;
    private String category;
    private String region;
    private String status;
    private int severity;
    private Worker worker;
    private Address address;
    private DateTimeFormatter isoFormatter = DateTimeFormatter.ISO_DATE_TIME;

    /**
     * Constrói um objeto Service com os dados especificados.
     *
     * @param occurrenceUnix o timestamp da ocorrência em formato Unix
     * @param initUnix       o timestamp de início do serviço em formato Unix
     * @param endUnix        o timestamp de término do serviço em formato Unix
     * @param typeCode       o código do tipo do serviço
     * @param category       a categoria do serviço
     * @param region         a região onde o serviço foi realizado
     * @param status         o status do serviço
     * @param severity       a severidade do problema atendido
     * @param worker         o trabalhador responsável pelo serviço
     * @param address        o endereço onde o serviço foi realizado
     */
    public Service(String occurrenceDate, long initUnix, long endUnix, int typeCode, 
                   String category, String region, String status, int severity, Address address, String noteId) {

        ZonedDateTime dateTime = ZonedDateTime.parse(occurrenceDate, isoFormatter);

        this.setNoteId(noteId);
        this.setOccurrenceDate(dateTime);
        this.setInitUnix(initUnix);
        this.setEndUnix(endUnix);
        this.setTypeCode(typeCode);
        this.setCategory(category);
        this.setRegion(region);
        this.setStatus(status);
        this.setSeverity(severity);
        this.setWorker(worker);
        this.setAddress(address);
    }

    /**
     * Constrói um objeto Service com os dados especificados.
     *
     * @param occurrenceDate o timestamp da ocorrência em formato Unix
     * @param initUnix       o timestamp de início do serviço em formato Unix
     * @param endUnix        o timestamp de término do serviço em formato Unix
     * @param typeCode       o código do tipo do serviço
     * @param category       a categoria do serviço
     * @param region         a região onde o serviço foi realizado
     * @param status         o status do serviço
     * @param severity       a severidade do problema atendido
     * @param worker         o trabalhador responsável pelo serviço
     * @param address        o endereço onde o serviço foi realizado
     */
    public Service(ZonedDateTime occurrenceDate, long initUnix, long endUnix, int typeCode, 
                   String category, String region, String status, int severity, Address address, String noteId) {
        
        this.setNoteId(noteId);
        this.setOccurrenceDate(occurrenceDate);
        this.setInitUnix(initUnix);
        this.setEndUnix(endUnix);
        this.setTypeCode(typeCode);
        this.setCategory(category);
        this.setRegion(region);
        this.setStatus(status);
        this.setSeverity(severity);
        this.setAddress(address);
    }

    /**
     * Retorna o id da nota.
     * @return o id da nota
     */
    public String getNoteId() {
        return noteId;
    }

    /**
     * Define o id da nota.
     * @param noteId o novo id da nota
     */
    public void setNoteId(String noteId) {
        this.noteId = noteId;
    }

    /**
     * Retorna o timestamp da ocorrência.
     *
     * @return o timestamp da ocorrência em formato Unix
     */
    public ZonedDateTime getOccurrenceDate() {
        return occurrenceUnix;
    }

    /**
     * Define o timestamp da ocorrência.
     *
     * @param occurrenceUnix o novo timestamp da ocorrência em formato Unix
     */
    public void setOccurrenceDate(ZonedDateTime occurrenceUnix) {
        this.occurrenceUnix = occurrenceUnix;
    }

    /**
     * Retorna o timestamp de início do serviço.
     *
     * @return o timestamp de início em formato Unix
     */
    public long getInitUnix() {
        return initUnix;
    }

    /**
     * Define o timestamp de início do serviço.
     *
     * @param initUnix o novo timestamp de início em formato Unix
     */
    public void setInitUnix(long initUnix) {
        this.initUnix = initUnix;
    }

    /**
     * Retorna o timestamp de término do serviço.
     *
     * @return o timestamp de término em formato Unix
     */
    public long getEndUnix() {
        return endUnix;
    }

    /**
     * Define o timestamp de término do serviço.
     *
     * @param endUnix o novo timestamp de término em formato Unix
     */
    public void setEndUnix(long endUnix) {
        this.endUnix = endUnix;
    }

    /**
     * Retorna o código do tipo do serviço.
     *
     * @return o código do tipo do serviço
     */
    public int getTypeCode() {
        return typeCode;
    }

    /**
     * Define o código do tipo do serviço.
     *
     * @param typeCode o novo código do tipo do serviço
     */
    public void setTypeCode(int typeCode) {
        this.typeCode = typeCode;
    }

    /**
     * Retorna a categoria do serviço.
     *
     * @return a categoria do serviço
     */
    public String getCategory() {
        return category;
    }

    /**
     * Define a categoria do serviço.
     *
     * @param category a nova categoria do serviço
     */
    public void setCategory(String category) {
        this.category = category;
    }

    /**
     * Retorna a região onde o serviço foi realizado.
     *
     * @return a região do serviço
     */
    public String getRegion() {
        return region;
    }

    /**
     * Define a região onde o serviço foi realizado.
     *
     * @param region a nova região do serviço
     */
    public void setRegion(String region) {
        this.region = region;
    }

    /**
     * Retorna o status do serviço.
     *
     * @return o status do serviço
     */
    public String getStatus() {
        return status;
    }

    /**
     * Define o status do serviço.
     *
     * @param status o novo status do serviço
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * Retorna a severidade do serviço.
     *
     * @return a severidade do serviço
     */
    public int getSeverity() {
        return severity;
    }

    /**
     * Define a severidade do serviço.
     *
     * @param severity a nova severidade do serviço
     */
    public void setSeverity(int severity) {
        this.severity = severity;
    }

    /**
     * Retorna o trabalhador responsável pelo serviço.
     *
     * @return o trabalhador responsável
     */
    public Worker getWorker() {
        return worker;
    }

    /**
     * Define o trabalhador responsável pelo serviço.
     *
     * @param worker o novo trabalhador responsável
     */
    public void setWorker(Worker worker) {
        this.worker = worker;
    }

    /**
     * Retorna o endereço onde o serviço foi realizado.
     *
     * @return o endereço do serviço
     */
    public Address getAddress() {
        return address;
    }

    /**
     * Define o endereço onde o serviço foi realizado.
     *
     * @param address o novo endereço do serviço
     */
    public void setAddress(Address address) {
        this.address = address;
    }
}