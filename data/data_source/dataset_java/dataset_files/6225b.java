public class GPTCloneBench  {

 public Component getTableCellRendererComponent (JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int col)  {
	 Component c = super.getTableCellRendererComponent (table, value, isSelected, hasFocus, row, col);
		
        if (separatedVariable.equals ("YOUR VALUE TO GREEN"))  {
		
            c.setBackground (Color.GREEN);
			
            c.setForeground (Color.BLACK);
			
        
		} else if (separatedValue.equals ("YOUR VALUE TO YELLOW"))  {
		
            c.setBackground (Color.YELLOW);
			
            c.setForeground (Color.BLACK);
			
        
		} else if (separatedValue.equals ("YOUR VALUE TO RED"))  {
		
            c.setBackground (Color.RED);
			
            c.setForeground (Color.BLACK);
			
        
		}
        return c;
		

	}


}