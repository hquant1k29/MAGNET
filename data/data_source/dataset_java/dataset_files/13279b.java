public class GPTCloneBench  {

public void onCreate (Bundle savedInstanceState)  {
	
    super.onCreate (savedInstanceState);
		
    TextView tv = new TextView (this);
		
    setContentView (tv);
		
    String oldTime = "19.02.2018, 12:00";
		
    String NewTime = "20.02.2018, 14:00";
		
    long oldDate, newDate;
		
    try  {
		
        oldDate = (new SimpleDateFormat ("dd.MM.yyyy, HH:mm")).parse (oldTime).getTime ();
			
        newDate = (new SimpleDateFormat ("dd.MM.yyyy, HH:mm")).parse (NewTime).getTime ();
			
        new MyCount (newDate - oldDate, 1000).start ();
			
    
		} catch (ParseException e)  {
		
        e.printStackTrace ();
			
    
		}

	}


}