import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Notebook {
    private final Scanner scanner = new Scanner(System.in);
    private final NoteStorage storage = new NoteStorage();

    public void run() {
        while (true) {
            printMenu();
            String line = readLine();
            if (line == null) {
                return;
            }
            switch (line.trim()) {
                case "1":
                    addNote();
                    break;
                case "2":
                    removeNote();
                    break;
                case "3":
                    showNote();
                    break;
                case "4":
                    exportNote();
                    break;
                case "5":
                    return;
                default:
                    System.out.println("invalid choice, please enter a number between 1 and 5.");
            }
        }
    }

    private void printMenu() {
        System.out.println("1- Add");
        System.out.println("2- Remove");
        System.out.println("3- Notes");
        System.out.println("4- Export");
        System.out.println("5- Exit");
    }

    private String readLine() {
        if (!scanner.hasNextLine()) {
            return null;
        }
        return scanner.nextLine();
    }

    private void addNote() {
        String title;
        while (true) {
            System.out.println("please choose a title for the note (enter '0' to back to main menu):");
            title = readLine();
            if (title == null) {
                return;
            }
            title = title.trim();
            if (title.equals("0")) {
                return;
            }
            if (title.isEmpty()) {
                System.out.println("title can not be empty.");
            } else if (storage.hasTitle(title)) {
                System.out.println("a note with this title already exists, choose another title.");
            } else {
                break;
            }
        }
        System.out.println("ok. feel free to write!");
        System.out.println("enter '#' to finish!");
        StringBuilder content = new StringBuilder();
        while (true) {
            String line = readLine();
            if (line == null || line.trim().equals("#")) {
                break;
            }
            if (content.length() > 0) {
                content.append("\n");
            }
            content.append(line);
        }
        try {
            storage.add(new Note(title, content.toString(), LocalDate.now()));
            System.out.println("the new note has been added successfully!");
        } catch (DuplicateTitleException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println("could not save the note: " + e.getMessage());
        }
    }

    private void removeNote() {
        int index = chooseNote("choose one of the notes to remove or enter '0' to back to main menu:");
        if (index < 0) {
            return;
        }
        try {
            storage.remove(index);
            System.out.println("the note has been removed successfully!");
        } catch (IOException e) {
            System.out.println("could not remove the note: " + e.getMessage());
        }
    }

    private void showNote() {
        int index = chooseNote("choose a note to show or enter '0' to back to main menu:");
        if (index < 0) {
            return;
        }
        Note note = storage.getNotes().get(index);
        System.out.println("----        " + note.getTitle() + "     ----");
        System.out.println();
        System.out.println(note.getContent());
    }

    private void exportNote() {
        int index = chooseNote("choose a note to export or enter '0' to back to main menu:");
        if (index < 0) {
            return;
        }
        try {
            storage.export(storage.getNotes().get(index));
            System.out.println("the note has been exported successfully!");
            System.out.println("you can find It on \"export\" directory.");
        } catch (IOException e) {
            System.out.println("could not export the note: " + e.getMessage());
        }
    }

    private int chooseNote(String message) {
        List<Note> notes = storage.getNotes();
        if (notes.isEmpty()) {
            System.out.println("there is no note yet.");
            return -1;
        }
        while (true) {
            System.out.println(message);
            for (int i = 0; i < notes.size(); i++) {
                System.out.printf("%d- %-15s %s%n", i + 1, notes.get(i).getTitle(), notes.get(i).getDate());
            }
            String line = readLine();
            if (line == null) {
                return -1;
            }
            try {
                int choice = Integer.parseInt(line.trim());
                if (choice == 0) {
                    return -1;
                }
                if (choice >= 1 && choice <= notes.size()) {
                    return choice - 1;
                }
                System.out.println("there is no note with this number.");
            } catch (NumberFormatException e) {
                System.out.println("please enter a number.");
            }
        }
    }
}