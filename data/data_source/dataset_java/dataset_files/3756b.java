public class GPTCloneBench  {

public int solution (int Y, int [] B)  {
	
    Set < Integer > leaves = new HashSet < > ();
		
    for (int i = 0;
		
    i < B.length;
		 i ++)  {
		
        leaves.add (B [i]);
			
        if (leaves.contains (Y) && leaves.size () == Y) return i;
			
    
		}
    return - 1;
		

	}


}