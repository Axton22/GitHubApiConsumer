/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.una.githubclient.Service;

import com.una.githubclient.Domain.LenguageModel;
import com.una.githubclient.Domain.RepositoryModel;
import com.una.githubclient.Domain.UserModel;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import org.json.JSONArray;
import org.json.JSONObject;
/**
 *
 * @author Axton Urbina
 */


public class ApiManage {
    
    public void showGitHubDataUser(TextField buscarTxt, TextField nombreUsuario, TextField bio, TextField seguidores, 
            TextField seguidos, TextField ubicacion, TextField blog, TextField fechaCreacion, ImageView avatarImg) {
        
        UserModel userModel= new UserModel();
        
        try {
            URL url = new URL("https://api.github.com/users/" + buscarTxt.getText()); 
            
            HttpURLConnection conn = (HttpURLConnection)url.openConnection();
            
            conn.setRequestMethod("GET");
            
            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            
            while((line = reader.readLine()) != null) {
                //Obtenemos todos los datos desordenados
                response.append(line);
            }
            reader.close();
            
            //Movemos todos los datos a un JSON para convertirlo a string
            JSONObject  jsonObject = new JSONObject(response.toString());
            
            //Obtenemos un dato específico por su cabecera
            userModel.setName(jsonObject.getString("name"));
            userModel.setBio(jsonObject.getString("bio"));
            userModel.setFollowers(jsonObject.getInt("followers"));
            userModel.setFollowing(jsonObject.getInt("following"));
            userModel.setLocation(jsonObject.getString("location"));
            userModel.setBlog(jsonObject.getString("blog"));
            userModel.setCreatedAt(jsonObject.getString("created_at"));
            
            nombreUsuario.setText(userModel.getName());
            bio.setText(userModel.getBio());
            seguidores.setText(String.valueOf(userModel.getFollowers()));
            seguidos.setText(String.valueOf(userModel.getFollowing()));
            ubicacion.setText(userModel.getLocation());
            blog.setText(userModel.getBlog());
            fechaCreacion.setText(userModel.getCreatedAt());
            
            //Avatar
            userModel.setImg(jsonObject.getString("avatar_url"));
            Image image = new Image(userModel.getImg());
            avatarImg.setImage(image);

        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText("Error al cargar la información");
            alert.setContentText("Digite el nombre del usuario correctamente");
            alert.show();
        }
    }
    
    public ArrayList<String> showRepositoriesData(TextField buscarTxt, TableView repoTv, TableView lenguageTv) {
         
    repoTv.getItems().clear();
    lenguageTv.getItems().clear();
    
    ArrayList<String> repoNames = new ArrayList<>();
    
    try {
        URL url = new URL("https://api.github.com/users/" + buscarTxt.getText() + "/repos"); 
        
        HttpURLConnection conn = (HttpURLConnection)url.openConnection();
        conn.setRequestMethod("GET");
        
        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder response = new StringBuilder();
        String line;
        
        while((line = reader.readLine()) != null) {
            response.append(line);
        }
        reader.close();
        
        JSONArray  jsonArray = new JSONArray(response.toString());
        
        for (int i = 0; i < jsonArray.length(); i++) {
            JSONObject repoJson = jsonArray.getJSONObject(i);

            RepositoryModel repoModel= new RepositoryModel();
            
            repoModel.setName(repoJson.getString("name"));
            repoModel.setDescription(repoJson.optString("description", "Sin descripción"));
            repoModel.setStarCount(repoJson.getInt("stargazers_count"));
            repoModel.setForkCount(repoJson.getInt("forks_count"));
            repoModel.setUpdatedAt(repoJson.getString("updated_at"));
            
            repoTv.getItems().add(repoModel);

            LenguageModel lenguageModel = new LenguageModel();
            lenguageModel.setLenguage(repoJson.optString("language", "No especificado"));
            lenguageTv.getItems().add(lenguageModel);
            
            repoNames.add(repoJson.getString("name"));
        }

        showReposLenguagePercent(lenguageTv, buscarTxt, repoNames);

    } catch (Exception e) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText("Error al cargar la información");
        alert.setContentText("Digite el nombre del usuario correctamente");
        alert.show();
    }
    
    return repoNames;
    }
    
    public void showReposLenguagePercent(TableView lenguajesTv, TextField buscarTxt, ArrayList<String> repoNames) {

    lenguajesTv.getItems().clear();

    try {
        String user = buscarTxt.getText();

        // Mapa para acumular bytes de todos los lenguajes de TODOS los repos
        Map<String, Double> languageBytes = new HashMap<>();

        // Recorrer repos
        for (String repo : repoNames) {

            URL url = new URL("https://api.github.com/repos/" + user + "/" + repo + "/languages");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            JSONObject json = new JSONObject(response.toString());

            Iterator<String> keys = json.keys();
            while (keys.hasNext()) {
                String lang = keys.next();
                double bytes = json.getDouble(lang);

                languageBytes.put(lang, languageBytes.getOrDefault(lang, 0.0) + bytes);
            }
        }

        // Sumar todos los bytes de todos los lenguajes
        double totalBytes = 0;
        for (double b : languageBytes.values()) {
            totalBytes += b;
        }

        // Calcular porcentajes y llenar la tabla
        for (String lang : languageBytes.keySet()) {
            double bytes = languageBytes.get(lang);
            double percent = (bytes / totalBytes) * 100;

            LenguageModel model = new LenguageModel();
            model.setLenguage(lang);
            model.setPercent(String.format("%.2f%%", percent));

            lenguajesTv.getItems().add(model);
        }

    } catch (Exception e) {
        e.printStackTrace();
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText("Error");
        alert.setContentText("No se pudieron obtener los lenguajes.");
        alert.show();
    }
    }

}
