public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	 if (w.hasNext())  {
		
        _textField.setText("Found: " + w.next().getName());
			
    
		} else  {
		
        timer.stop();
			
        _textField.setText("That's all folks!");
			
    
		}

	}


}