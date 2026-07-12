public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    Map<String, Integer> quantity = new HashMap<String, Integer>();
		
    for (String s : "House, House, House, Dog, Dog, Dog, Dog".split(", "))  {
		
        if (quantity.containsKey(s))
            quantity.put(s, quantity.get(s) + 1);
			
        else
            quantity.put(s, 1);
			
    
		}
    String outputSentence = String.join(", ", quantity.keySet());
		
    List <Integer> numericals = new ArrayList<Integer>(quantity.values());
		
    System.out.println("Output = " + outputSentence);
		
    System.out.println("Values = " + numericals);
		

	}


}