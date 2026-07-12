public class GPTCloneBench  {

 public static void main (String args []) throws java.io.IOException  {
	
    // Create a List to store the elements of the list 
    List<String> listOut = new ArrayList<String>();
		
    // Iterate through the list and store unique elements
    for(String element : list)
        if(!listOut.contains(element))
            listOut.add(element);
		
    // Sort the list 
    Collections.sort(listOut);
		
    // Declare a list of ArrayLists
    List <ArrayList <String>> arrays = new ArrayList <ArrayList <String>>();
		
    // Iterate through the list and create a new arraylist for the each element
    for (String each : listOut)  {
		
        System.out.println(each);
			
        ArrayList <String> listIn = new ArrayList <String>();
			
        for (int i = 0;
			 i < list.size();
			 i++)  {
			
            if (each.equals(list.get(i)))
                listIn.add(each);
				
        
			}
        // add the arraylist to the new arraylist
        arrays.add(listIn);
			
    
		}
    System.out.println(arrays);
		

	}


}