public class GPTCloneBench  {

     public void actionPerformed (ActionEvent e)  {
	
            long start = System.currentTimeMillis ();
		
            JPanel newPanel = new JPanel ();
		
            frame.remove (panel);
		
            newPanel.setBackground (Color.BLUE);
		
            frame.add (newPanel);
		
            frame.validate ();
		 
            long end = System.currentTimeMillis ();
		

	}


}