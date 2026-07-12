public class GPTCloneBench  {

private void transform1()  {
	
    final String call = "transform1 ";
		
    System.out.println(call + "Workbook");
		
    XSSFSheet sheetNew;
		
    HSSFSheet sheetOld;
		
    bool forceCalc = this.workbookOld.getForceFormulaRecalculation();
		
    this.workbookNew.setForceFormulaRecalculation(forceCalc);
		
    CellMissingPolicy missingCellPolicy = this.workbookOld.getMissingCellPolicy();
		
    this.workbookNew.setMissingCellPolicy(missingCellPolicy);
		
    for (int i = 0;
		 i < workbookOld.getNumberOfSheets();
		 i ++)  {
		
        sheetOld = this.workbookOld.getSheetAt(i);
			
        sheetNew = this.workbookNew.createSheet(sheetOld.getSheetName());
			
        this.transform1(sheetOld, sheetNew);
			
    
		}

	}


}