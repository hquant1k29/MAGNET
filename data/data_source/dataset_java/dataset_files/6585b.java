public class GPTCloneBench  {

 private void transform (HSSFWorkbook workbookOld, XSSFWorkbook workbookNew, HSSFRow rowOld, XSSFRow rowNew)  {
	XSSFCell cellNew;
		
    rowNew.setHeight(rowOld.getHeight());
		
    while (rowOld.getFirstCellNum() < rowOld.getLastCellNum())  {
		
        XSSFCell oldCell = rowOld.getCell(rowOld.getFirstCellNum());
			
        cellNew = rowNew.createCell(oldCell.getColumnIndex(), oldCell.getCellType());
			
        this.transform(workbookOld, workbookNew, (HSSFCell) oldCell, cellNew);
			
    
		}
    this.lastColumn = Math.max(this.lastColumn, rowOld.getLastCellNum());
		

	}


}