public class GPTCloneBench  {

public void onCreate (Bundle savedInstanceState)  {
	
    super.onCreate (savedInstanceState);
		
    this.setContentView (new TextView (this));
		
    String oldTime = "19.02.2018, 12:00";
		
    String NewTime = "20.02.2018, 14:00";
		
    try  {
		
        long diff = (new SimpleDateFormat("dd.MM.yyyy, HH:mm")).parse(NewTime).getTime() - 
                    (new SimpleDateFormat("dd.MM.yyyy, HH:mm")).parse(oldTime).getTime();
			
        new MyCount (diff, 1000).start ();
			
    
		} catch (ParseException e)  {
		
        e.printStackTrace ();
			
    
		}

	}


}