public class GPTCloneBench  {

public String getCode (String str)  {
	
    StringBuilder sb = new StringBuilder ();
		
    int i = NO_VALUE;
		
    int num = Integer.parseInt(str.length() > 3 ? str.substring(str.length() - 3) : str);
		
    num %= 100;
		
    i = num < 20 ? (num % 20) - 1 : (num < 10 ? (num % 10) - 1 : i);
		
    if (i != NO_VALUE && i < TOKENS.length)  {
		
        sb.append (TOKENS [i]);
			
    
		}
    return sb.toString ();
		

	}


}