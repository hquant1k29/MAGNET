public class GPTCloneBench  {

public static int[] solution(String S, int[] P, int[] Q)  {
	
    int[] arr = new int[S.length()];
		
    for (int i = 0;
		 i < S.length();
		 i++)  {
		
        if (S.charAt(i) == 'A')  {
			
            arr[i] = 1;
				
        
			} else if (S.charAt(i) == 'C')  {
			
            arr[i] = 2;
				
        
			} else if (S.charAt(i) == 'G')  {
			
            arr[i] = 3;
				
        
			} else if (S.charAt(i) == 'T')  {
			
            arr[i] = 4;
				
        
			}
    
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