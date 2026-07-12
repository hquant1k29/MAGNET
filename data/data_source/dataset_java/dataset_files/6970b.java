public class GPTCloneBench  {

 public void actionPerformed (ActionEvent ae)  {
	
            if (count < charsTiming.size ())  {
		
                highlightNextWord ();
			
                Timer t = (Timer)ae.getSource ();
			
                t.setDelay(charsTiming.get(count));
			
                t.restart();
			
            
		} else  {
		
                reset ();
			
                t.stop ();
			
            
		}
            count ++;
		

	}


}