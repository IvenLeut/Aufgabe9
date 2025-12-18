package h1;
import java.util.ArrayList;

public class PrioListe {
	public ArrayList<Patient> myList = new ArrayList<>();
	
	public void addPatient(Patient p) {
		if (myList.isEmpty()) {
			myList.add(0,p);
		}else {
		for (int i = 0; i < myList.size(); i++) {
			Patient a = myList.get(i);
			if (a.prio > p.prio) {
				myList.add(i, p);
				return;
			}
		}
		myList.add(p);
		}
	}
	
	public Patient getNextPatient() {
		Patient X = myList.get(0);
		myList.remove(0);
		return X; 
	}
	
	public int getPosition(Patient p) {
		return myList.indexOf(p);
	}
}
