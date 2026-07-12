public class GPTCloneBench  {

void sort(int[] in, int l, int h)  {
	
    if (l < h)  {
		
        int m = (l+h) / 2;
			 
        sort(in, l, m);
			 
        sort(in , m+1, h);
			
        merge(in, l, m, h);
			
    
		}

	}


}