public class GPTCloneBench  {

public void addString (String...myString)  {
	
    String combined = Stream.of(myString).collect(Collectors.joining(" AND ", "(", ")"));
		
    System.out.println (combined);
		

	}


}