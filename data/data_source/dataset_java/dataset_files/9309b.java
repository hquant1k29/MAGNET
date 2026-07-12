public class GPTCloneBench  {

 public static void main (String [] args) 
 {
	 
    Map<String, Integer> map = new HashMap<String, Integer>();
		 
    for(String s : "House, House, House, Dog, Dog, Dog, Dog".split(", "))  {
		 
        if(map.containsKey(s)) 
            map.put(s, map.get(s) + 1);
			 
        else
            map.put(s, 1);
			 
    
		} 
    List<String> uniqueStrings = new ArrayList<String>(map.keySet());
		 
    List<Integer> values = new ArrayList<Integer>(map.values());
		 
    System.out.println("Output = " + String.join(", ", uniqueStrings));
		 
    System.out.println("Values = " + values);
		 

	} 


}