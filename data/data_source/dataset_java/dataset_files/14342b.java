public class GPTCloneBench  {

private void transform(HSSFSheet sheetOld, XSSFSheet sheetNew)  {
	
    XSSFRow rowNew;
		
    for (Row row : sheetOld)  {
		
        rowNew = sheetNew.createRow(row.getRowNum());
			
        this.transform((HSSFRow) row, rowNew);
			
    
		}    for (int i = 0;
		 i < this.lastColumn;
		 i++)  {
		
        int width = sheetOld.getColumnWidth(i);
			
        boolean isHidden = sheetOld.isColumnHidden(i);
			
        sheetNew.setColumnWidth(i, width);
			
        sheetNew.setColumnHidden(i, isHidden);
			
    
		}    int numRegions = sheetOld.getNumMergedRegions();
		
    for (int i = 0;
		 i < numRegions;
		 i++)  {
		
        CellRangeAddress merged = sheetOld.getMergedRegion(i);
			
        sheetNew.addMergedRegion(new CellRangeAddress(merged.getFirstRow(), 
                                                      merged.getLastRow(), 
                                                      merged.getFirstColumn(), 
                                                      merged.getLastColumn()));
			
    
		}

	}


}