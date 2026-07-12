public class GPTCloneBench  {

  public void onCreate (Bundle savedInstanceState)  {
	
    super.onCreate (savedInstanceState);
		
    tv = new TextView (this);
		
    this.setContentView (tv);
		
    SimpleDateFormat formatter = new SimpleDateFormat ("yyyy-MM-dd, HH:mm");
		
    String oldTime = "2018-02-19, 12:00";
		
    String NewTime = "2018-02-20, 14:00";
		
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
    ElapsedTimeCounter timer = new ElapsedTimeCounter (diff, 1000);
		
    timer.start ();
		

	}


}