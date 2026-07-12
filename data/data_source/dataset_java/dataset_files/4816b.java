public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	long start = System.currentTimeMillis();
		
   frame.removeAll();
		
   long end = System.currentTimeMillis();
		 
   JPanel newPanel = new JPanel();
		
   newPanel.setBackground(Color.BLUE);
		
   newPanel.setLayout(null);
		
   frame.add(newPanel);
		
   frame.revalidate();
		

	}


}