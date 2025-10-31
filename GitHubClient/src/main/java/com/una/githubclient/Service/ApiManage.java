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
            userModel.setName(jsonObject.optString("name", "Sin nombre"));
            userModel.setBio(jsonObject.optString("bio", "Sin bio"));
            userModel.setFollowers(jsonObject.getInt("followers"));
            userModel.setFollowing(jsonObject.getInt("following"));
            userModel.setLocation(jsonObject.optString("location", "Sin ubicación"));
            userModel.setBlog(jsonObject.optString("blog", "Sin blog"));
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
    
    public void showRepositoriesData(TextField buscarTxt, TableView repoTv) {
         
    repoTv.getItems().clear();
    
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
            repoModel.setLenguage(repoJson.optString("language", "No especificado"));
            
            repoTv.getItems().add(repoModel);
        }

    } catch (Exception e) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText("Error al cargar la información");
        alert.setContentText("Digite el nombre del usuario correctamente");
        alert.show();
    }
    }
}
