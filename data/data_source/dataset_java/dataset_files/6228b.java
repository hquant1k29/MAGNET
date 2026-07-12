public class GPTCloneBench  {

 public static void main (String [] args) 
 {
	 
    Map<String, Integer> store = new LinkedHashMap<String, Integer>();
		 
    for(String s : "House, House, House, Dog, Dog, Dog, Dog".split(", "))  {
		
        if(store.containsKey(s))
            store.put(s, store.get(s) + 1);
			
        else
            store.put(s, 1);
			
    
		}
    String outputString = String.join(", ", store.keySet());
		
    List<Integer> summations = new ArrayList<Integer>(store.values());
		
    System.out.println("Output = " + outputString);
		
    System.out.println("Values = " + summations);
		

	}


}