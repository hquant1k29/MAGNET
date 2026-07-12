public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    pressed = !pressed;
		
    for (JMenuItem item : items)  {
		
        int size = pressed ? 70 : 130;
			
        String textMod = pressed ? " changed" : "";
			
        item.setText(item.getText() + textMod);
			
        item.setMaximumSize(new Dimension(size, 50));
			
        item.setPreferredSize(new Dimension(size, 50));
			
        item.setMinimumSize(new Dimension(size, 50));
			
    
		}
    itemPanel.doLayout();
		

	}


}