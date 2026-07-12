public class GPTCloneBench  {

public static void main(String[] args)  {
	
    int counter = 0;
		
    for(int year = 1901;
		 year <= 2000;
		 year++)  {
		
        for(int month = 1;
			 month <= 12;
			 month++)  {
			
            if(LocalDate.of(year, month, 1).getDayOfWeek() == DayOfWeek.SUNDAY)  {
				
                counter++;
					
                System.out.println(counter + " " + LocalDate.of(year, month, 1));
					
            
				}
        
			}
    
		}
    System.out.println("Total sunday in XX century: " + counter);
		

	}


}