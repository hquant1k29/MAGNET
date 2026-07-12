public class GPTCloneBench  {

public int[] solution(String S, int[] P, int[] Q)  {
	
    // store the answer
    int[] result = new int[P.length];
		
    // create a map to mapping the symbols and its corresponding integer
    Map<Character, Integer> factorsMap = new HashMap<>();
		
    factorsMap.put('A', 1);
		
    factorsMap.put('C', 2);
		
    factorsMap.put('G', 3);
		
    factorsMap.put('T', 4);
		
    // create a 2D array to store the symbol's number at certain index
    int[][] factor = new int[S.length()][4];
		
    // [0]: A, [1]: C, [2]: G, [3]: T
    int[] factorSum =  {
		0, 0, 0, 0
		};
    // calculation
    for (int i = 0;
		 i < S.length();
		 i++)  {
		
        if (S.charAt(i) == 'A')  {
			
            factorSum[0]++;
				
        
			} else if (S.charAt(i) == 'C')  {
			
            factorSum[1]++;
				
        
			}
        else if (S.charAt(i) == 'G')  {
			
            factorSum[2]++;
				
        
			}
        else  {
			
            factorSum[3]++;
				
        
			}
        factor[i][0] = factorSum[0];
			
        factor[i][1] = factorSum[1];
			
        factor[i][2] = factorSum[2];
			
        factor[i][3] = factorSum[3];
			
    
		}
 
    // look for the value needed inside the map
    for (int k = 0;
		 k < P.length;
		 k++)  {
		
        // calculate the range
        int start = P[k];
			
        int end = Q[k];
			
        int min = 4;
			
        if (start == 0)  {
			
            if (factor[end][0] > 0)  {
				
                min = factorsMap.get('A');
					
            
				} else if (factor[end][1] > 0)  {
				
                min = factorsMap.get('C');
					
            
				} else if (factor[end][2] > 0)  {
				
                min = factorsMap.get('G');
					
            
				} else  {
				
                min = factorsMap.get('T');
					
            
				}
            result[k] = min;
				
        
			}
        else  {
			
            for (int i = 0;
				 i < 4;
				 i++)  {
				
                // check the number of character at last index >= number at start index
                if (factor[end][i] >= factor[start][i])  {
					
                    min = factorsMap.get(Character.forDigit(i+1, 10));
						
                    break;
						
                
					}
            
				}
            result[k] = min;
				
        
			}
 
    
		}
    return result;
		

	}


}