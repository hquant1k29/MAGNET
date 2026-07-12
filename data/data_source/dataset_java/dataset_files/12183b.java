public class GPTCloneBench  {

 public static String join(Object[] objects, String delimiter)  {
	
    String result = "";
		
    for (Object o : objects)  {
		
        result += o.toString();
			
        if (!o.equals(objects[objects.length - 1]))  {
			
            result += delimiter;
				
        
			}
    
		}
    return result;
		

	}


}