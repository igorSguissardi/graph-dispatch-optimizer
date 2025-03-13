package inteli.DTO;
import java.util.List;

// Classe principal que representa o JSON inteiro
public class RouteResponse {
    private String code;
    private List<Route> routes;
    private List<Waypoint> waypoints;

    public double getDistance() {
        return routes.get(0).getDistance();
    }

    // Getters e Setters
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public List<Route> getRoutes() { return routes; }
    public void setRoutes(List<Route> routes) { this.routes = routes; }

    public List<Waypoint> getWaypoints() { return waypoints; }
    public void setWaypoints(List<Waypoint> waypoints) { this.waypoints = waypoints; }
}

// Representa a rota principal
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

// Representa um trecho da rota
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

// Representa um ponto da rota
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
