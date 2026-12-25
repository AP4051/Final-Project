package com.example.model;

import com.google.gson.Gson;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class SaveManager {
    private static final String FILE_PATH = "game_save.json";
    private static final Gson gson = new Gson();

    public static void saveGame(GameState state) {
        try (FileWriter writer = new FileWriter(FILE_PATH)) {
            gson.toJson(state, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static GameState loadGame() {
        try (FileReader reader = new FileReader(FILE_PATH)) {
            return gson.fromJson(reader, GameState.class);
        } catch (IOException e) {
            return null; // اگر فایل نبود یا خطا داد
        }
    }
}
