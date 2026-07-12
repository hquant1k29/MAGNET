public class GPTCloneBench  {

 static void merge(int[] a, int[] l, int[] r) 
 {
	 
    int totElem = l.length + r.length;
		 
    int i = 0;
		 
    int li = 0;
		 
    int ri = 0;
		 
  
    while (i < totElem) 
     {
		 
        if (li < l.length && (ri == r.length || l[li] < r[ri]))  {
			 
            a[i] = l[li];
				 
            li++;
				 
        
			} 
        else if (ri < r.length)  {
			 
            a[i] = r[ri];
				 
            ri++;
				 
        
			} 
        i++;
			 
    
		}

	} 


}