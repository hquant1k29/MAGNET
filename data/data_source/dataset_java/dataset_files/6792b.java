public class GPTCloneBench  {

public static String center(String b, int a, char c)  {
	
    if (b == null || a <= b.length())  {
		
        return b;
			
    
		} else  {
		
        StringBuilder d = new StringBuilder(a);
			
        for (int i = 0;
			 i < (a - b.length()) / 2;
			 i++)  {
			
            d.append(c);
				
        
			}
        d.append(b);
			
        while (d.length() < a)  {
			
            d.append(c);
				
        
			}
        return d.toString();
			
    
		}

	}


}