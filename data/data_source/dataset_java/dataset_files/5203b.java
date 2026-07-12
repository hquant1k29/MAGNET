public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Map < String, Integer > countMap = new LinkedHashMap < String, Integer > ();
		
    for (String s : "House, House, House, Dog, Dog, Dog, Dog".split (", "))  {
		
        if (countMap.get (s) == null) 
            countMap.put (s, 1);
			
        else 
            countMap.put (s, countMap.get (s) + 1);
			
    
		}
    String uniqueString = join (countMap.keySet (), ", ");
		
    List < Integer > counts = new ArrayList < Integer > (countMap.values ());
		 
    System.out.println ("Output = " + uniqueString);
		
    System.out.println ("Values = " + counts);
		 

	}


}