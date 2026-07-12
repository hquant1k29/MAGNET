public class GPTCloneBench  {

  public void addString (String myString)  {
	
        String join = " AND ";
		
        String result = Arrays.stream(myString).collect(Collectors.joining(join, "(", ")"));
		
        System.out.println(result);
		

	}


}