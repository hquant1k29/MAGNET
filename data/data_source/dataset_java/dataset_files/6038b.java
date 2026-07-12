public class GPTCloneBench  {

static void merge_v4 (int [] a, int [] l, int [] r)  {
	
    int totElem = l.length + r.length;
		
    int i, li, ri;
		
	i=0;
		 li=0;
		 ri=0;
		
    while (i < totElem)  {
		
		if(li == l.length && ri != r.length) {
			
			a[i] = r[ri];
				
			i++;
				
			ri++;
				
		
			}
		else if(ri == r.length && li != l.length) {
			
			a[i] = l[li];
				
			i++;
				
			li++;
				
		
			}
		else {
			
			if (l [li] < r [ri])  {
				
				a [i] = l [li];
					
				i ++;
					
				li ++;
					
			
				} else  {
				
				a [i] = r [ri];
					
				i ++;
					
				ri ++;
					
			
				}
		
			}
    
		}

	}


}