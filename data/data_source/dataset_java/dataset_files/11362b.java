public class GPTCloneBench  {

public static void main (String [] args)  {
	
    SomeCrap someCrap = null;
		
    Address address = new Address (someCrap);
		
    Person person = new Person (address);
		
    measurePerformance (person);
		
    measurePerformanceSecure (person);
		

	}


}