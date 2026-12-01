package JavaTestOOP;

import java.util.ArrayList;

public class Student {

    //listu ocena, ime i odeljenje koje pohadja.
    public String ime;
    public int odeljenje;
    public ArrayList<Integer> ocene;


    public Student(String ime, int odeljenje, ArrayList<Integer> ocene) {
        this.ime = ime;
        this.odeljenje = odeljenje;
        this.ocene = ocene;
    }

    //prosek() -> racuna prosek tog studenta
    public double prosek() {

        double sumaOcena = 0;

        for(int i = 0; i < ocene.size(); i++) {
            sumaOcena += ocene.get(i);
        }

        return sumaOcena / ocene.size();
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public int getOdeljenje() {
        return odeljenje;
    }

    public void setOdeljenje(int odeljenje) {
        this.odeljenje = odeljenje;
    }

    public ArrayList<Integer> getOcene() {
        return ocene;
    }

    public void setOcene(ArrayList<Integer> ocene) {
        this.ocene = ocene;
    }

    @Override
    public String toString() {
        return "Student{" +
                "ime='" + ime + '\'' +
                ", odeljenje=" + odeljenje +
                ", ocene=" + ocene +
                '}';
    }
}
