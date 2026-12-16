public class Locker {
    private int number;
    private int size;
    private Student owner;

    public Locker(int number, int size) {
        if (number < 1) {
            System.out.println("Error: locker number must be positive");
        } else {
            this.number = number;
        }

        if (size < 1 || size > 100) {
            System.out.println("Error: a locker size must be 1 - 100 l");
        } else {
            this.size = size;
        }
        this.owner = null;
    }

    public int getNumber() {
        return number;
    }

    public int getSize() {
        return size;
    }

    public Student getOwner() {
        return owner;
    }

    public boolean isFree() {
        return owner == null;
    }

    public boolean put(Student student) {
        if (student == null || student.getBagSize() == 0 || !isFree() || student.getBagSize() > size) {
            return false;
        }
        this.owner = student;
        return true;
    }

    public void take() {
        this.owner = null;
    }

    public int getEmptySpace() {
        if (isFree()) {
            return size;
        }
        return size - owner.getBagSize();
    }
}