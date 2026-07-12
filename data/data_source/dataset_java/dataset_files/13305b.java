public class GPTCloneBench  {

public static void main (String [] args)  {
	
    final int days[] =  {
		0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31
		};
    int numOfSundays = 0;
		 
    int day = 2;
		
    for (int yr=1901;
		 yr <= 2000;
		 yr++)
        for (int mnth=1;
		 mnth <= 12;
		 mnth++) {
		
            if (day == 0)
                numOfSundays++;
			
            if (mnth == 2 && isLeapYear(yr))
                day = (day + 29) % 7;
			
            else
                day = (day + days[mnth]) % 7;
			
        
		}
    System.out.println(numOfSundays);
		

	}


}