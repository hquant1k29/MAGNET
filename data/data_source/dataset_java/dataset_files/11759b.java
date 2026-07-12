public class GPTCloneBench  {

void sort(int []a, int l, int r)  {
	
    if(l < r)  {
		 
        int n = (l+r)/2;
			 
        sort(a,l,n);
			 
        sort(a,n+1,r);
			
        merge(a,l,n,r);
			
    
		}

	}


}