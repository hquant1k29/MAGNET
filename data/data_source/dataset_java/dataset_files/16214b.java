public class GPTCloneBench  {

  
public void sort(int[] input, int p, int q)  {
	
    if (p<q)  {
		
        int r=(p+q)/2;
			 
        sort(input, p, r);
			 
        sort(input, r+1, q);
			 
        merge(input, p, r, q);
			
    
		}

	}


}