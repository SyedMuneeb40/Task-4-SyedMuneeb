package com;

import com.google.gson.Gson;

import java.math.BigDecimal;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ApiController implements ApiMethods {

    private final String apiKey = "Enter Here Your Key";
    @Override
    public  ApiResponse fetchApi(String base , String targeted) {
        try {

            long startTime = System.currentTimeMillis();
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://v6.exchangerate-api.com/v6/"+apiKey+"/pair/"+base+"/"+targeted))
                    .GET()
                    .build();


            HttpResponse<String> response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );

            long endTime = System.currentTimeMillis();

            long responseTime = endTime - startTime;

            System.out.println(
                    "API Response Time: "
                            + responseTime
                            + " ms"
            );

            String json = response.body();

            Gson gson = new Gson();
            //Deserialize = json to object
            return gson.fromJson(json,ApiResponse.class);

        }catch(Exception e){
            System.out.println(e.getMessage());

            return null;
        }
    }

    @Override
    public BigDecimal convert_amount(BigDecimal given_amount , BigDecimal conversion_amount) {
        return given_amount.multiply(conversion_amount);
    }
}
