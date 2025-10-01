import java.util.*;

class EmptyListException extends Exception {
    public EmptyListException(String message) {
        super(message);
    }
}

class StudentList {
    private ArrayList<String> students;

    public StudentList() {
        students = new ArrayList<>();
    }

    public void addName(String name) {
        students.add(name);
        System.out.println("Adding name: " + name);
    }

    public void removeName(String name) {
        if (students.remove(name)) {
            System.out.println("Removed: " + name);
        } else {
            System.out.println(name + " not found in the list.");
        }
    }

    public void displayNames() throws EmptyListException {
        if (students.isEmpty()) {
            throw new EmptyListException("Student list is empty!");
        }
        ArrayList<String> sortedList = new ArrayList<>(students);
        Collections.sort(sortedList);
        System.out.println("Sorted names: " + String.join(", ", sortedList));
    }
}

class EmptyNumberListException extends Exception {
    public EmptyNumberListException(String message) {
        super(message);
    }
}

class AverageList {
    private ArrayList<Integer> numbers;

    public AverageList() {
        numbers = new ArrayList<>();
    }

    public void addNumber(int num) {
        numbers.add(num);
        System.out.println("Adding number: " + num);
    }

    public void displayAverage() throws EmptyNumberListException {
        if (numbers.isEmpty()) {
            throw new EmptyNumberListException("Number list is empty!");
        }

        double sum = 0;
        for (int num : numbers) sum += num;

        double average = sum / numbers.size();
        System.out.println("Average: " + average);
    }
}

// Main program
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ---------- Student List ----------
        StudentList sl = new StudentList();
        sl.addName("Alice");
        sl.addName("Bob");
        sl.addName("Charlie");

        try {
            sl.displayNames();
        } catch (EmptyListException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sl.removeName("Bob");

        try {
            sl.displayNames();
        } catch (EmptyListException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // ---------- Average List ----------
        AverageList al = new AverageList();
        System.out.println("\nEnter numbers (type 'done' to finish):");

        while (true) {
            String input = sc.nextLine();
            if (input.equalsIgnoreCase("done")) break;

            try {
                int num = Integer.parseInt(input);
                al.addNumber(num);
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid input, please enter a valid integer.");
            }
        }

        try {
            al.displayAverage();
        } catch (EmptyNumberListException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
