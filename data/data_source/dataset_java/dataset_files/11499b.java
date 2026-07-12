public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    pressed = !pressed;
		
    items.forEach(item ->  {
		
        String newText = pressed ? " changed" : "";
			
        int newSize = pressed ? 70 : 130;
			
        item.setText(item.getText() + newText);
			
        item.setBounds(new Rectangle(new Dimension(newSize, 50)));
			
    
		});
		
    itemPanel.revalidate();
		

	}

}