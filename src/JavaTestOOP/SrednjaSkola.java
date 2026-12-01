package JavaTestOOP;

import java.util.ArrayList;



public class SrednjaSkola extends Skola{


    public SrednjaSkola(String naziv, ArrayList<Student> student) {
        super(naziv, student);
    }

    //izbacuje sve studente koji imaju prosek manji od 3.
    @Override
    public void izbaci() {

        for(int i = getStudent().size() - 1; i >= 0; i--) {
            if(getStudent().get(i).prosek() < 3) {
                getStudent().remove(getStudent().get(i));
            }
        }

    }
}
