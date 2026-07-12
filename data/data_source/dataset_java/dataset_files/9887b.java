public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    pressed = ! pressed;
		
    for (JMenuItem item : items)  {
		
        if (pressed)  {
			
            item.setText (item.getText () + " changed");
				
            item.setDimension (70,50);
				
        
			} else  {
			
            item.setText (item.getText ().substring (0, item.getText ().length () - 8));
				
            item.setDimension (130,50);
				
        
			}
        itemPanel.invalidate ();
			
    
		}       

	}


}