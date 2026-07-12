public class GPTCloneBench  {

public static String center(String s, int width, char fill)  {
	
    if (s == null || width <= s.length())  {
		
        return s;
			
    
		}
    final StringBuilder buf = new StringBuilder(width);
		
    for (int i = 0;
		 i < (width - s.length()) / 2;
		 i++)  {
		
        buf.append(fill);
			
    
		}
    buf.append(s);
		
    while (buf.length() < width)  {
		
        buf.append(fill);
			
    
		}
    return buf.toString();
		

	}


}