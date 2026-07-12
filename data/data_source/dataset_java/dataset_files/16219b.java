public class GPTCloneBench  {

  public void addString (String myString)  {
	
        String delimiter = " AND ";
		
        String result = "(";
		
        result = Arrays.stream(myString).collect(Collectors.joining(delimiter));
		
        result += ")";
		
        System.out.println(result);
		

	}


}