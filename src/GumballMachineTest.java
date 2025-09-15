
public class GumballMachineTest {

	public static void main(String[] args) {
		testGumballMachine();
	}

	public static void testGumballMachine() {
		GumballMachine machine1 = new GumballMachine(5);
		machine1.insertQuarter(); //HasQuater
		machine1.turnCrank();   // SoldState NoQuarter
		machine1.insertQuarter(); //HasQuater
//		machine1.turnCrank();   // SoldState NoQuarter
//		machine1.insertQuarter(); //HasQuater
//		machine1.turnCrank();   // SoldState NoQuarter
//		machine1.insertQuarter(); //HasQuater
//		machine1.turnCrank();   // SoldState NoQuarter
//		machine1.insertQuarter(); //HasQuater
//		machine1.turnCrank();   // SoldState SoldOut	
//		
//		machine1.insertQuarter(); // SoldOut
//		machine1.turnCrank();   //  SoldOut
	}
}
