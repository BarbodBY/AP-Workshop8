import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

public class NoteStorage {
    private static final String DATA_FILE = "notes.bin";
    private static final String EXPORT_DIR = "export";

    private List<Note> notes;

    public NoteStorage() {
        notes = load();
    }

    @SuppressWarnings("unchecked")
    private List<Note> load() {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            return (List<Note>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("could not read saved notes, starting with an empty notebook.");
            return new ArrayList<>();
        }
    }

    private void save() throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            out.writeObject(notes);
        }
    }

    public List<Note> getNotes() {
        return notes;
    }

    public boolean hasTitle(String title) {
        for (Note note : notes) {
            if (note.getTitle().equalsIgnoreCase(title)) {
                return true;
            }
        }
        return false;
    }

    public void add(Note note) throws DuplicateTitleException, IOException {
        if (hasTitle(note.getTitle())) {
            throw new DuplicateTitleException("a note with this title already exists");
        }
        notes.add(note);
        save();
    }

    public void remove(int index) throws IOException {
        notes.remove(index);
        save();
    }

    public void export(Note note) throws IOException {
        File dir = new File(EXPORT_DIR);
        if (!dir.exists() && !dir.mkdirs()) {
            throw new IOException("could not create export directory");
        }
        String fileName = note.getTitle().replaceAll("[\\\\/:*?\"<>|]", "_") + ".txt";
        try (FileWriter writer = new FileWriter(new File(dir, fileName))) {
            writer.write(note.getContent());
        }
    }
}