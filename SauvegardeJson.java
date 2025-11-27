package service;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import modele.Compte;

import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;

public class SauvegardeJson {

    private static final String FICHIER = "comptes.json";
    private static Gson gson = new Gson();

    public static void sauver(ArrayList<Compte> comptes) {
        try(FileWriter writer = new FileWriter(FICHIER)) {
            gson.toJson(comptes, writer);
        } catch (Exception e) {
            System.out.println("Erreur de sauvegarde : " + e.getMessage());
        }
    }

    public static ArrayList<Compte> charger() {
        try(FileReader reader = new FileReader(FICHIER)) {
            return gson.fromJson(reader, new TypeToken<ArrayList<Compte>>(){}.getType());
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}
