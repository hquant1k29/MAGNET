public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    pressed = ! pressed;
		
    if (pressed)  {
		
        for (JMenuItem item : items)  {
			
            item.setText (item.getText () + " changed");
				
            item.setMaximumSize (new Dimension (85, 75));
				
            item.setPreferredSize (new Dimension (85, 75));
				
            item.setMinimumSize (new Dimension (85, 75));
				
            itemPanel.validate ();
				
        
			}
    
		} else  {
		
        for (JMenuItem item : items)  {
			
            item.setText (item.getText ().substring (0, item.getText ().length () - 8));
				
            item.setMaximumSize (new Dimension (140, 75));
				
            item.setPreferredSize (new Dimension (140, 75));
				
            item.setMinimumSize (new Dimension (140, 75));
				
            itemPanel.validate ();
				
        
			}
    
		}

	}


}