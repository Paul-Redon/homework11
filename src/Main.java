//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        var dog = 8.0;
        System.out.println(dog);
        var cat = 3.6;
        System.out.println(cat);
        var paper = 763789;
        System.out.println(paper);
        dog = dog + 4;
        System.out.println(dog);
        cat = cat + 4;
        System.out.println(cat);
        paper = paper + 4;
        System.out.println(paper);
        dog = dog - 3.5;
        System.out.println(dog);
        cat = cat - 1.6;
        System.out.println(cat);
        paper = paper - 7639;
        System.out.println(paper);
        var friend = 19;
        System.out.println(friend);
        friend = friend + 2;
        System.out.println(friend);
        friend = friend / 7;
        System.out.println(friend);
        var frog = 3.5;
        System.out.println(frog);
        frog = frog * 10;
        System.out.println(frog);
        frog = frog / 3.5;
        System.out.println(frog);
        frog = frog + 4;
        System.out.println(frog);
        var boxer1 = 78.2;
        var boxer2 = 82.7;
        var result = boxer1 + boxer2;
        System.out.println(result);
        var result2 = boxer2 - boxer1;
        System.out.println(result2);
        var result3 = boxer2 % boxer1;
        System.out.println(result3);
        var hours = 640;
        var hoursPerPerson = 8;
        var employees = hours / hoursPerPerson;
        System.out.println("Всего работников в компании " + employees + " человек");
        var employees2 = employees + 94;
        var hours2 = employees2 * 8;
        System.out.println("Если в компании работает " + employees2 + " человек,то всего " + hours2 + " часов работы может быть поделено между сотрудниками");
    }
}