public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    if (w.hasNext ())  {
		
        Person p = w.next ();
			
        _textField.setText (p.getName ());
			
    
		} else  {
		
        timer.stop ();
			
    
		}

	}


}