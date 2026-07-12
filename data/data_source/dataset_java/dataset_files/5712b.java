public class GPTCloneBench  {

public static void main (String args [])  {
	
    int min = Integer.MAX_VALUE, max = Integer.MIN_VALUE;
		
    System.out.println("Enter the number of elements: ");
		
    Scanner sc = new Scanner (System.in);
		
    int n = sc.nextInt();
		
    int[] arr = new int[n];
		
    System.out.println("Enter the elements: ");
		
    for (int i= 0;
		 i < arr.length;
		 i++)  {
		
        arr[i] = sc.nextInt();
			
        if (arr[i] > max) max = arr[i];
			
        else if (arr[i] < min) min = arr[i];
			
    
		}
    System.out.println("Highest Value in array: " + max);
		
    System.out.println("Smallest Value in array: " + min);
		

	}


}