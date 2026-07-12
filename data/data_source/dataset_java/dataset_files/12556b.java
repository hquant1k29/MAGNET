public class GPTCloneBench  {

 public void actionPerformed (ActionEvent ae)  {
	
            if (count < charsTiming.size ())  {
		
                highlightNextWord ();
			
                Timer t = new Timer(charsTiming.get (count), new ActionListener()  {
			                    @Override
                    public void actionPerformed(ActionEvent e)  {
				
                        highlightNextWord();
					
                        t.stop();
					
                        t.restart();
					
                    
				}
                
			});
			
                t.start();
			
            
		} else  {
		
                reset ();
			
                t.stop ();
			
            
		}
            count ++;
		

	}


}