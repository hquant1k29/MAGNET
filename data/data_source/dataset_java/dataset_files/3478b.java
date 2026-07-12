public class GPTCloneBench  {

public int solution (int x, int [] a)  {
	 
    int list [] = a;
		 
    int sum = 0;
		 
    int searchVal = x;
		 
    int sumV = searchVal * (searchVal + 1) / 2;
		 
    Set < Integer > arraySet = new HashSet < Integer > ();
		 
    arraySet.add (list [0]);
		 
    for (int iii = 0;
		
    iii < list.length;
		 iii ++)  {
		 
        if (list [iii] <= searchVal && ! arraySet.contains (list [iii]))  {
			 
            sum += list [iii];
				 
            if (sum == sumV)  {
				 
                return iii;
					 
            
				} 
            arraySet.add (list [iii]);
				 
        
			} 
    
		} 
    return - 1;
		 

	}


}