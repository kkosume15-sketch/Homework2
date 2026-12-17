public class Main {
    public static void main(String[] args) {

        var dog = 8.0;
        var cat = 3.6;
        var paper = 763789;

        // Первая задача
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);

        // Вторая задача
        dog += 4;
        cat += 4;
        paper += 4;

        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);

        // Задача 3
        dog -= 3.5;
        cat -= 1.6;
        paper -= 7639;

        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);

        // Задача 4
        var friend = 19;

        System.out.println(friend);

        friend += 2;
        System.out.println(friend);

        friend /= 7;
        System.out.println(friend);

        // Задача 5

        var frog = 3.5;

        System.out.println(frog);

        frog *= 10;
        System.out.println(frog);

        frog /= 3.5;
        System.out.println(frog);

        frog += 4;
        System.out.println(frog);

        // Задача 6

        var boxer1 = 78.2;
        var boxer2 = 82.7;

        var sum = boxer1 + boxer2;
        System.out.println(sum);

        var difference = boxer2 - boxer1;
        System.out.println(difference);

         // Задача 7

        var remainder = boxer2 % boxer1;

        System.out.println(remainder);

        // Задача 8

        // Задача 8

        var hours = 640;
        var hoursPerEmployee = 8;

        var employees = hours / hoursPerEmployee;

        System.out.println("Всего работников в компании — " + employees + " человек");

        var moreEmployees = employees + 94;

        var totalHours = moreEmployees * hoursPerEmployee;

        System.out.println("Если в компании работает " + moreEmployees +
                " человек, то всего " + totalHours +
                " часов работы может быть поделено между сотрудниками");
    }
}