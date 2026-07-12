public class GPTCloneBench  {

public static void main (String [] args) {
	
    Map < String, Integer > dictionary = new LinkedHashMap < String, Integer > ();
		
    for (String s : "House, House, House, Dog, Dog, Dog, Dog".split (", "))  {
		
        if (dictionary.get (s) == null)  {
			
            dictionary.put (s, 1);
				
        
			} else  {
			
            dictionary.put (s, dictionary.get (s) + 1);
				
        
			}
    
		}
    String outputString = join (dictionary.keySet (), ", ");
		
    List < Integer > frequencies = new ArrayList < Integer > (dictionary.values ());
		
    System.out.println ("Output = " + outputString);
		
    System.out.println ("Values = " + frequencies);
		

	}


}