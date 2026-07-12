public class GPTCloneBench  {

     public void actionPerformed (ActionEvent e)  {
	
            long start = System.currentTimeMillis ();
		
            frame.remove (panel);
		
            JPanel newPanel = new JPanel ();
		
            frame.add (newPanel);
		
            newPanel.setBackground (Color.BLUE);
		 
            long end = System.currentTimeMillis ();
		
            frame.validate ();
		

	}


}