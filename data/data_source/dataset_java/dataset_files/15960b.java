public class GPTCloneBench  {

 public static String camelCaser(String str) {
	
    char[] chars = str.toCharArray();
		
    StringBuilder sb = new StringBuilder();
		
    for (int i = 0;
		 i < chars.length;
		 i++) {
		
        if (chars[i] == '_') {
			
            i++;
				
            sb.append(Character.toUpperCase(chars[i]));
				
        
			}
        else
            sb.append(chars[i]);
			
    
		}
    return sb.toString().replace("_","");
		

	}


}