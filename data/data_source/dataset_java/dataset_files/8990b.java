public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	 if (w.hasNext())  {
		
        String name = w.next().getName();
			
        _textField.setText("The next name is " + name);
			
    
		} else  {
		
        timer.stop();
			
        _textField.setText("End of list");
			
    
		}

	}


}