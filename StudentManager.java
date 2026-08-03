package Assignment_DatabaseStructute;

import java.util.ArrayList;
import java.util.HashMap;

public class StudentManager {

    private ArrayList<Student> list;
    private HashMap<String, Student> map;

    public StudentManager() {
        list = new ArrayList<>();
        map = new HashMap<>();
    }

    //================ ADD ==================
    public boolean addStudent(Student s) {

        if (map.containsKey(s.getId())) {
            return false;
        }

        list.add(s);
        map.put(s.getId(), s);

        return true;
    }

    //================ EDIT ==================
    public boolean editStudent(String id, String newName, int newAge, float newMark) {

        Student s = map.get(id);

        if (s == null) {
            return false;
        }

        s.setName(newName);
        s.setAge(newAge);
        s.setMark(newMark);

        return true;
    }

    //================ DELETE ==================
    public boolean deleteStudent(String id) {

        Student s = map.get(id);

        if (s == null) {
            return false;
        }

        list.remove(s);
        map.remove(id);

        return true;
    }

    //================ SEARCH ==================
    public Student searchStudent(String id) {

        return map.get(id);

    }

    //================ SORT ==================
    public void sortStudent() {

        // Bubble Sort theo tên
        for (int i = 0; i < list.size() - 1; i++) {

            for (int j = 0; j < list.size() - i - 1; j++) {

                if (list.get(j).getName()
                        .compareToIgnoreCase(list.get(j + 1).getName()) > 0) {

                    Student temp = list.get(j);

                    list.set(j, list.get(j + 1));

                    list.set(j + 1, temp);

                }

            }

        }

    }

    //================ DISPLAY ==================
    public ArrayList<Student> getAllStudents() {

        return list;

    }
}
