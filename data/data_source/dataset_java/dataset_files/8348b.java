public class GPTCloneBench  {

 public static void main(String[] args) {
	
    Map<String, Integer> tables = new LinkedHashMap<String, Integer>();
		
    for(String s : "House, House, House, Dog, Dog, Dog, Dog".split(", ")) {
		
        if(tables.containsKey(s))
            tables.put(s, tables.get(s) + 1);
			
        else
            tables.put(s, 1);
			
    
		}
    String outputString = String.join(", ", tables.keySet());
		
    List<Integer> counts = new ArrayList<Integer>(tables.values());
		
    System.out.println("Output = " + outputString);
		
    System.out.println("Values = " + counts);
		

	}


}