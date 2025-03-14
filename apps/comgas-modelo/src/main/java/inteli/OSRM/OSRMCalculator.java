package inteli.OSRM;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Locale;

public class OSRMCalculator {

    /**
     * Efetua uma requisição à API do OSRM e retorna a resposta JSON completa.
     *
     * @param longitudeOrigem  Longitude do ponto de origem (em micrograus).
     * @param latitudeOrigem   Latitude do ponto de origem (em micrograus).
     * @param longitudeDestino Longitude do ponto de destino (em micrograus).
     * @param latitudeDestino  Latitude do ponto de destino (em micrograus).
     * @return Uma String contendo o JSON retornado pela API.
     * @throws Exception Em caso de erro na requisição.
     */
    public static String getRouteJSON(long longitudeOrigem, long latitudeOrigem,
                                      long longitudeDestino, long latitudeDestino) throws Exception {
        // Converte micrograus para graus
        double lonOrig = longitudeOrigem / 1e6;
        double latOrig = latitudeOrigem / 1e6;
        double lonDest = longitudeDestino / 1e6;
        double latDest = latitudeDestino / 1e6;

        // Monta a URL para a requisição usando Locale.US para garantir o ponto como separador decimal
        String urlStr = String.format(Locale.US,
            "http://router.project-osrm.org/route/v1/driving/%f,%f;%f,%f?overview=false&steps=false",
            lonOrig, latOrig, lonDest, latDest);

        // Cria o HttpClient
        HttpClient client = HttpClient.newHttpClient();

        // Cria a requisição HTTP do tipo GET
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(urlStr))
            .GET()
            .build();

        // Envia a requisição e obtém a resposta como String
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new Exception("Erro na requisição. Código de resposta: " + response.statusCode());
        }

        return response.body();
    }

    public static void main(String[] args) {
        try {
            long longitudeOrigem = -73891890;
            long latitudeOrigem = 40665510;
            long longitudeDestino = -73933783;
            long latitudeDestino = 40659569; 

            String jsonResponse = getRouteJSON(longitudeOrigem, latitudeOrigem, longitudeDestino, latitudeDestino);
            System.out.println("JSON retornado: " + jsonResponse);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}