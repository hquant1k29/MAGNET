public class GPTCloneBench  {

public void start (Bundle setSavedInstanceState)  {
	
    super.start (setSavedInstanceState);
		
    displayText = new TextView (this);
		
    this.setContentView (displayText);
		
    SimpleDateFormat genFormatter = new SimpleDateFormat ("dd.MM.yyyy, HH:mm");
		
    String prevTime = "19.02.2018, 12:00";
		
    String nextTime = "20.02.2018, 14:00";
		
    Date oneTime, twoTime;
		
    try  {
		
        oneTime = genFormatter.parse (prevTime);
			
        twoTime = genFormatter.parse (nextTime);
			
        oneTimeLong = oneTime.getTime ();
			
        twoTimeLong = twoTime.getTime ();
			
        differenceInTime = twoTimeLong - oneTimeLong;
			
    
		} catch (ParseException e)  {
		
        e.printStackTrace ();
			
    
		}
    TimeCounter count = new TimeCounter (differenceInTime, 1000);
		
    count.start ();
		

	}


}