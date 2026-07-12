public class GPTCloneBench  {

  public void onCreate (Bundle savedInstanceState)  {
	
    super.onCreate (savedInstanceState);
		
    tv = new TextView (this);
		
    this.setContentView (tv);
		
    SimpleDateFormat formatter = new SimpleDateFormat ("MM-dd-yyyy, HH:mm");
		
    String oldTime = "02-19-2018, 12:00";
		
    String NewTime = "02-20-2018, 14:00";
		
    Date oldDate, newDate;
		
    try  {
		
        oldDate = formatter.parse (oldTime);
			
        newDate = formatter.parse (NewTime);
			
        oldLong = oldDate.getTime ();
			
        NewLong = newDate.getTime ();
			
        diff = NewLong - oldLong;
			
    
		} catch (ParseException e)  {
		
        e.printStackTrace ();
			
    
		}
    TimeCounter counter = new TimeCounter (diff, 1000);
		
    counter.start ();
		

	}


}