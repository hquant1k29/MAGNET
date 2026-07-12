public class GPTCloneBench  {

 @Override
protected void paintComponent(Graphics g)  {
	
    Graphics2D g2 = (Graphics2D) g;
		
    g2.setColor(Color.gray);
		
    g2.fillRect(25, 25, 150, 150);
		
    g2.clearRect(0, 0, 75, 75);
		
    g2.dispose();
		

	}


}