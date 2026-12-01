package JavaTestOOP;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<Integer> ocenes1 = new ArrayList<>();

        ocenes1.add(2);
        ocenes1.add(4);
        ocenes1.add(3);
        ocenes1.add(5);
        ocenes1.add(5);
        ocenes1.add(1);

        ArrayList<Integer> ocenes2 = new ArrayList<>();

        ocenes2.add(5);
        ocenes2.add(5);
        ocenes2.add(5);
        ocenes2.add(5);
        ocenes2.add(5);
        ocenes2.add(5);

        ArrayList<Integer> ocenes3 = new ArrayList<>();

        ocenes3.add(2);
        ocenes3.add(2);
        ocenes3.add(2);
        ocenes3.add(1);
        ocenes3.add(1);
        ocenes3.add(1);


        Student s1 = new Student("Vlada", 4, ocenes1);
        Student s2 = new Student("Milos", 3, ocenes2);
        Student s3 = new Student("Jovan", 2, ocenes3);

        ArrayList<Student> students = new ArrayList<>();

        students.add(s1);
        students.add(s2);
        students.add(s3);

        //System.out.println(s1);
        //System.out.println(s3.prosek());

        Skola skola = new Skola("Sveti Sava", students);

        System.out.println(skola);
        skola.najbolji();
        System.out.println(skola.pronadji(s1));
        skola.izbaci();
        System.out.println(skola);

        SrednjaSkola gimnazija = new SrednjaSkola("Bora", students);

        //System.out.println(gimnazija);
        //gimnazija.izbaci();
        //System.out.println(gimnazija);





    }
}
