public class GPTCloneBench  {

public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column)  {
	
  super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
		
  setToolTipText("You're looking at Row " + row + " and Column " + column + ".");
		
  return this;
		

	}


}