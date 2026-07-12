public class GPTCloneBench  {

public static String camelCaser (String sequence)  {
	
    String [] items = sequence.split ("_");
		
    String res = "";
		
    for (String item : items)  {
		
        if (! item.isEmpty ())  {
			
            res += Character.toUpperCase (item.charAt (0));
				
            if (item.length () > 1)  {
				
                res += item.substring(1);
					
            
				}
        
			}
    
		}
    return res;
		

	}


}