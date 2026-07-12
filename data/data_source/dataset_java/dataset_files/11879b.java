public class GPTCloneBench  {

  static void merge(int[] a, int[] l, int[] r) 
 {
	 
    int totElem = l.length + r.length;
		 
    int i = 0;
		 
    int li = 0;
		 
    int ri = 0;
		 
  
    while (i < totElem) 
     {
		 
        // Check if any elements remain in l 
        if (li < l.length && ri < r.length) 
         {
			 
            // Compare li and ri 
            a[i] = (l[li] < r[ri]) ? l[li++] : r[ri++];
				 
        
			} 
        else if (li < l.length) 
         {
			 
            // Use l element 
            a[i] = l[li++];
				 
        
			} 
        else if (ri < r.length) 
         {
			 
            // Use r element 
            a[i] = r[ri++];
				 
        
			} 
        i++;
			 
    
		} 

	} 


}