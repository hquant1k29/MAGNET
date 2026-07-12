public class GPTCloneBench  {

public void addString (String...myString)  {
	
    List<String> stringList = Arrays.asList(myString);
		
    stringList.add(0, "(");
		
    stringList.add(")");
		
    System.out.println (String.join(" AND ", stringList));
		

	}


}