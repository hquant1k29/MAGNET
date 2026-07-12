public class GPTCloneBench  {

public void onCreate (Bundle savedInstanceState)  {
	
    super.onCreate (savedInstanceState);
		
    setContentView (new TextView (this));
		
    String oldTime = "19.02.2018, 12:00", NewTime = "20.02.2018, 14:00";
		
    SimpleDateFormat formatter = new SimpleDateFormat ("dd.MM.yyyy, HH:mm");
		
    try  {
		
        long diff = formatter.parse (NewTime).getTime() - formatter.parse (oldTime).getTime();
			
        new MyCount (diff, 1000).start ();
			
    
		} catch (ParseException e)  {
		
        e.printStackTrace ();
			
    
		}

	}


}