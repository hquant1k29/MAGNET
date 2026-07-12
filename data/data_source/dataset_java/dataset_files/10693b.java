public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Address address = new Address (SomeCrap.NULL);
		
    Person person = new AddressedPerson (address);
		
    measurePerformance (person);
		
    measurePerformanceSecure (person);
		

	}


}