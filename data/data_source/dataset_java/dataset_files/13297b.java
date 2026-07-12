public class GPTCloneBench  {

//1.
public static int evenDigits (int n)  {
	
    int temp = n;
		
    int evenSum = 0;
		
    while(temp > 0)  {
		
        int remainder = temp % 10;
			
        if((remainder & 1) == 0)  {
			
            evenSum = evenSum*10 + remainder;
				
        
			}
        temp /= 10;
			
    
		}
    return evenSum;
		

	}


}