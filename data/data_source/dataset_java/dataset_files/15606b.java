public class GPTCloneBench  {

 public static void main (String args []) throws java.io.IOException  {
	
    // Use a set to store the elements of the list
    Set<String> set = new TreeSet<String>();
		
    for (String element : list)
        set.add(element);
		
    // Create an empty hashmap
    HashMap<String, Integer> mapOut = new HashMap<String, Integer>();
		
    // Iterate through the list and store the frequency in the hashmap
    for (String each : set)  {
		
        int count = 0;
			
        for (String current : list)  {
			
            if (each.equals(current))
                count++;
				
        
			}
        mapOut.put(each, count);
			
    
		}
    // Sort the list 
    Collections.sort(list);
		
    //Declare a list of ArrayLists
    List < ArrayList <String> > newList = new ArrayList <ArrayList<String>>();
		
    // Iterate through the map and create a new arraylist for the each element
    for (String each : mapOut.keySet())  {
		
        System.out.println(each);
			
        ArrayList <String> temp = new ArrayList<String>();
			
        for (int j = 0;
			 j < mapOut.get(each);
			 j++)  {
			
            temp.add(each);
				
        
			}
        //add the arraylist to the new arraylist
        newList.add(temp);
			
    
		}
    System.out.println(newList);
		

	}


}