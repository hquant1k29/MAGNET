public class GPTCloneBench  {

  static void merge(int[] a, int[] l, int[] r) 
 {
	 
    int totElem = l.length + r.length;
		 
    int i = 0;
		 
    int li = 0;
		 
    int ri = 0;
		 
  
    while (i < totElem && li < l.length && ri < r.length)
     {
		 
        if (l[li] < r[ri]) 
         {
			 
            a[i] = l[li];
				 
            i++;
				
            li++;
				
        
			} 
        else
         {
			 
            a[i] = r[ri];
				 
            i++;
				
            ri++;
				 
        
			}
    
		} 

	} 


}