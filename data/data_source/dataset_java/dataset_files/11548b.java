public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    int max = Integer.MIN_VALUE;
		 int min = Integer.MAX_VALUE;
		
    int[] arr = new int[new Scanner(System.in).nextInt()];
		
    for(int idx=0;
		idx<arr.length;
		idx++)  {
		
        arr[idx] = new Scanner(System.in).nextInt();
			
        if(arr[idx]>max) max = arr[idx];
			
        if(arr[idx]<min) min = arr[idx];
			
    
		}
    System.out.println("Highest Value in array: "+ max);
		
    System.out.println("Smallest Value in array: "+ min);
		

	}


}