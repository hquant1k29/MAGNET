public class GPTCloneBench  {

public void onCreate (Bundle anotherSavedInstanceState)  {
	
    super.onCreate (anotherSavedInstanceState);
		
    controlText = new TextView (this);
		
    this.setContentView (controlText);
		
    SimpleDateFormat form = new SimpleDateFormat ("dd.MM.yyyy, HH:mm");
		
    String firstTime = "19.02.2018, 12:00";
		
    String newTime = "20.02.2018, 14:00";
		
    Date oldTime, newerTime;
		
    try  {
		
        oldTime = form.parse (firstTime);
			
        newerTime = form.parse (newTime);
			
        oldTimeLong = oldTime.getTime ();
			
        newTimeLong = newerTime.getTime ();
			
        difference = newTimeLong - oldTimeLong;
			
    
		} catch (ParseException e)  {
		
        e.printStackTrace ();
			
    
		}
    MyTimeCounter timeCounter = new MyTimeCounter (difference, 1000);
		
    timeCounter.start ();
		

	}


}