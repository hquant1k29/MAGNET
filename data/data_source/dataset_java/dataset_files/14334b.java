public class GPTCloneBench  {

public static int solution (int X, int [] A)  {
	
    int [] counter = new int [X + 1];
		
    int ans = -1;
		
    int x = 0;
		
    for(int num : A) {
		
        if(counter[num] == 0) {
			
            counter[num]++;
				
            x++;
				
            if(x == X) return ans = num;
				
        
			}
    
		}
    return ans;
		

	}


}