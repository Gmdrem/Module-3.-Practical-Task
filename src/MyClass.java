public class MyClass {
    public String name; //Определяем публичную переменную
    public int age; //Определяем публичную переменную
    public static String workName = "BFT"; //Определяем статичную переменную
    public void printInfo() {
        System.out.println("Name: " + name + ", Age: " + age + ", Work: " + workName);
    } //Метод где используется статичная переменная workName
} //Класс с тремя переменными
