public class GPTCloneBench  {

 public void actionPerformed(ActionEvent e)  {
	
    if (FLASH_COLOR.equals(label.getBackground()))  {
		
        label.setForeground(Color.black);
			
        label.setBackground(null);
			
    
		}
    else  {
		
        label.setForeground(Color.white);
			
        label.setBackground(FLASH_COLOR);
			
    
		}

	}


}