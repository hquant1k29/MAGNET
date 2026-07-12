public class GPTCloneBench  {

 public static void main (String args []) throws java.io.IOException  {
	
    // Declare a Map 
    Map<String, Integer> mapOut = new HashMap<>();
		
   // Iterate through the list and create a new arraylist for the each element
    for (String each : list)  {
		
        if (mapOut.containsKey(each))
            mapOut.put(each, mapOut.get(each) + 1);
			
        else
            mapOut.put(each, 1);
			
    
		}
    // Sort the list 
    Collections.sort(list);
		
    // Declare a list of ArrayLists
    List < ArrayList <String> > out = new ArrayList < ArrayList <String> > ();
		 
    // Iterate through the map and create a new arraylist for the each element
    for (String each : mapOut.keySet())  {
		
        System.out.println(each);
			
        List <String> temp = new ArrayList<String>();
			
        for (int j = 0;
			 j < mapOut.get(each);
			 j++)  {
			
            temp.add(each);
				
        
			}
        //add the arraylist to the new arraylist
        out.add(temp);
			
    
		}
    System.out.println(out);
		

	}


}