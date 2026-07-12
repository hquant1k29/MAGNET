public class GPTCloneBench  {

  public static void main (String args []) throws java.io.IOException  {
	
    // Declare a hashmap and a set
    HashMap<String, Integer> hm = new HashMap<String, Integer>();
		
    Set<String> s = new HashSet<String>();
		
    // Add the elements of the list to the hashmap
    for (String each : list)  {
		
        if (hm.containsKey(each))
            hm.put(each, hm.get(each) + 1);
			
        else
            hm.put(each, 1);
			
    
		}
    // Add the keys of the hashmap to the set
    for (String each: hm.keySet())
        s.add(each);
		
    // Iterate through the set and create a new arraylist for the each element
    for (String each: s)  {
		
        System.out.println(each);
			
        List <ArrayList <String>> out = new ArrayList <ArrayList <String>> ();
			 
        ArrayList <String> newList = new ArrayList <String> ();
			
        for (int j = 0;
			 j < hm.get(each);
			 j++)  {
			
            newList.add(each);
				
        
			}
        // add the arraylist to the new arraylist
        out.add (newList);
			
    
		}
    System.out.println(out);
		

	}


}