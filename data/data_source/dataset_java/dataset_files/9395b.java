public class GPTCloneBench  {

void s(int[] i, int s, int e)  {
	
    if(s<e) {
		
        int p=i[e];
			
        int l=s;
			
        int r=e;
			
        while(l<=r) {
			
            while(i[l]<p)
             l++;
				
            while(i[r]>p) 
             r--;
				
            if(l<=r) {
				
                int t=i[l];
					
                i[l++]=i[r--];
					
                t=i[r];
					
            
				}
        
			}
        s(i,s,r);
			
        s(i,l,e);
			
    
		}

	}


}