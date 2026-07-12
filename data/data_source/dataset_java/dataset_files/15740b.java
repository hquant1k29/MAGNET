public class GPTCloneBench  {

  public static void main (String args []) throws java.io.IOException  {
	
    // Declare a hashmap 
    HashMap<String, Integer> hm = new HashMap<String, Integer>();
		
    // Add elements to the hashmap
    for (String each : list)  {
		
        if (hm.containsKey(each))
            hm.put(each, hm.get(each) + 1);
			
        else
            hm.put(each, 1);
			
    
		}    // Sort the elements of the list
    Collections.sort(list);
		    // Iterate through the list and create a new arraylist for the each element
    List <ArrayList <String>> out = new ArrayList <ArrayList <String>> ();
		
    for (String each : list)  {
		
        ArrayList <String> temp = new ArrayList<String>();
			
        for (int j = 0;
			 j < hm.get(each);
			 j++)  {
			
            temp.add(each);
				
        
			}
        //add the arraylist to the new arraylist
        out.add (temp);
			
    
		}
    System.out.println(out);
		

	}


}