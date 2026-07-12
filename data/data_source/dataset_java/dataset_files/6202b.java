public class GPTCloneBench  {

 public static void main (String [] args) 
 {
	 
    Map <String, Integer> result = new TreeMap<String, Integer>();
		 
    for (String s : "House, House, House, Dog, Dog, Dog, Dog".split(", "))  {
		
        if (result.containsKey(s)) 
            result.put(s, result.get(s) + 1);
			
        else
            result.put(s, 1);
			
    
		} 
    String uniqueString = String.join(", ", result.keySet());
		 
    List<Integer> value = new ArrayList<Integer>(result.values());
		 
    System.out.println("Output = " + uniqueString);
		 
    System.out.println("Values = " + value);
		 

	} 


}