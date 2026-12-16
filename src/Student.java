public class Student {
    private String name;
    private int bagSize;

    public Student(String name, int bagSize) {
        if (name == null || name.equals("")) {
            System.out.println("Error: student name cannot be empty");
        }
        else {
            this.name = name;
        }
        setBagSize(bagSize);
    }

    public String getName() {
        return name;
    }

    public int getBagSize() {
        return bagSize;
    }

    public void setBagSize(int size) {
        if (size < 1 || size > 100) {
            System.out.println("Error: a bag must have 1 - 100 l");
        }
        else {
            this.bagSize = size;
        }
    }
}