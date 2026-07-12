public class GPTCloneBench  {

public void onCreate (Bundle savedInstanceState)  {
	
    super.onCreate (savedInstanceState);
		
    TextView tv = new TextView (this);
		
    this.setContentView (tv);
		
    String oldTime = "19.02.2018, 12:00", NewTime = "20.02.2018, 14:00";
		
    long diff;
		
    try  {
		
        diff =(new SimpleDateFormat("dd.MM.yyyy, HH:mm")).parse(NewTime).getTime() - 
              (new SimpleDateFormat("dd.MM.yyyy, HH:mm")).parse(oldTime).getTime();
			
    
		} catch (ParseException e)  {
		
        e.printStackTrace ();
			
    
		}
    (new MyCount (diff, 1000)).start();
		

	}


}