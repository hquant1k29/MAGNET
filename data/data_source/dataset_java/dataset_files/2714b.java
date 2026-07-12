public class GPTCloneBench  {

public static boolean isAnagram (String first, String second)  {
	
    String shortenedFirst = first.toLowerCase ();
		
    String shortenedSecond = second.toLowerCase ();
		
    if (shortenedFirst.length () != shortenedSecond.length ())  {
		
        return false;
			
    
		}
    int [] tallies = new int [26];
		
    int difference = 0;
		
    for (int index = 0;
		
    index < shortenedFirst.length ();
		 index ++)  {
		
        int firstPoint = (int) shortenedFirst.charAt (index) - 97;
			
        if (tallies [firstPoint] >= 0)  {
			
            difference ++;
				
        
			} else  {
			
            difference--;
				
        
			}
        tallies [firstPoint] ++;
			
        int secondPoint = (int) shortenedSecond.charAt (index) - 97;
			
        if (tallies [secondPoint] <= 0)  {
			
            difference ++;
				
        
			} else  {
			
            difference--;
				
        
			}
        tallies [secondPoint] --;
			
    
		}
    return difference == 0;
		

	}


}