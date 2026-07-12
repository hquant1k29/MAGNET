public class GPTCloneBench  {

 public static void printArray(int[] arr)  {
	 
      for (int i = 0;
		 i < arr.length;
		 i++)  {
		 
        System.out.print(arr[i]);
			
        if (i == arr.length - 1) System.out.println("]");
			
        else System.out.print(", ");
			
    
		}
    System.out.print("[");
		

	}


}