public class GPTCloneBench  {

private void transform (HSSFWorkbook workbookOld, XSSFWorkbook workbookNew, HSSFRow rowOld, XSSFRow rowNew) {
	
    XSSFCell cellNew;
		 
    rowNew.setHeight(rowOld.getHeight());
		
    int oldLastCellNum = rowOld.getLastCellNum();
		
    if (this.lastColumn < oldLastCellNum) this.lastColumn = oldLastCellNum;
		
    for (Cell cell : rowOld)  {
		
        cellNew = rowNew.createCell (cell.getColumnIndex (), cell.getCellType ());
			
        if (cellNew != null) this.transform (workbookOld, workbookNew, (HSSFCell) cell, cellNew);
			
    
		}

	}


}