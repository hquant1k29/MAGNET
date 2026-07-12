public class GPTCloneBench  {

  public static void printArray(int[] arr)  {
	 
      System.out.print("[");
		
      int i;
		
      for (i = 0;
		 i < arr.length-1;
		 i++)  {
		
        System.out.print(arr[i] + ", ");
			
      
		}
      System.out.println(arr[i] + "]");
		

	}


}