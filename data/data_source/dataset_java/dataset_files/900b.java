public class GPTCloneBench  {

 public void actionPerformed (ActionEvent ae)  {
	
            if (count < charsTiming.size ())  {
		
                highlightNextWord ();
			
                ((Timer) ae.getSource ()).setInitialDelay((long)charsTiming.get (count));
			
                ((Timer) ae.getSource ()).start();
			
            
		} else  {
		
                reset ();
			
                ((Timer) ae.getSource ()).stop ();
			
            
		}
            count ++;
		

	}


}