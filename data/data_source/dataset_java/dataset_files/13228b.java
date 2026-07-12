public class GPTCloneBench  {

public void onCreate (Bundle savedInstanceState)  {
	
    super.onCreate (savedInstanceState);
		
    this.setContentView (new TextView(this));
		
    SimpleDateFormat formatter = new SimpleDateFormat ("dd.MM.yyyy, HH:mm");
		
    try  {
		
        Date oldDate = formatter.parse ("19.02.2018, 12:00");
			
        Date  newDate = formatter.parse ("20.02.2018, 14:00");
			
        new MyCount (newDate.getTime() - oldDate.getTime(), 1000).start ();
			
    
		} catch (ParseException e)  {
		
        e.printStackTrace ();
			
    
		}

	}


}