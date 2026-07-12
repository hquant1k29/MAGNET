public class GPTCloneBench  {

public static void main (String [] args)  {
	
    List < String > keywords = Arrays.asList ("Apple", "Ananas", "Mango", "Banana", "Beer");
		
    Map < Character, List < String > > result = new HashMap < Character, List < String > > ();
		
    for (String k : keywords)  {
		
        if (result.containsKey (k.charAt(0)))  {
			
            result.get (k.charAt(0)).add (k);
				
        
			}
        else  {
			
            List < String > newList = new ArrayList<String>();
				
            newList.add (k);
				
            result.put (k.charAt(0), newList);
				
        
			}
    
		}
    for (List < String > list : result.values ())  {
		
        Collections.sort (list);
			
    
		}
    System.out.println (result);
		

	}


}