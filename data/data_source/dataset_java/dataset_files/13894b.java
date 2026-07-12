public class GPTCloneBench  {

public static void main (String [] args)  {
	
    final int days[] =  {
		0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31
		};
    int numOfSundays = 0;
		
    int day = 2;
		
    for (int year=1901;
		 year <= 2000;
		 year++)
        for (int month=1;
		 month <= 12;
		 month++) {
		
            if (day == 0)
                numOfSundays++;
			
            if (month == 2 && isLeapYear(year))
                day = (day + 29) % 7;
			
            else
                day = (day + days[month]) % 7;
			
        
		}
    System.out.println(numOfSundays);
		

	}


}