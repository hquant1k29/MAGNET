public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    pressed = ! pressed;
		
    if (pressed)  {
		
        for (JMenuItem item : items)  {
			
            item.setText (item.getText () + " changed");
				
            item.setMaximumSize (new Dimension (80, 70));
				
            item.setPreferredSize (new Dimension (80, 70));
				
            item.setMinimumSize (new Dimension (80, 70));
				
            itemPanel.repaint ();
				
        
			}
    
		} else  {
		
        for (JMenuItem item : items)  {
			
            item.setText (item.getText ().substring (0, item.getText ().length () - 8));
				
            item.setMaximumSize (new Dimension (135, 70));
				
            item.setPreferredSize (new Dimension (135, 70));
				
            item.setMinimumSize (new Dimension (135, 70));
				
            itemPanel.repaint ();
				
        
			}
    
		}

	}


}