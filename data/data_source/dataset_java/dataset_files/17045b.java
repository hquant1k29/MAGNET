public class GPTCloneBench  {

static void merge(int[] a, int[] l, int[] r)  {
	
    int i = 0, j = 0, k = 0;
		
    while (i < l.length && j < r.length)  {
		
        if (l[i] <= r[j])  {
			
            a[k++] = l[i++];
				
        
			} else  {
			
            a[k++] = r[j++];
				
        
			}
    
		}
    while (i < l.length)  {
		
        a[k++] = l[i++];
			
    
		}
    while (j < r.length)  {
		
        a[k++] = r[j++];
			
    
		}

	}


}