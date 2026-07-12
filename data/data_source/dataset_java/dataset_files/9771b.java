public class GPTCloneBench  {

public static String join(String separator, String...values)  {
	
    if (values.length < 1)  {
		
        return "";
			
    
		}
    char [] sep = separator.toCharArray();
		
    int totalLength = (values.length - 1) * sep.length;
		
    
    for (int i = 0;
		 i < values.length;
		 i++)  {
		
        if (values[i] == null)  {
			
            values[i] = "";
				
        
			}
        else  {
			
            totalLength += values[i].length();
				
        
			}
    
		}
    
    char [] result = new char[totalLength];
		
    int position = 0;
		
    
    for (int i = 0, end = values.length - 1;
		 i < end;
		 i++)  {
		
        String str = values[i];
			
        int length = str.length();
			
        str.getChars(0, length, result, position);
			
        position += length;
			
        
        System.arraycopy(sep, 0, result, position, sep.length);
			
        position += sep.length;
			
    
		}
    
    String lastStr = values[values.length - 1];
		
    lastStr.getChars(0, lastStr.length(), result, position);
		
    position += lastStr.length();
		
    
    return new String (result);
		

	}


}