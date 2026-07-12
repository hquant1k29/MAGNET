public class GPTCloneBench  {

public static void main(String[] args) {
	
    Scanner sc = new Scanner(System.in);
		
    System.out.println("Enter the number of elements: ");
		
    Integer[] arr = new Integer[sc.nextInt()];
		
    System.out.println("Enter the elements: ");
		
    for(int i=0;
		 i < arr.length;
		 i++) {
		
        arr[i] = sc.nextInt();
			
    
		}
    Arrays.sort(arr, Collections.reverseOrder());
		
    System.out.println("Highest Value in array: "+ arr[0]);
		
    System.out.println("Lowest Value in array: "+ arr[arr.length - 1]);
		

	}


}