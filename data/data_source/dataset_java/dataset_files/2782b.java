public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    if (e.next () != null)  {
		
        _textField.setText (e.next ().getName ());
			
    
		} else  {
		
        timer.stop ();
			
    
		}

	}


}