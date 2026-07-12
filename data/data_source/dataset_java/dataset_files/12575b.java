public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Address address = new Address ();
		
    Person person = PersonFactory.newNullPerson ();
		
    measurePerformance (person);
		
    measurePerformanceSecure (person);
		

	}


}