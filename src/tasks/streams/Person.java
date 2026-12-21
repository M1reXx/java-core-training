package tasks.streams;

public class Person {
    String name;
    int age;
    String city;

    Person(String name, int age, String city) {
        this.name = name;
        this.age = age;
        this.city = city;
    }

    String getName() { return name; }
    int getAge() { return age; }
    String getCity() { return city; }
}
