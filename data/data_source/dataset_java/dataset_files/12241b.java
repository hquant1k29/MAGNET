public class GPTCloneBench  {

public void addString (String...myString)  {
	
    String separator = " AND ";
		
    String output = "(" + Arrays.stream(myString).reduce((a, b) -> a + separator + b).get() + ")";
		
    System.out.println (output);
		

	}


}