public class GPTCloneBench  {

  public void actionPerformed (ActionEvent e)  {
	if (w.hasNext())  {
		
        String name = w.next().getName();
			
        _textField.setText("Name: " + name);
			
    
		} else  {
		
        timer.stop();
			
        _textField.setText("No more names");
			
    
		}

	}


}