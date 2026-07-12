public class GPTCloneBench  {

public String getTitle (String str)  {
	
    StringBuilder strBuilder = new StringBuilder ();
		
    int place = NO_VALUE;
		
    int count = Integer.parseInt (str.length () > 3 ? str.substring (str.length () - 3) : str);
		
    count %= 100;
		
    place = count < 20 ? (count % 20) - 1 : (count < 10 ? (count % 10) - 1: place);
		
    if (place != NO_VALUE && place < TOKENS.length)  {
		
        strBuilder.append (TOKENS [place]);
			
    
		}
    return strBuilder.toString ();
		

	}


}