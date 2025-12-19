package h1;

public class H1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PrioListe prioListe = new PrioListe();
		Patient eins = new Patient("Tom",3);
		Patient zwei = new Patient("Hans",10);
		Patient drei = new Patient("Jenny",2);
		Patient vier = new Patient("Baran",9);
		Patient fünf = new Patient("Jack",1);
		prioListe.addPatient(eins);
		prioListe.addPatient(zwei);
		prioListe.addPatient(drei);
		prioListe.addPatient(vier);
		prioListe.addPatient(fünf);
		System.out.println("Nach 5 mal adden: ");
		prioListe.printOut();
		prioListe.getNextPatient();
		prioListe.getNextPatient();
		System.out.println("Nach getnext: ");
		prioListe.printOut();
		System.out.println("Position " + prioListe.getPosition(zwei));
	}
}
