public class GPTCloneBench  {

  public void addString (String myString)  {
	
        String sep = " AND ";
		
        String result = "( ";
		
        for (String str : myString)
            result+= str + sep;
		        result = result.substring(0, result.length()-5);
		
        result += " )";
		
        System.out.println(result);
		

	}


}