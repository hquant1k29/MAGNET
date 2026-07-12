public class GPTCloneBench  {

 public int loneSum (int a, int b, int c)  {
	
    int[] arr = new int[]  {
		a, b, c
		};
    int sum = 0;
		
    for (int i = 0;
		 i < arr.length;
		 i++)  {
		
        if (arr[i] != arr[(i + 1) % arr.length] && arr[i] != arr[(i + 2) % arr.length]) sum += arr[i];
			
    
		}
    return sum;
		

	}


}