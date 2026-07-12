public class GPTCloneBench  {

public int solution (int aX, int [] aA)  {
	 
    int vList [] = aA;
		 
    int vSum = 0;
		 
    int vX = aX;
		 
    int vSumV = vX * (vX + 1) / 2;
		 
    List < Integer > vArrayList = new ArrayList < Integer > ();
		 
    for (int vIii = 0;
		 vIii < vList.length;
		 vIii ++)  {
		 
        if (vList [vIii] <= vX && ! vArrayList.contains (vList [vIii]))  {
			
            vSum += vList [vIii];
				 
            if (vSum == vSumV)  {
				
                return vIii;
					 
            
				}
            vArrayList.add (vList [vIii]);
				 
        
			} 
    
		} 
    return -1;
		 

	}


}