public class GPTCloneBench  {

public String getLabel (String val)  {
	
    StringBuilder strBuild = new StringBuilder ();
		
    int idx = NO_VALUE;
		
    int figure = Integer.parseInt (val.length () > 3? val.substring(val.length () - 3) : val);
		
    figure %= 100;
		
    if (figure < 10)  {
		
        idx = (figure % 10) - 1;
			
    
		} else if (figure < 20)  {
		
        idx = (figure % 20) - 1;
			
    
		}
    if (idx != NO_VALUE && idx < TOKENS.length)  {
		
        strBuild.append (TOKENS[idx]);
			
    
		}
    return strBuild.toString ();
		

	}


}