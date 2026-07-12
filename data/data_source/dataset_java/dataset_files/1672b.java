public class GPTCloneBench  {

public static boolean isAnagram (String first, String second)  {
	
    String positive = first.toLowerCase ();
		
    String negative = second.toLowerCase ();
		
    if (positive.length () != negative.length ())  {
		
        return false;
			
    
		}
    int [] counters = new int [26];
		
    int change = 0;
		
    for (int index = 0;
		
    index < positive.length ();
		 index ++)  {
		
        int positiveNumber = (int) positive.charAt (index) - 97;
			
        if (counters [positiveNumber] >= 0)  {
			
            change ++;
				
        
			} else  {
			
            change--;
				
        
			}
        counters [positiveNumber] ++;
			
        int negativeNumber = (int) negative.charAt (index) - 97;
			
        if (counters [negativeNumber] <= 0)  {
			
            change ++;
				
        
			} else  {
			
            change--;
				
        
			}
        counters [negativeNumber] --;
			
    
		}
    return change == 0;
		

	}


}