public class GPTCloneBench  {

public void onCreate (Bundle savedInstanceState)  {
	
    super.onCreate (savedInstanceState);
		
    tv = new TextView (this);
		
    this.setContentView (tv);
		
    SimpleDateFormat formatter = new SimpleDateFormat ("dd.MM.yyyy, HH:mm");
		
    String startTime = "21.04.2018, 10:00";
		
    String endTime = "21.04.2018, 12:00";
		
    Date startDate, endDate;
		
    try  {
		
        startDate = formatter.parse (startTime);
			
        endDate = formatter.parse (endTime);
			
        startLong = startDate.getTime ();
			
        endLong = endDate.getTime ();
			
        diff = endLong - startLong;
			
    
		} catch (ParseException e)  {
		
        e.printStackTrace ();
			
    
		}
    MyCount counter = new MyCount (diff, 1000);
		
    counter.start ();
		

	}


}