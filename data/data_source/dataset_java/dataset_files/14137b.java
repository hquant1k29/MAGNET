public class GPTCloneBench  {

static void merge(int[] a, int[] l, int[] r)  {
	
    int i = 0, j = 0, k = 0;
		
    for (;
		 i < l.length && j < r.length;
		 k++)  {
		
        if (l[i] <= r[j])  {
			
            a[k] = l[i++];
				
        
			} else  {
			
            a[k] = r[j++];
				
        
			}
    
		}
    for (;
		 i < l.length;
		 i++, k++)  {
		
        a[k] = l[i];
			
    
		}
    for (;
		 j < r.length;
		 j++, k++)  {
		
        a[k] = r[j];
			
    
		}

	}


}