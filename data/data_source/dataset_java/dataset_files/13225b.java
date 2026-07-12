public class GPTCloneBench  {

  public static void printArray(int[] arr)  {
	 
      String output = "[";
		 
      for (int i = 0;
		 i < arr.length;
		 i++)  {
		 
        output += arr[i];
			 
        if (i == arr.length - 1) output += "]";
			 
        else output += ",";
			 
      
		}
      System.out.println(output);
		 

	}


}