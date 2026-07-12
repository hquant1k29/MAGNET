public class GPTCloneBench  {

private void transfer (XSSFWorkbook workbookOld, HSSFWorkbook workbookNew, XSSFRow rowOld, HSSFRow rowNew)  {
	
    HSSFCell cellNew;
		
    rowNew.setHeight (rowOld.getHeight ());
		
    for (Cell cell : rowOld)  {
		
        cellNew = rowNew.createCell (cell.getColumnIndex (), cell.getCellType ());
			
        if (cellNew != null) this.copy (workbookOld, workbookNew, (XSSFCell) cell, cellNew);
			
    
		}
    this.lastColumn = Math.max (this.lastColumn, rowOld.getLastCellNum ());
		

	}


}