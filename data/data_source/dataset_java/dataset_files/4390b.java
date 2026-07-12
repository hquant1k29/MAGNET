public class GPTCloneBench  {

  public static int[] solution (String S, int[] P, int[] Q)  {
	
    int[] arr = new int[S.length()];
		
    int counter = 0;
		
    while (counter < S.length())  {
		
      switch (S.charAt(counter))  {
			
        case 'A' :
            arr[counter] = 1;
				
            break;
				
          
        case 'C' :
            arr[counter] = 2;
				
            break;
				
          
        case 'G' :
            arr[counter] = 3;
				
            break;
				
          
        case 'T' :
            arr[counter] = 4;
				
            break;
				
      
			}
      counter++;
			
    
		}
    segmentNode root = buildTree(arr, 0, S.length() - 1);
		
    int[] result = new int[P.length];
		
    for (int i = 0;
		 i < P.length;
		 i++)  {
		
      result[i] = getMin(root, P[i], Q[i]);
			
    
		}
    return result;
		
  
	}


}