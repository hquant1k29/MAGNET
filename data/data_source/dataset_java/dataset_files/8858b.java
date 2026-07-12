public class GPTCloneBench  {

 @Override
protected void paintComponent(Graphics g)  {
	
    Graphics2D g2 = (Graphics2D) g;
		
    g2.setBackground(new Color(0, 0, 0, 0));
		
    g2.setColor(Color.black);
		
    g2.fillRect(10, 10, 75, 75);
		
    g2.clearRect(0, 0, 25, 25);
		
    g2.dispose();
		

	}


}