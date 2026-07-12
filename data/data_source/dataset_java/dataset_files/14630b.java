public class GPTCloneBench  {

 private static int solution(int N)  {
	
    BitSet bs = BitSet.valueOf(new long[] {
		N
		});
		
    int lastSetBit = -1;
		
    int maxGap = 0;
		
    for (int i = bs.nextSetBit(0);
		 i != -1;
		 i = bs.nextSetBit(i+1))  {
		
        if (lastSetBit >= 0)  {
			
            maxGap = Math.max(maxGap, i - lastSetBit - 1);
				
        
			}
        lastSetBit = i;
			
    
		}
    return maxGap;
		

	}


}