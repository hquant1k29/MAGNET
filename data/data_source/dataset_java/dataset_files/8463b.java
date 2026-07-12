public class GPTCloneBench  {

void sort(int[] a, int b, int e)  {
	
    if (b >= e) 
        return;
		 
    int pivot = a[e];
		
    int l = b;
		
    int h = e;
		
    while (l <= h)  {
		
        while (a[l] < pivot) 
            l++;
			
        while (a[h] > pivot) 
            h--;
			
        if (l <= h)  {
			
            int tmp = a[l];
				 
            a[l++] = a[h];
				 
            a[h--] = tmp;
				
        
			}
    
		} 
    sort(a, b, h);
		
    sort(a, l, e);
		

	}


}