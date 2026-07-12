public class GPTCloneBench  {

public void addString (String...myString)  {
	
    String separator = " AND ";
		
    StringBuilder sb = new StringBuilder ();
		
    sb.append ('(');
		
    int i = 0;
		
    while (i < myString.length)  {
		
        if (i > 0)  {
			
            sb.append (separator);
				
        
			}
        sb.append (myString[i]);
			
        i++;
			
    
		}
    sb.append (')');
		
    System.out.println (sb);
		

	}


}