public class GPTCloneBench  {

public void addString (String...myString)  {
	
    System.out.println (
        Arrays.stream(myString)
            .reduce((a, b) -> a + " AND " + b)
            .map(s -> "(" + s + ")")
            .orElse("()")
    );
		

	}


}