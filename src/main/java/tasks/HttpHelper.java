package tasks;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public final class HttpHelper {
    private HttpHelper() {}

    private static final HttpClient CLIENT = HttpClient.newHttpClient();
    private static final ObjectMapper MAPPER = new ObjectMapper();

    public static String jwt = "";
    private static final String BASE = "http://localhost:3000";

    private static HttpRequest create(String url, String method, Object body){
        var builder = HttpRequest.newBuilder()
                .uri(URI.create(BASE+url))
                .header("Authorization", "Bearer " + jwt)
                .header("Content-Type", "application/json")
                .header("Accept", "application/json");
        try{
            switch (method) {
                case "POST" ->   builder.POST(HttpRequest.BodyPublishers.ofString(MAPPER.writeValueAsString(body)));
                case "GET" ->    builder.GET();
                case "DELETE" -> builder.DELETE();
                case "UPDATE" -> builder.PUT(HttpRequest.BodyPublishers.ofString(MAPPER.writeValueAsString(body)));
            }
        }catch (Exception e){
            System.out.println("Errore nella composizione della richiesta " + e.getMessage());
        }
        return builder.build();
    }

    public static <T> T get(String url, Class<T> toMap) throws Exception{
        HttpResponse<String> resp = CLIENT.send(create(url, "GET", null), HttpResponse.BodyHandlers.ofString());
        validateRes(resp);
        return MAPPER.readValue(resp.body(), toMap);
    }
    public static <T> T post(String url, Object body, Class<T> toMap) throws Exception{
        HttpResponse<String> resp = CLIENT.send(create(url, "POST", body), HttpResponse.BodyHandlers.ofString());
        validateRes(resp);
        return MAPPER.readValue(resp.body(), toMap);
    }
    public static <T> T put(String url, Object body, Class<T> toMap) throws Exception{
        HttpResponse<String> resp = CLIENT.send(create(url, "UPDATE", body), HttpResponse.BodyHandlers.ofString());
        validateRes(resp);
        return MAPPER.readValue(resp.body(), toMap);
    }
    public static <T> T delete(String url, Class<T> toMap) throws Exception{
        HttpResponse<String> resp = CLIENT.send(create(url, "DELETE", null), HttpResponse.BodyHandlers.ofString());
        validateRes(resp);
        return MAPPER.readValue(resp.body(), toMap);
    }

    private static void validateRes(HttpResponse<String> resp){
        if(resp.statusCode() == 401) throw new BadResponse("Fai il login prima di eseguire questa operazione");
        if(resp.statusCode() != 200 && resp.statusCode() != 201) throw new BadResponse("url: " + resp.uri() + " status: " + resp.statusCode());
    }
}
