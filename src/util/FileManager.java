package util;

import model.FootballLeague;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class FileManager {

    private static final String DATA_DIR = "data";
    private static final String FILE_PATH = DATA_DIR + "/league.dat";

    public static void save(FootballLeague league) throws IOException {
        new File(DATA_DIR).mkdirs();
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_PATH));
        oos.writeObject(league);
        oos.close();
    }

    public static FootballLeague load() throws IOException, ClassNotFoundException {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_PATH));
        FootballLeague league = (FootballLeague) ois.readObject();
        ois.close();
        return league;
    }

    public static boolean saveFileExists() {
        return new File(FILE_PATH).exists();
    }
}
