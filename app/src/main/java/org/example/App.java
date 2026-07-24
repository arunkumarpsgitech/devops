package org.example;

import java.io.IOException;
import java.io.OutputStream;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;

public class App {

    public static void main(String[] args) throws IOException {

        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/", new WeatherHandler());

        server.setExecutor(null);
        server.start();

        System.out.println("Weather Dashboard Running...");
        System.out.println("Open http://localhost:8080");
    }

    static class WeatherHandler implements HttpHandler {

        @Override
        public void handle(HttpExchange exchange) throws IOException {

            String html =
                    "<!DOCTYPE html>" +
                    "<html>" +
                    "<head>" +
                    "<title>Weather Dashboard</title>" +
                    "<style>" +
                    "body{font-family:Arial;background:#87CEEB;text-align:center;margin-top:40px;}" +
                    ".card{background:white;width:400px;margin:auto;padding:20px;border-radius:15px;box-shadow:0 0 10px gray;}" +
                    "h1{color:#1565C0;}" +
                    "input{padding:10px;width:200px;font-size:16px;}" +
                    "button{padding:10px 20px;background:#1565C0;color:white;border:none;border-radius:5px;cursor:pointer;}" +
                    "button:hover{background:#0D47A1;}" +
                    "</style>" +
                    "</head>" +

                    "<body>" +

                    "<div class='card'>" +

                    "<h1>Weather Dashboard</h1>" +

                    "<input id='city' placeholder='Enter City'><br><br>" +

                    "<button onclick='showWeather()'>Check Weather</button>" +

                    "<h2 id='result'></h2>" +

                    "</div>" +

                    "<script>" +

                    "function showWeather(){" +
                    "var city=document.getElementById('city').value;" +
                    "if(city==''){" +
                    "document.getElementById('result').innerHTML='Please enter a city';" +
                    "}else{" +
                    "document.getElementById('result').innerHTML=" +
                    "'City: '+city+'<br><br>Temperature: 30°C<br>Humidity: 70%<br>Condition: Sunny';" +
                    "}" +
                    "}" +

                    "</script>" +

                    "</body>" +
                    "</html>";

            exchange.getResponseHeaders().set("Content-Type", "text/html");
            exchange.sendResponseHeaders(200, html.getBytes().length);

            OutputStream os = exchange.getResponseBody();
            os.write(html.getBytes());
            os.close();
        }
    }
}
