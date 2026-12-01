package JavaTestOOP;

import java.util.ArrayList;

public class Skola {

    //ima listu studenta i naziv
    private String naziv;
    private ArrayList<Student> student;


    public Skola(String naziv, ArrayList<Student> student) {
        this.naziv = naziv;
        this.student = student;
    }

    //najbolji() -> vraca Studenta sa najboljim prosekom
    public void najbolji() {

        Student najbolji = student.get(0);

        for(int i = 0; i < student.size(); i++) {
            if(najbolji.prosek() < student.get(i).prosek()) {
                najbolji = student.get(i);
            }
        }

        System.out.println("Najbolji student je: " + najbolji);
    }

    // pronadji(Student s) -> vraca true ako se prosledjeni student nalazi u listi
    public boolean pronadji(Student s) {

        for(Student trenutni: student) {
            if(trenutni.equals(s)) {
                return true;
            }
        }
        return false;
    }

    //izbaci() -> izbacuje Studenta sa najlosijim prosekom
    public void izbaci() {

        Student najlosiji = student.get(0);

        for(int i = student.size() - 1; i >=0; i--) {
            if(najlosiji.prosek() > student.get(i).prosek()) {
                najlosiji = student.get(i);
                student.remove(najlosiji);
            }
        }
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public ArrayList<Student> getStudent() {
        return student;
    }

    public void setStudent(ArrayList<Student> student) {
        this.student = student;
    }

    @Override
    public String toString() {
        return "Skola{" +
                "naziv='" + naziv + '\'' +
                ", student=" + student +
                '}';
    }
}
