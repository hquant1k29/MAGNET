public class GPTCloneBench  {

public void onCreate (Bundle savedInstanceState)  {
	
    super.onCreate (savedInstanceState);
		
    TextView tv = new TextView(this);
		
    setContentView (tv);
		
    SimpleDateFormat formatter = new SimpleDateFormat ("dd.MM.yyyy, HH:mm");
		
    try  {
		
        long oldLong = formatter.parse ("19.02.2018, 12:00").getTime();
			
        long newLong = formatter.parse ("20.02.2018, 14:00").getTime();
			
        new MyCount (newLong - oldLong, 1000).start ();
			
    
		} catch (ParseException e)  {
		
        e.printStackTrace ();
			
    
		}

	}


}