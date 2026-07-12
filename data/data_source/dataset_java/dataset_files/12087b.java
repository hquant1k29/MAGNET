public class GPTCloneBench  {

public void addString (String...myString)  {
	
    System.out.println (Arrays.stream(myString).collect(Collectors.joining(" AND ", "(", ")")));
		

	}


}