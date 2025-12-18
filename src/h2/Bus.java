package h2;
import java.util.ArrayList;
import java.util.Arrays; 
public class Bus {
	public ArrayList<Passenger> passengers;
	
	public Bus () {
		passengers = new ArrayList<>();
	}
	
	public void enterBus(Passenger p) {
		passengers.add(p);
	}
	
	private void exitBus() {
		for (int i = passengers.size()-1; i >= 0; i--) {
			Passenger x = passengers.get(i);
			if (x.planned == x.visited){
				passengers.remove(i);
			}
		}
	}
	
	public void nextStop(Passenger [] boarding) {
		for (int i = passengers.size()-1; i >= 0; i--) {
			Passenger x = passengers.get(i);
			x.visited ++; 
		}
		exitBus();
		passengers.addAll(Arrays.asList(boarding));
	}
	
	public void nextStop() {
		for (int i = 0; i < passengers.size(); i++) {
			Passenger x = passengers.get(i);
			x.visited ++; 
		}
		exitBus();
	}
	
	public ArrayList<Passenger> findPassengersWithoutTickets() {
		ArrayList<Passenger> z = new ArrayList<>();
		for (int i = passengers.size()-1; i >= 0 ; i--) {
			Passenger x = passengers.get(i);
			if (x.ticket == false) {
				z.add(0,x);
				passengers.remove(i);
			}
		}
		return z; 
	}
	
	public void transferPassengers(Bus otherBus, String[] passengerNames) {
		   ArrayList<Passenger> toTransfer = new ArrayList<>();

	        for (int i = 0; i < passengers.size(); i++) {
	            Passenger p = passengers.get(i);
	            for (int j = 0; j < passengerNames.length; j++) {
	                if (p.name.equals(passengerNames[j])) {
	                    toTransfer.add(p); 
	                    break;
	                }
	            }
	        }
	        for (int i = passengers.size() - 1; i >= 0; i--) {
	            Passenger p = passengers.get(i);
	            for (int j = 0; j < passengerNames.length; j++) {
	                if (p.name.equals(passengerNames[j])) {
	                    passengers.remove(i);
	                    break;
	                }
	            }
	        }
	        for (int i = 0; i < toTransfer.size(); i++) {
	            otherBus.enterBus(toTransfer.get(i));
	        }
	    }
	}
