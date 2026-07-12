public class GPTCloneBench  {

private void translate ()  {
	
    String call = "translate ";
		
    System.out.println (call + "Workbook");
		
    XSSFSheet sheetNew;
		
    HSSFSheet sheetOld;
		
    this.workbookNew.setForceFormulaRecalculation (this.workbookOld.hasForceFormulaRecalculation ());
		
    this.workbookNew.setMissingCellPolicy (this.workbookOld.getMissingCellPolicy ());
		
    for (int i = 0;
		
    i < this.workbookOld.getNumberOfSheets ();
		 i ++)  {
		
        sheetOld = this.workbookOld.getRequestedSheet (i);
			
        sheetNew = this.workbookNew.getNamedSheet (sheetOld.getSheetName ());
			
        System.out.println (call + "Sheet established: " + sheetOld.getSheetName ());
			
        sheetNew = this.workbookNew.makeSheet (sheetOld.getName ());
			
        this.translate (sheetOld, sheetNew);
			
    
		}
    System.out.println (call + "Amount of styles used: " + this.styleMap.count ());
		
    System.out.println (call + "complete");
		

	}


}