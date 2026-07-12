public class GPTCloneBench  {

public int solution (int x, int [] a)  {
	 
    int list [] = a;
		 
    int sum = 0;
		 
    int searchVal = x;
		 
    int sumV = searchVal * (searchVal + 1) / 2;
		 
    List < Integer > arrayList = new ArrayList < Integer > ();
		 
    for (int iii = 0;
		
    iii < list.length;
		 iii ++)  {
		 
        if (list [iii] <= searchVal && ! arrayList.contains (list [iii]))  {
			 
            sum += list [iii];
				 
            if (sum == sumV)  {
				 
                return iii;
					 
            
				} 
            arrayList.add (list [iii]);
				 
        
			} 
    
		} 
    return - 1;
		 

	}


}