public class GPTCloneBench  {

  public String toString ()  {
	
    StringBuilder sb = new StringBuilder ();
		
    sb.append ("Object contains a = " + a + " and b = " + b + "\n");
		
    for (A elem : aList)  {
		
        sb.append (elem + "\n");
			
    
		}
    return sb.toString ();
		

	}


}