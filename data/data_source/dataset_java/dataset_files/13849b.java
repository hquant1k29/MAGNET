public class GPTCloneBench  {

private static String decrypt(String str)  {
	
    StringBuilder result = new StringBuilder();
		
    String[] splited = str.split("#");
		
    for (String s : splited)  {
		
        if (!s.isEmpty())  {
			
            result.append(Character.toChars(Integer.parseInt(s) + 96));
				
        
			}
    
		}
    return result.toString();
		

	}


}