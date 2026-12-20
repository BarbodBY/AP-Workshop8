import java.io.IOException;
import java.time.LocalDate;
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
}