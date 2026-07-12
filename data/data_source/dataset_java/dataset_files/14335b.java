public class GPTCloneBench  {

  public String toString ()  {
	
    List<String> lstString = new ArrayList<>();
		
    lstString.add("Attributes are a = " + a + " and b = " + b);
		
    for (A elem : aList)  {
		
        lstString.add(elem.toString());
			
    
		}
    return String.join("\n", lstString);
		

	}


}