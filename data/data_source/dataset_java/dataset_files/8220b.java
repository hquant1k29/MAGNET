public class GPTCloneBench  {

 public static void main (String [] args) 
 {
	 
    Map<String, Integer> counter = new TreeMap<String, Integer>();
		 
    for(String word : "House, House, House, Dog, Dog, Dog, Dog".split(", "))  {
		
        if(counter.containsKey(word))
            counter.put(word, counter.get(word) + 1);
			
        else
            counter.put(word, 1);
			
    
		} 
    String outputString = String.join(", ", counter.keySet());
		 
    List<Integer> count = new ArrayList<Integer>(counter.values());
		 
    System.out.println("Output = " + outputString);
		 
    System.out.println("Values = " + count);
		 

	} 


}