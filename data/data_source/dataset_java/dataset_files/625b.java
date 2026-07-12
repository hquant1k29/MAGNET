public class GPTCloneBench  {

public static String sequenceNums (int [] numbers)  {
	
    StringBuilder sbuilder = new StringBuilder ();
		
    int startRange = numbers [0];
		
    int previous = numbers [0];
		
    int current;
		
    int expected = previous + 1;
		
    for (int i = 1;
		
    i < numbers.length;
		 i ++)  {
		
        current = numbers [i];
			
        expected = previous + 1;
			
        if (current != expected || i == (numbers.length - 1))  {
			
            if (current == startRange)  {
				
                sbuilder.append (previous + ",");
					
            
				} else  {
				
                if (startRange != previous)  {
					
                    if (i == numbers.length - 1) sbuilder.append (startRange + "-" + current);
						
                    else sbuilder.append (startRange + "-" + previous + ",");
						
                
					} else  {
					
                    if (i == numbers.length - 1) sbuilder.append (startRange + "," + current);
						
                    else sbuilder.append (startRange + ",");
						
                
					}
            
				}
            startRange = current;
				
        
			}
        previous = current;
			
    
		}
    if (sbuilder.charAt (sbuilder.length () - 1) == ',')  {
		
        sbuilder.deleteCharAt (sbuilder.length () - 1);
			
    
		}
    return sbuilder.toString ();
		

	}


}