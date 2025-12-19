package h2;
import java.util.ArrayList;

public class Bus {
	ArrayList<Passenger> passengers=new ArrayList<>();
	public Bus() {
		passengers=new ArrayList<>();
	}
	public void enterBus(Passenger p) {
		passengers.add(p);
	}
	public void exitBus() {
		for(int i=passengers.size()-1;i>=0;i--) {
			if(passengers.get(i).planned==passengers.get(i).visited) {
				passengers.remove(i);
			}
		}
	}
	public void nextStop(Passenger[] boarding) {
		for(int i=0;i<passengers.size();i++) {
			passengers.get(i).visited=passengers.get(i).visited + 1;
		}
		exitBus();
		for(int i=0;i<boarding.length;i++) {
			passengers.add(boarding[i]);
		}
	}
	public void nextStop() {
	    nextStop(new Passenger[0]);
	}
	public ArrayList<Passenger> findPassengersWithoutTickets() {
		ArrayList<Passenger> ohneTicket=new ArrayList<>();
		for(int i=passengers.size()-1;i>=0;i--) {
			if(!passengers.get(i).ticket) {
				ohneTicket.add(passengers.get(i));
				passengers.remove(i);
			}
		}
		return ohneTicket;
	}
	public void transferPassengers(Bus otherBus,String[] passengerNames) {
		for(int i=passengers.size()-1;i>=0;i--){
			for(int j=0;j<passengerNames.length;j++) {
				if(passengers.get(i).name.equals(passengerNames[j])) {
					otherBus.enterBus(passengers.get(i));
					passengers.remove(i);
					break;
				}
			}
		}
	}
	public void printPassengers() {
		for(Passenger p : passengers){
			System.out.println(p.name);
		}
	}
	
}
