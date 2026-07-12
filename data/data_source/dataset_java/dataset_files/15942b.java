public class GPTCloneBench  {

private void transform(HSSFWorkbook workbookOld, XSSFWorkbook workbookNew, HSSFRow rowOld, XSSFRow rowNew)  {
	
    rowNew.setHeight(rowOld.getHeight());
		
    short lastColumn = rowOld.getLastCellNum();
		
    for (short colIx = 0;
		 colIx < lastColumn;
		 colIx++)  {
		
        XSSFCell cellNew = rowNew.createCell(colIx, rowOld.getCell(colIx).getCellType());
			
        this.transform(workbookOld, workbookNew, rowOld.getCell(colIx), cellNew);
			
    
		}
    this.lastColumn = Math.max(this.lastColumn, lastColumn);
		

	}


}