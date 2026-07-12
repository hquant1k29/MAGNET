public class GPTCloneBench  {

public void addString (String...myString)  {
	
    String o = Arrays.asList(myString).stream().collect(Collectors.joining(" AND "));
		
    System.out.println ("(" + o + ")");
		

	}


}