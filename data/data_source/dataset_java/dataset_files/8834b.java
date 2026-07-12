public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	
	 int x = (int) (Math.random() * (getWidth() / 4));
		
	 int y = (int) (Math.random() * (getHeight() / 4));
		
	 int width = (int) (Math.random() * (getWidth() / 8));
		
	 int height = (int) (Math.random() * (getHeight() / 8));
		
	 if (x + width > getWidth())  {
		
	     x = getWidth() - width;
			
	 
		}
	 if (y + height > getHeight())  {
		
	     y = getHeight() - height;
			
	 
		}
	 Color c = new Color((int) (Math.random() * 255), (int) (Math.random() * 255), 0);
		
	 lstShapes.add(new MyArc(x, y, width, height, c));
		 
	 repaint();
		

	}


}