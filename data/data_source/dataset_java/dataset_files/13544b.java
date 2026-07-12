public class GPTCloneBench  {

private void sort(int[] arr, int start, int finish)  {
	    int i = (start - finish) / 2 + start;
		
    int pivot = arr[i];
		
    arr[i] = arr[finish];
		
    arr[finish] = pivot;
		
    int count = start;
		    for (i = start;
		 i < finish;
		 i++)  {
		
        if (arr[i] <= pivot)  {
			
            int temp = arr[i];
				
            arr[i] = arr[count];
				
            arr[count] = temp;
				
            count++;
				
        
			}
    
		}
    
    arr[finish] = arr[count];
		
    arr[count] = pivot;
		    if (start < count - 1) sort(arr, start, count - 1);
		    if (count + 1 < finish) sort(arr, count + 1, finish);
		

	}


}