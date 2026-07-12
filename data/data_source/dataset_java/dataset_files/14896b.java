public class GPTCloneBench  {

  public static void printArray(int[] arr)  {
	
      System.out.print("[");
		
      for (int i = 0;
		 i < arr.length;
		 i++) 
        System.out.print((i == arr.length - 1) ? arr[i] : arr[i] + ", ");
		
      System.out.println("]");
		

	}


}