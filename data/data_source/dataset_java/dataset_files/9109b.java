public class GPTCloneBench  {

public String getAlias (String name)  {
	
    StringBuilder sr = new StringBuilder ();
		
    int i = NO_VALUE;
		
    int digits = Integer.parseInt (name.length() > 3? name.substring(name.length() - 3) : name);
		
    digits %= 100;
		
    if (digits < 10)  {
		
        i = (digits % 10) - 1;
			
    
		} else if (digits < 20)  {
		
        i = (digits % 20) - 1;
			
    
		}
    if (i != NO_VALUE && i < TOKENS.length)  {
		
        sr.append (TOKENS[i]);
			
    
		}
    return sr.toString ();
		

	}


}