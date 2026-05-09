import java.util.Scanner;

class Program {
    Scanner in = new Scanner(System.in);
    Scanner on = new Scanner(System.in);
    void main() {
        Student[] arr = new Student[3];
        for (int i = 0; i < 3; i++) {
            System.out.println("Введите ФИО:");
            String fio = in.nextLine();
            System.out.println("Введите год рождения:");
            int age = on.nextInt();
            System.out.println("Введите телефон:");
            String number = in.nextLine();
            System.out.println("Введите курс:");
            int course = on.nextInt();
            System.out.println("Введите факультет:");
            String fac = in.nextLine();
            System.out.println("Введите год поступления:");
            int date = on.nextInt();

            arr[i] = new Student(fio, number, age, date, fac, course);
        }
        System.out.println();
        System.out.println("Список студентов:");
        for (Student s : arr) {
            System.out.println(s.fio + ", " + s.getAge());
        }

        System.out.println();
        System.out.println("Введите заданный факультет:");
        String f = in.nextLine();
        System.out.println("Подходящие студенты:");
        for (Student s : arr) {
            if (f.equals(s.fac)) {
                System.out.print(s.fio);
            }
        }
        System.out.println();

        System.out.println("Введите заданную дату поступления:");
        int d = on.nextInt();
        System.out.println("Подходящие студенты:");
        for (Student s : arr) {
            if (d == s.getDate()) {
                System.out.println(s.fio);
            }
        }
    }
}
class Person {
    private int age;
    public String fio;
    public String number;
    Person(String fio, String number, int age) {
        this.age = age;
        this.fio = fio;
        this.number = number;
    }
    public void setAge(int age) { this.age = age; }
    public int getAge() { return this.age; }
}
class Student extends Person{
    public int course;
    public String fac;
    private int date;
    Student(String fio, String number, int age, int course, String fac, int date) {
        super(fio, number, age);
        this.course = course;
        this.fac = fac;
        this.date = date;
    }
    public void setDate (int date) { this.date = date; }
    public int getDate() { return this.date; }
}