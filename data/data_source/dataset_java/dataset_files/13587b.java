public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Address address = new Address (new SomeCrap (null));
		
    Person person = new Person (address);
		
    measurePerformance (person);
		
    measurePerformanceSecure (person);
		

	}


}