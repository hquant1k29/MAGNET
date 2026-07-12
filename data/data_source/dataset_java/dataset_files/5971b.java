public class GPTCloneBench  {

public static int[] solution(String S, int[] P, int[] Q)  {
	
    int[] arr = new int[S.length()];
		
    for (int i = 0;
		 i < S.length();
		 i++)  {
		
        char c = S.charAt(i);
			
        switch (c)  {
			
            case 'A':
                arr[i] = 1;
				
                break;
				
            case 'C':
                arr[i] = 2;
				
                break;
				
            case 'G':
                arr[i] = 3;
				
                break;
				
            case 'T':
                arr[i] = 4;
				
                break;
				
            default:
                break;
				
        
			}
    
		}
    segmentNode root = buildTree(arr, 0, S.length() - 1);
		
    int[] result = new int[P.length];
		
    for (int i = 0;
		 i < P.length;
		 i++)  {
		
        int min = Integer.MAX_VALUE;
			
        for (int j = P[i];
			 j <= Q[i];
			 j++)  {
			
            if (arr[j] < min)  {
				
                min = arr[j];
					
            
				}
        
			}
        result[i] = min;
			
    
		}
    return result;
		

	}


}