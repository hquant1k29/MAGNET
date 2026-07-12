public class GPTCloneBench  {

 private void transform (XSSFWorkbook workbookOld, HSSFWorkbook workbookNew, XSSFRow rowOld, HSSFRow rowNew)  {
	int lastCol = 0;
		 
    rowNew.setHeight (rowOld.getHeight ());
		 
    for (Cell cell : rowOld)  {
		
        HSSFCell cellNew = rowNew.createCell (cell.getColumnIndex (), cell.getCellType ());
			
        if (cellNew != null)
            this.transform (workbookOld, workbookNew, (XSSFCell) cell, cellNew);
			 
        if (lastCol < cell.getColumnIndex ()) 
            lastCol = cell.getColumnIndex ();
			 
    
		}
    this.lastColumn = Math.max (this.lastColumn, lastCol);
		

	}


}