public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    pressed = !pressed;
		
    for(JMenuItem item: items) {
		
        String text = item.getText();
			
        item.setText(pressed ? text + " changed" : text.replace(" changed", ""));
			
        item.setSize(new Dimension(pressed ? 70 : 130, 50));
			
        itemPanel.repaint();
			
    
		}

	}


}