package intranet.storage;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;

public class DataStorage implements Serializable {
    private static final long serialVersionUID = 1L;

    private static final DataStorage INSTANCE = new DataStorage();

    private UniversityData data = new UniversityData();

    private DataStorage() {
    }

    public static DataStorage getInstance() {
        return INSTANCE;
    }

    public UniversityData getData() {
        return data;
    }

    public void setData(UniversityData data) {
        this.data = data;
    }

    public void save(Path filePath) throws IOException {
        Files.createDirectories(filePath.getParent());
        try (ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream(filePath.toFile()))) {
            outputStream.writeObject(data);
        }
    }

    public void load(Path filePath) throws IOException, ClassNotFoundException {
        if (!Files.exists(filePath)) {
            return;
        }
        try (ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream(filePath.toFile()))) {
            this.data = (UniversityData) inputStream.readObject();
        }
    }
}
