public class GPTCloneBench  {

 public static void main (String args [])  {
	
    System.out.println("Enter the number of elements: ");
		
    int[] arr = new int[new Scanner(System.in).nextInt()];
		
    System.out.println("Enter the elements: ");
		
    for(int i = 0;
		 i < arr.length;
		 i++) {
		
        arr[i] = new Scanner(System.in).nextInt();
			
    
		}
    System.out.println("Highest Value in array: " + Arrays.stream(arr).max().getAsInt());
		
    System.out.println("Smallest Value in array: " + Arrays.stream(arr).min().getAsInt());
		

	}


}