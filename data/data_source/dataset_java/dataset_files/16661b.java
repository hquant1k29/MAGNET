public class GPTCloneBench  {

 
public void actionPerformed (ActionEvent e)  {
	
    pressed = !pressed;
		
    int size = pressed ? 70 : 130;
		
    String textMod = pressed ? " changed" : "";
		
    for (JMenuItem item: items)  {
		
        item.setText(item.getText() + textMod);
			
        item.setMaximumSize(new Dimension(size, 40));
			
        item.setPreferredSize(new Dimension(size, 40));
			
        item.setMinimumSize(new Dimension(size, 40));
			
        itemPanel.revalidate();
			
    
		}        

	}


}