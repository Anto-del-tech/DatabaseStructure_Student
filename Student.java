
package Assignment_DatabaseStructute;

public class Student {

    public float getMark() {
        return mark;
    }

    public void setMark(float mark) {
        this.mark = mark;
        updateRank();
    }

    public String getRank() {
        return rank;
    }

    public void setRank(String rank) {
        this.rank = rank;

    }
    private String id;
    private String name;
    private int age;
    private float mark;
    private String rank;

    public Student() {
    }

    public Student(String id, String name, int age, float mark) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.mark = mark;
        updateRank();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
    
    public void updateRank() {

    if (mark < 5.0f) {
        rank = "Fail";
    } else if (mark < 6.5f) {
        rank = "Medium";
    } else if (mark < 7.5f) {
        rank = "Good";
    } else if (mark < 9.0f) {
        rank = "Very Good";
    } else {
        rank = "Excellent";
    }

}

    @Override
    public String toString() {
        return id + " - " + name + " - " + age + " - " + mark;
    }

}
