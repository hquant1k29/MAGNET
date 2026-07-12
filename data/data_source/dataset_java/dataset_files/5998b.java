public class GPTCloneBench  {

public static void main (String [] args) {
	
    Map < String, Integer > uniqueStore = new LinkedHashMap < String, Integer > ();
		
    for (String word : "House, House, House, Dog, Dog, Dog, Dog".split (", "))  {
		
        if (uniqueStore.get (word) == null)  {
			
            uniqueStore.put (word, 1);
				
        
			} else  {
			
            uniqueStore.put (word, uniqueStore.get (word) + 1);
				
        
			}
    
		}
    String newString = join (uniqueStore.keySet (), ", ");
		
    List < Integer > repeats = new ArrayList < Integer > (uniqueStore.values ());
		
    System.out.println ("Output = " + newString);
		
    System.out.println ("Values = " + repeats);
		

	}


}