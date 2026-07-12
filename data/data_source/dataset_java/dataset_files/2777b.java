public class GPTCloneBench  {

public static String camelCaser (String input)  {
	
    String [] elements = input.split ("_");
		
    String result = "";
		
    for (String element : elements)  {
		
        if (! element.isEmpty ())  {
			
            result += Character.toUpperCase (element.charAt (0));
				
            if (element.length () > 1)  {
				
                result += element.substring(1);
					
            
				}
        
			}
    
		}
    return result;
		

	}


}