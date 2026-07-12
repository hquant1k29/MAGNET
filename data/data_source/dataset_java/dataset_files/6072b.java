public class GPTCloneBench  {

private void sort (int [] input, int startIndx, int endIndx)  {
	
    int endIndexOrig = endIndx;
		
    int startIndexOrig = startIndx;
		
    if (startIndx >= endIndx) return;
		
    int pivotVal = input [endIndx];
		
    while (startIndx < endIndx)  {
		
        while (input [startIndx] < pivotVal) startIndx ++;
			
        while (input [endIndx] > pivotVal) endIndx --;
			
        if (startIndx < endIndx)  {
			
            int tmp = input [startIndx];
				
            input [startIndx] = input [endIndx];
				
            input [endIndx] = tmp;
				
            startIndx ++;
				
            endIndx --;
				
        
			}
    
		}
    if (startIndx > startIndexOrig)  {
		
        sort (input, startIndexOrig, startIndx - 1);
			
    
		} 
    if (endIndx < endIndexOrig)  {
		
        sort (input, endIndx + 1, endIndexOrig);
			
    
		}
    

	}


}