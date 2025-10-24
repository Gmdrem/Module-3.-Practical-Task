public class Main {
    public static void main(String[] args) {
        MyClass person = new MyClass(); //Задаем объект класса
        person.name = "Максим"; //Задаем значение переменной
        person.age = 27; //Задаем значение переменной

        MyClass.workName = "БФТ"; // Переопределим статическую переменную

        person.printInfo();//Вызов метода
    } //Метод
} //Экземпляр класса с переопределенными переменными