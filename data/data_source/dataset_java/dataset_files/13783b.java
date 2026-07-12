public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Address address = new NullAddress ();
		
    Person person = new Person (address);
		
    measurePerformance (person);
		
    measurePerformanceSecure (person);
		

	}


}