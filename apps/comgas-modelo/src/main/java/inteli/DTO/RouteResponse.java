package inteli.DTO;

import java.util.List;

/**
 * Representa a resposta completa de uma rota no formato JSON.
 * 
 * <p>Essa classe encapsula o código de status, as rotas calculadas e os waypoints relacionados à rota.</p>
 */
public class RouteResponse {
    private String code;
    private List<Route> routes;
    private List<Waypoint> waypoints;

    /**
     * Retorna a distância da primeira rota contida na resposta.
     *
     * @return a distância da primeira rota
     */
    public double getDistance() {
        return routes.get(0).getDistance();
    }

    /**
     * Retorna o código associado à resposta.
     *
     * @return o código da resposta
     */
    public String getCode() {
        return code;
    }

    /**
     * Define o código da resposta.
     *
     * @param code o código a ser definido
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * Retorna a lista de rotas.
     *
     * @return a lista de rotas
     */
    public List<Route> getRoutes() {
        return routes;
    }

    /**
     * Define a lista de rotas.
     *
     * @param routes a lista de rotas
     */
    public void setRoutes(List<Route> routes) {
        this.routes = routes;
    }

    /**
     * Retorna a lista de waypoints.
     *
     * @return a lista de waypoints
     */
    public List<Waypoint> getWaypoints() {
        return waypoints;
    }

    /**
     * Define a lista de waypoints.
     *
     * @param waypoints a lista de waypoints
     */
    public void setWaypoints(List<Waypoint> waypoints) {
        this.waypoints = waypoints;
    }
}

/**
 * Representa uma rota principal.
 * 
 * <p>
 * Essa classe contém os detalhes de uma rota, tais como os trechos (legs), o nome do peso utilizado,
 * e os valores de peso, duração e distância.
 * </p>
 */
class Route {
    private List<Leg> legs;
    private String weight_name;
    private double weight;
    private double duration;
    private double distance;

    /**
     * Retorna a lista de trechos que compõem a rota.
     *
     * @return a lista de trechos
     */
    public List<Leg> getLegs() {
        return legs;
    }

    /**
     * Define a lista de trechos da rota.
     *
     * @param legs a lista de trechos
     */
    public void setLegs(List<Leg> legs) {
        this.legs = legs;
    }

    /**
     * Retorna o nome do peso utilizado na rota.
     *
     * @return o nome do peso
     */
    public String getWeight_name() {
        return weight_name;
    }

    /**
     * Define o nome do peso utilizado na rota.
     *
     * @param weight_name o nome do peso
     */
    public void setWeight_name(String weight_name) {
        this.weight_name = weight_name;
    }

    /**
     * Retorna o valor do peso associado à rota.
     *
     * @return o valor do peso
     */
    public double getWeight() {
        return weight;
    }

    /**
     * Define o valor do peso associado à rota.
     *
     * @param weight o valor do peso
     */
    public void setWeight(double weight) {
        this.weight = weight;
    }

    /**
     * Retorna a duração total da rota.
     *
     * @return a duração da rota
     */
    public double getDuration() {
        return duration;
    }

    /**
     * Define a duração total da rota.
     *
     * @param duration a duração da rota
     */
    public void setDuration(double duration) {
        this.duration = duration;
    }

    /**
     * Retorna a distância total da rota.
     *
     * @return a distância da rota
     */
    public double getDistance() {
        return distance;
    }

    /**
     * Define a distância total da rota.
     *
     * @param distance a distância da rota
     */
    public void setDistance(double distance) {
        this.distance = distance;
    }
}

/**
 * Representa um trecho (leg) de uma rota.
 * 
 * <p>
 * Um trecho é composto por um conjunto de passos, um resumo textual e as medidas de peso, duração e distância.
 * </p>
 */
class Leg {
    private List<Step> steps;
    private String summary;
    private double weight;
    private double duration;
    private double distance;

    /**
     * Retorna a lista de passos que compõem o trecho.
     *
     * @return a lista de passos
     */
    public List<Step> getSteps() {
        return steps;
    }

    /**
     * Define a lista de passos que compõem o trecho.
     *
     * @param steps a lista de passos
     */
    public void setSteps(List<Step> steps) {
        this.steps = steps;
    }

    /**
     * Retorna o resumo do trecho.
     *
     * @return o resumo
     */
    public String getSummary() {
        return summary;
    }

    /**
     * Define o resumo do trecho.
     *
     * @param summary o resumo a ser definido
     */
    public void setSummary(String summary) {
        this.summary = summary;
    }

    /**
     * Retorna o valor do peso associado ao trecho.
     *
     * @return o valor do peso
     */
    public double getWeight() {
        return weight;
    }

    /**
     * Define o valor do peso associado ao trecho.
     *
     * @param weight o valor do peso
     */
    public void setWeight(double weight) {
        this.weight = weight;
    }

    /**
     * Retorna a duração do trecho.
     *
     * @return a duração
     */
    public double getDuration() {
        return duration;
    }

    /**
     * Define a duração do trecho.
     *
     * @param duration a duração do trecho
     */
    public void setDuration(double duration) {
        this.duration = duration;
    }

    /**
     * Retorna a distância do trecho.
     *
     * @return a distância
     */
    public double getDistance() {
        return distance;
    }

    /**
     * Define a distância do trecho.
     *
     * @param distance a distância do trecho
     */
    public void setDistance(double distance) {
        this.distance = distance;
    }
}

/**
 * Representa um waypoint (ponto de referência) em uma rota.
 * 
 * <p>
 * Um waypoint contém informações como dica, distância, nome e localização (latitude e longitude).
 * </p>
 */
class Waypoint {
    private String hint;
    private double distance;
    private String name;
    private List<Double> location; // Lista com latitude e longitude

    /**
     * Retorna a dica associada ao waypoint.
     *
     * @return a dica
     */
    public String getHint() {
        return hint;
    }

    /**
     * Define a dica associada ao waypoint.
     *
     * @param hint a dica a ser definida
     */
    public void setHint(String hint) {
        this.hint = hint;
    }

    /**
     * Retorna a distância até o waypoint.
     *
     * @return a distância
     */
    public double getDistance() {
        return distance;
    }

    /**
     * Define a distância até o waypoint.
     *
     * @param distance a distância a ser definida
     */
    public void setDistance(double distance) {
        this.distance = distance;
    }

    /**
     * Retorna o nome do waypoint.
     *
     * @return o nome
     */
    public String getName() {
        return name;
    }

    /**
     * Define o nome do waypoint.
     *
     * @param name o nome a ser definido
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Retorna a localização do waypoint.
     * 
     * <p>A localização é representada por uma lista contendo os valores de latitude e longitude.</p>
     *
     * @return a lista com latitude e longitude
     */
    public List<Double> getLocation() {
        return location;
    }

    /**
     * Define a localização do waypoint.
     * 
     * <p>A localização deve ser fornecida como uma lista contendo dois valores: latitude e longitude.</p>
     *
     * @param location a lista com latitude e longitude
     */
    public void setLocation(List<Double> location) {
        this.location = location;
    }
}

/**
 * Representa um passo (step) em um trecho de rota.
 * 
 * <p>
 * Essa classe está vazia pois a estrutura "steps" presente no JSON não contém dados, mas sua existência
 * é necessária para manter a consistência com o formato da resposta.
 * </p>
 */
class Step { }
