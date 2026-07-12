public class GPTCloneBench  {

 public void actionPerformed (ActionEvent ae)  {
	
            if (count < charsTiming.size ())  {
		
                highlightNextWord ();
			
                ScheduledExecutorService ses = Executors.newScheduledThreadPool(1);
			
                ses.schedule(new Runnable() {
			
                    @Override
                    public void run() {
				
                        highlightNextWord();
					
                    
				}
                
			}, charsTiming);
			
            
		} else  {
		
                reset ();
			
                ses.shutdown ();
			
            
		}
            count ++;
		

	}


}