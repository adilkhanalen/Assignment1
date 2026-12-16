public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1) {
            System.out.println("Error: capacity must be positive");
            this.lockers = new Locker[0];
        } else {
            this.lockers = new Locker[capacity];
        }
        this.count = 0;
    }

    public void addLocker(int size) {
        if (count >= lockers.length) {
            System.out.println("Error: locker room is full");
            return;
        }
        Locker newLocker = new Locker(count + 1, size);
        if (newLocker.getSize() != 0) {
            lockers[count] = newLocker;
            count++;
        }
    }

    public void put(Student student){
        if (student == null || student.getName() == null || student.getBagSize() == 0) {
            return;
        }

        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree() && lockers[i].getOwner().getName().equals(student.getName())) {
                System.out.println("Error: " + student.getName() + " already has a locker");
                return;
            }
        }

        int bestIndex = -1;
        for (int i = 0; i < count; i++) {
            if (lockers[i].isFree() && lockers[i].getSize() >= student.getBagSize()) {
                if (bestIndex == -1 || lockers[i].getSize() < lockers[bestIndex].getSize()) {
                    bestIndex = i;
                }
            }
        }

        if (bestIndex == -1) {
            System.out.println("Error: no free locker for " + student.getName());
        } else {
            lockers[bestIndex].put(student);
            System.out.println(student.getName() + " -> locker " + lockers[bestIndex].getNumber() + " (" + lockers[bestIndex].getSize() + " l)");
        }
    }

    public void take(String name) {
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree() && lockers[i].getOwner().getName().equals(name)) {
                int lockerNum = lockers[i].getNumber();
                lockers[i].take();
                System.out.println(name + " took the bag from locker " + lockerNum);
                return;
            }
        }
        System.out.println("Error: " + name + " has no locker");
    }

    public void where(String name) {
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree() && lockers[i].getOwner().getName().equals(name)) {
                System.out.println(name + ": locker " + lockers[i].getNumber());
                return;
            }
        }
        System.out.println("Error: " + name + " has no locker");
    }

    public void printStatus() {
        for (int i = 0; i < count; i++) {
            if (lockers[i].isFree()) {
                System.out.println("Locker " + lockers[i].getNumber() + " (" + lockers[i].getSize() + " l): free");
            } else {
                Student owner = lockers[i].getOwner();
                System.out.println("Locker " + lockers[i].getNumber() + " (" + lockers[i].getSize() + " l): "
                        + owner.getName() + ", bag " + owner.getBagSize() + " l");
            }
        }
    }

    public void printReport() {
        int occupiedCount = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int bagsVolume = 0;
        int emptyInOccupied = 0;

        for (int i = 0; i < count; i++) {
            if (lockers[i].isFree()) {
                System.out.println("Locker " + lockers[i].getNumber() + " (" + lockers[i].getSize() + " l): free");
                freeVolume += lockers[i].getSize();
            } else {
                Student owner = lockers[i].getOwner();
                int emptySpace = lockers[i].getEmptySpace();
                System.out.println("Locker " + lockers[i].getNumber() + " (" + lockers[i].getSize() + " l): "
                        + owner.getName() + ", bag " + owner.getBagSize() + " l, empty " + emptySpace + " l");

                occupiedCount++;
                occupiedVolume += lockers[i].getSize();
                bagsVolume += owner.getBagSize();
                emptyInOccupied += emptySpace;
            }
        }

        System.out.println("Occupied lockers: " + occupiedCount + " of " + count);
        System.out.println("Free volume: " + freeVolume + " l");
        System.out.println("Occupied volume: " + occupiedVolume + " l (bags " + bagsVolume + " l, empty " + emptyInOccupied + " l)");
    }
}
