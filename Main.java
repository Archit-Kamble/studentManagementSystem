import java.util.ArrayList;

class student {
    int id;
    String name;
    int rollNumber;

    public student(int id, String name, int rollNumber) {
        this.id = id;
        this.name = name;
        this.rollNumber = rollNumber;
    }
}

class studentManager {
    ArrayList<student> arr;

    studentManager() {
        arr = new ArrayList<>();
    }

    public void addStudent(int id, String name, int rollNumber) {
        student newStudent = new student(id, name, rollNumber);
        arr.add(newStudent);
        System.out.println("Student added Sucessfully");
    }

    public void deleteStudent(int id) {
        boolean status = false;
        for (int i = 0; i < arr.size(); i++) {
            if (arr.get(i).id == id) {
                arr.remove(arr.get(i));
                status = true;
                break;
            }
        }
        if (status) {
            System.out.println("Student deleted Sucessfully");
        } else {
            System.out.println("Student not found");
        }
    }

    public student searchStudent(String name) {
        boolean status = false;
        student s = null;
        for (int i = 0; i < arr.size(); i++) {
            if (arr.get(i).name == name) {
                status = true;
                s = arr.get(i);
                break;
            }
        }
        if (status) {
            System.out.println("Student found Sucessfully");

        } else {
            System.out.println("Student not found");

        }
        return s;
    }

    public void viewAllStudent() {
        for (int i = 0; i < arr.size(); i++) {
            System.out.print(arr.get(i).id + " ");
            System.out.print(arr.get(i).name + " ");
            System.out.println(arr.get(i).rollNumber);
        }
    }

}

public class Main {
    public static void main(String[] args) {
        studentManager manager = new studentManager();
        manager.addStudent(1, "Archit", 101);
        manager.addStudent(2, "Bob", 102);
        manager.addStudent(3, "Alice", 103);
        manager.viewAllStudent();
        manager.deleteStudent(2);
        manager.viewAllStudent();
    }

}

// learnings -> User StudentManagement instead of studentManagement for classes
// arr.remove(arr.get(i)) -> worng use arr.remove(i);
// dont use == for comparing strings use .equals()
