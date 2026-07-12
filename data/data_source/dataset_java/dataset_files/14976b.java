public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Address address = AddressFactory.newNullAddress ();
		
    Person person = new Person (address);
		
    measurePerformance (person);
		
    measurePerformanceSecure (person);
		

	}


}