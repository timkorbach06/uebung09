package h1;
import java.util.ArrayList;

public class PrioListe {
	ArrayList<Patient> myList=new ArrayList<>();
	public PrioListe() {
		myList = new ArrayList<>();
	}
	public void addPatient(Patient p) {
		for(int i = 0;i < myList.size();i++) {
			if(p.prio<myList.get(i).prio) {
				myList.add(i,p);
				return;
			}
		}
		myList.add(p);
	}
	public Patient getNextPatient() {
		return myList.removeFirst();
	}
	public int getPosition(Patient p) {
		for(int i = 0;i < myList.size();i++) {
			if(p==myList.get(i)) {
				return i;
			}
		}
		return -1;
	}
	public void printOut() {
		for(int i=0;i<myList.size();i++) {
			System.out.println("Name: " + myList.get(i).name + " Prio: " +  myList.get(i).prio);
		}
	}
}
