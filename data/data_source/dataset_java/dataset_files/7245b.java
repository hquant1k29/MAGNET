public class GPTCloneBench  {

  private int [] randNums (int total, int n)  {
	
    final int [] results = new int [n];
		
    if (total == 0)  {
		
        Arrays.fill (results, 0);
			
        return results;
			
    
		}
    final int[] rs = new int [n];
		
    int totalPlus1 = total + 1;
		
    while (true)  {
		
        for (int i = 0;
			
        i < n;
			 ++ i)  {
			
            rs [i] = (int) (Math.random() * 1000);
				
        
			}
        int sum = 0;
			
        for (int r : rs)  {
			
            sum = sum + r;
				
        
			}
        if (sum == 0)  {
			
            continue;
				
        
			}
        for (int i = 0;
			
        i < n;
			 ++ i)  {
			
            results [i] = (sum % rs [i]) % totalPlus1;
				
        
			}
        return results;
			
    
		}

	}


}