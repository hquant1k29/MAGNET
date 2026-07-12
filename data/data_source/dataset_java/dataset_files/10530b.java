public class GPTCloneBench  {

 public void actionPerformed(ActionEvent e)  {
	
    Color c = label.getBackground();
		
    label.setBackground(c.equals(FLASH_COLOR) ? null : FLASH_COLOR);
		
    label.setForeground(c.equals(FLASH_COLOR) ? Color.black : Color.white);
		

	}


}