import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Task 1: Read number of lockers and their sizes from console
        LockerRoom room = null;
        while (room == null) {
            if (!scanner.hasNextLine()) {
                return;
            }
            String countLine = scanner.nextLine();
            if (!isNumber(countLine)) {
                System.out.println("Error: number of lockers must be a positive integer");
                continue;
            }
            int n = Integer.parseInt(countLine);
            if (n < 1) {
                System.out.println("Error: number of lockers must be positive");
                continue;
            }

            String sizesLine = scanner.nextLine();
            String[] sizeWords = sizesLine.split(" ");
            if (sizeWords.length != n) {
                System.out.println("Error: expected " + n + " locker sizes");
                continue;
            }

            // Check that all locker sizes are valid before creating the LockerRoom
            boolean allValid = true;
            int[] sizes = new int[n];
            for (int i = 0; i < n; i++) {
                if (!isNumber(sizeWords[i])) {
                    System.out.println("Error: locker size must be a number");
                    allValid = false;
                    break;
                }
                int s = Integer.parseInt(sizeWords[i]);
                if (s < 1 || s > 100) {
                    System.out.println("Error: a locker size must be 1-100");
                    allValid = false;
                    break;
                }
                sizes[i] = s;
            }

            if (allValid) {
                room = new LockerRoom(n);
                for (int i = 0; i < n; i++) {
                    room.addLocker(sizes[i]);
                }
                room.printStatus();
            }
        }

        // Tasks 2 & 3: Read commands from console
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            if (line.equals("")) {
                continue;
            }

            String[] words = line.split(" ");
            String command = words[0];

            if (command.equals("exit")) {
                break;
            } else if (command.equals("put")) {
                if (words.length < 3) {
                    System.out.println("Error: usage: put <name> <size>");
                } else if (!isNumber(words[2])) {
                    System.out.println("Error: bag size must be a number");
                } else {
                    String name = words[1];
                    int size = Integer.parseInt(words[2]);
                    Student student = new Student(name, size);
                    room.put(student);
                }
            } else if (command.equals("take")) {
                if (words.length < 2) {
                    System.out.println("Error: usage: take <name>");
                } else {
                    room.take(words[1]);
                }
            } else if (command.equals("where")) {
                if (words.length < 2) {
                    System.out.println("Error: usage: where <name>");
                } else {
                    room.where(words[1]);
                }
            } else if (command.equals("status")) {
                room.printStatus();
            } else if (command.equals("report")) {
                room.printReport();
            } else {
                System.out.println("Error: unknown command");
            }
        }
    }

    public static boolean isNumber(String s) {
        if (s == null || s.equals("")) {
            return false;
        }
        int start = 0;
        if (s.charAt(0) == '-') {
            if (s.length() == 1) {
                return false;
            }
            start = 1;
        }
        for (int i = start; i < s.length(); i++) {
            if (!Character.isDigit(s.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}