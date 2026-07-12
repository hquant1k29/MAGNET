public class GPTCloneBench  {

            
      public void actionPerformed (ActionEvent e)  {
	
            frame.remove (panel);
		
            frame.setVisible (false);
		
            JPanel newPanel = new JPanel ();
		
            newPanel.setBackground (Color.BLUE);
		
            frame.add (newPanel);
		
            frame.setVisible (true);
		
            long start = System.currentTimeMillis ();
		
            frame.validate ();
		
            long end = System.currentTimeMillis ();
		

	}


}