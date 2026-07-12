public class GPTCloneBench  {

  public int solution (final int X, final int [] A)  {
	
    List < Integer > emptyPositionList = new ArrayList < Integer > ();
		
    for (int i = 1;
		
    i <= X;
		 i ++)  {
		
        emptyPositionList.add (i);
			
    
		}
    for (int i = 0;
		
    i < A.length;
		 i ++)  {
		
        emptyPositionList.remove (Integer.valueOf (A [i]));
			
        if (emptyPositionList.size () == 0)  {
			
            return i;
				
        
			}
    
		}
    return - 1;
		

	}


}