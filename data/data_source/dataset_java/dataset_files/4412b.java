public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Map < String, Integer > items = new LinkedHashMap < String, Integer > ();
		
    for (String item : "House, House, House, Dog, Dog, Dog, Dog".split (", "))  {
		
        if (items.get (item) == null) 
            items.put (item, 1);
			
        else 
            items.put (item, items.get (item) + 1);
			
    
		}
    String uniqueString = join (items.keySet (), ", ");
		
    List < Integer > occurrences = new ArrayList < Integer > (items.values ());
		 
    System.out.println ("Output = " + uniqueString);
		
    System.out.println ("Values = " + occurrences);
		

	}


}