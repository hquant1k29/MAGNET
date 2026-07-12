public class GPTCloneBench  {

  public String toString ()  {
	
    StringBuilder sb = new StringBuilder ();
		
    sb.append ("Object holds a = " + a + " and b = " + b + "\n");
		
    for (A elem : aList)  {
		
        sb.append (elem.toString() + "\n");
			
    
		}
    return sb.toString ();
		

	}


}