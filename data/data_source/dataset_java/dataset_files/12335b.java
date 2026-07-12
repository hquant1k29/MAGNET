public class GPTCloneBench  {

public void show (String columnName)  {
	
    Object o = hiddenColumns.remove (columnName);
		
    tcm.addColumn((TableColumn) o);
		
    int column = ((Integer) hiddenColumns.remove (":" + columnName)).intValue ();
		
    int lastColumn = tcm.getColumnCount() - 1;
		
    tcm.moveColumn(lastColumn > column ? lastColumn : column, lastColumn < column ? lastColumn : column);
		

	}


}