public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    if (w.hasNext ())  {
		
        Person item = w.next ();
			
        _textField.setText (item.getName ());
			
    
		} else  {
		
        timer.stop ();
			
    
		}

	}


}