public class GPTCloneBench  {

public void onCreate (Bundle savedInstanceState)  {
	
    super.onCreate (savedInstanceState);
		
    tv = new TextView (this);
		
    this.setContentView (tv);
		
    SimpleDateFormat formatter = new SimpleDateFormat ("dd.MM.yyyy, HH:mm");
		
    String fileTime = "20.03.2018, 16:00";
		
    String sysTime = "20.03.2018, 18:00";
		
    Date fileDate, sysDate;
		
    try  {
		
        fileDate = formatter.parse (fileTime);
			
        sysDate = formatter.parse (sysTime);
			
        fileLong = fileDate.getTime ();
			
        sysLong = sysDate.getTime ();
			
        diff = sysLong - fileLong;
			
    
		} catch (ParseException e)  {
		
        e.printStackTrace ();
			
    
		}
    MyCount counter = new MyCount (diff, 1000);
		
    counter.start ();
		

	}


}