package h2;
import java.util.ArrayList;


public class H2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bus mainBus=new Bus();
		Passenger eins=new Passenger("Tom",3,true);
		Passenger zwei=new Passenger("Timmy",2,true);
		Passenger drei=new Passenger("Kanye",7,false);
		Passenger vier=new Passenger("Nicky",1,true);
		mainBus.enterBus(eins);
		mainBus.enterBus(zwei);
		mainBus.enterBus(drei);
		mainBus.enterBus(vier);
		mainBus.printPassengers();
		Passenger neuEins=new Passenger("Dan",5,true);
		Passenger neuZwei=new Passenger("Brad",4,false);
		Passenger boarding[]= {neuEins,neuZwei};
		mainBus.nextStop(boarding);
		System.out.println("Passengers nach Boarding: ");
		mainBus.printPassengers();
		ArrayList<Passenger> ohneTicket=mainBus.findPassengersWithoutTickets();
		System.out.println("Passengers ohne Ticket: ");
		for (Passenger p : ohneTicket) {
		    System.out.println(p.name);
		}
		Bus otherBus=new Bus();
		String passengerNames[]= {"Dan"};
		mainBus.transferPassengers(otherBus,passengerNames);
		System.out.println("Passengers nach Transfer: ");
		mainBus.printPassengers();
	}
}
