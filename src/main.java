public class main {
    public static void main(String[] args) {
        System.out.println("Задача 1");
        String firstName = "Ivan";
        String middleName = "Ivanovich";
        String lastName = "Ivanov";
        String fullName = lastName + " " + firstName + " " + middleName;
        System.out.println("Ф. И. О. сотрудника — " + fullName);

        System.out.println("Задача 2");
        String fullName1 = "Ivanov Ivan Ivanovich";
        String fullNameUpperCase = fullName1.toUpperCase();
        System.out.println("Данные Ф. И. О. сотрудника для заполнения отчета — " + fullNameUpperCase);

        System.out.println("Задача 3");
        String fullName2 = "Иванов Семён Семёнович";
        String correctedName = fullName2.replace('ё', 'е');
        System.out.println("Данные Ф. И. О. сотрудника — " + correctedName);
    }
}
