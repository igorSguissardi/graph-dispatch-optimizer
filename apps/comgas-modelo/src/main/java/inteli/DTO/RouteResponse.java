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
     * e Define o código da resposta.
     */
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    /**
     * Retorna a lista de rotas.
     *
     * Define a lista de rotas.
     */
    public List<Route> getRoutes() { return routes; }
    public void setRoutes(List<Route> routes) { this.routes = routes; }

    /**
     * Retorna a lista de waypoints.
     *
     * Define a lista de waypoints
     */
    public List<Waypoint> getWaypoints() { return waypoints; }
    public void setWaypoints(List<Waypoint> waypoints) { this.waypoints = waypoints; }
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

    public List<Leg> getLegs() { return legs; }
    public void setLegs(List<Leg> legs) { this.legs = legs; }

    public String getWeight_name() { return weight_name; }
    public void setWeight_name(String weight_name) { this.weight_name = weight_name; }

    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }

    public double getDuration() { return duration; }
    public void setDuration(double duration) { this.duration = duration; }

    public double getDistance() { return distance; }
    public void setDistance(double distance) { this.distance = distance; }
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

    public List<Step> getSteps() { return steps; }
    public void setSteps(List<Step> steps) { this.steps = steps; }

    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }

    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }

    public double getDuration() { return duration; }
    public void setDuration(double duration) { this.duration = duration; }

    public double getDistance() { return distance; }
    public void setDistance(double distance) { this.distance = distance; }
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

    public String getHint() { return hint; }
    public void setHint(String hint) { this.hint = hint; }

    public double getDistance() { return distance; }
    public void setDistance(double distance) { this.distance = distance; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Double> getLocation() { return location; }
    public void setLocation(List<Double> location) { this.location = location; }
}

// Classe vazia porque "steps" está vazio no JSON, mas precisa existir
class Step { }
