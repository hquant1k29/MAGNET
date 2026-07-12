public class GPTCloneBench  {

 public static void main (String [] args) 
 {
	 
    Map<String, Integer> list = new TreeMap<String, Integer>();
		 
    for(String string : "House, House, House, Dog, Dog, Dog, Dog".split(", ")) 
     {
		
        if(list.containsKey(string))
            list.put(string, list.get(string) + 1);
			 
        else
            list.put(string, 1);
			 
    
		}
    String outputString = String.join(", ", list.keySet());
		 
    List<Integer> num = new ArrayList<Integer>(list.values());
		 
    System.out.println("Output = " + outputString);
		 
    System.out.println("Values = " + num);
		

	} 


}