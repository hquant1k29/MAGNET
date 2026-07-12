public class GPTCloneBench  {

public static void main (String [] args)  {
	   
    Person person = new Person (Address.NULL);
		
    measurePerformance (person);
		
    measurePerformanceSecure (person);
		

	}


}