public class GPTCloneBench  {

 public static void main(String[] args) {
	
    Map<String, Integer> score = new HashMap<String, Integer>();
		
    for(String s : "House, House, House, Dog, Dog, Dog, Dog".split(", ")) {
		
        if (score.containsKey(s))
            score.put(s, score.get(s) + 1);
			
        else
            score.put(s, 1);
			
    
		}
    String outputString = String.join(", ", score.keySet());
		
    List<Integer> values = new ArrayList<Integer>(score.values());
		
    System.out.println("Output = " + outputString);
		
    System.out.println("Values = " + values);
		

	}


}