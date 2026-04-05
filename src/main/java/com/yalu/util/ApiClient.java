package com.yalu.util;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;

public class ApiClient {

    public static final String BASE_URL = "http://localhost:8000/api";

    public static String get(String endpoint) throws IOException {
        URL url = new URL(BASE_URL + endpoint);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        con.setRequestProperty("Accept", "application/json");
        con.setConnectTimeout(8000);
        con.setReadTimeout(8000);

        InputStream is = con.getResponseCode() < 400
                ? con.getInputStream()
                : con.getErrorStream();

        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(is, "UTF-8"))) {
            String line;
            while ((line = br.readLine()) != null) sb.append(line);
        }
        return sb.toString();
    }

    public static String post(String endpoint, String bodyJson) throws IOException {
        URL url = new URL(BASE_URL + endpoint);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("POST");
        con.setRequestProperty("Content-Type", "application/json");
        con.setRequestProperty("Accept", "application/json");
        con.setDoOutput(true);
        con.setConnectTimeout(8000);
        con.setReadTimeout(8000);

        try (OutputStream os = con.getOutputStream()) {
            os.write(bodyJson.getBytes("UTF-8"));
        }

        InputStream is = con.getResponseCode() < 400
                ? con.getInputStream()
                : con.getErrorStream();

        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(is, "UTF-8"))) {
            String line;
            while ((line = br.readLine()) != null) sb.append(line);
        }
        return sb.toString();
    }
}