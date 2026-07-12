public class GPTCloneBench  {

 public static int[] removeDuplicates(int[] arr)  {
	
    int j = 0;
		
    int i = 1;
		
    if (arr.length == 0)
        return arr;
		
    while (i < arr.length)  {
		
        if (arr[i] == arr[j])
            i++;
			
        else
            arr[++j] = arr[i++];
			
    
		}
    int[] newArr = Arrays.copyOf(arr, j + 1);
		
    return newArr;
		

	}


}