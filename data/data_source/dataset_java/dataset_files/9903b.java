public class GPTCloneBench  {

static void merge (int [] a, int [] l, int [] r) 
 {
	
    int szLL = l.length;
		
    int szRL = r.length;
		
    int totElem = szLL + szRL;
		
    int i, li, ri;
		
    li = ri = 0;
		
    for (i = 0;
		 i < totElem;
		 ++i)  {
		
        if (li < szLL && ri < szRL)  {
			
            if (l [li] < r [ri])  {
				
                a [i] = l [li];
					
                ++li;
					
            
				} else  {
				
                a [i] = r [ri];
					
                ++ri;
					
            
				}
        
			} else  {
			
            if (li < szLL)  {
				
                while (li < szLL)  {
					
                    a [i] = l [li];
						
                    ++li;
						
                    ++i;
						
                
					}
            
				}
            if (ri < szRL)  {
				
                while (ri < szRL)  {
					
                    a [i] = r [ri];
						
                    ++ri;
						
                    ++i;
						
                
					}
            
				}
        
			}
    
		}

	}

}