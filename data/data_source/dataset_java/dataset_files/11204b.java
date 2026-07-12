public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    pressed = !pressed;
		
    int size = pressed ? 70 : 130;
		
    String textMod = pressed ? " changed" : "";
		
    for (JMenuItem item: items)  {
		
        item.setText(item.getText() + textMod);
			
        item.setSize(new Dimension(size, 50));
			
        itemPanel.doLayout();
			
    
		}

	}


}