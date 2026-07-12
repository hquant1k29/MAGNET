public class GPTCloneBench  {

 static String encrypt (String data)  {
	
    char[] chars = data.toCharArray();
		
    for (int i = 0;
		 i < chars.length;
		 i++)  {
		
        if (chars[i] >= 'a' && chars[i] <= 'z')  {
			
            chars[i] = chars[i] == 'z' ? 'a' : (char) (chars[i] + 1);
				
        
			}
    
		}
    return new String(chars);
		

	}


}