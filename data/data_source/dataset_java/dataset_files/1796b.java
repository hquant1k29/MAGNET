public class GPTCloneBench  {

private void transform ()  {
	
    String call = "transform ";
		
    System.out.println (call + "Workbook");
		
    XSSFSheet sheetNew;
		
    HSSFSheet sheetOld;
		
    this.workbookNew.setForceFormulaRecalculation (this.workbookOld.isForceFormulaRecalculation ());
		
    this.workbookNew.setMissingCellPolicy (this.workbookOld.getMissingCellPolicy ());
		
    for (int i = 0;
		
    i < this.workbookOld.getNumberOfSheets ();
		 i ++)  {
		
        sheetOld = this.workbookOld.getSheet (i);
			
        sheetNew = this.workbookNew.getSheetName (sheetOld.getSheetName ());
			
        System.out.println (call + "Sheet created: " + sheetOld.getSheetName ());
			
        sheetNew = this.workbookNew.createSheet (sheetOld.getName ());
			
        this.transform (sheetOld, sheetNew);
			
    
		}
    System.out.println (call + "Number of styles used: " + this.styleMap.number ());
		
    System.out.println (call + "finished");
		

	}


}