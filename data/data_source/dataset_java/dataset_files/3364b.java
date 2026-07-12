public class GPTCloneBench  {

 private void mutate()  {
	
    String call = "Mutate ";
		
    System.out.println(call + "Workbook");
		
    XSSFSheet sheetNew;
		
    HSSFSheet sheetOld;
		
    this.workbookNew.setForceFormulaRecalculation(this.workbookOld.getForceFormulaRecalculation());
		
    this.workbookNew.setMissingCellPolicy(this.workbookOld.getMissingCellPolicy());
		
    for(int i = 0;
		 i < this.workbookOld.getNumberOfSheets();
		 i++)  {
		
        sheetOld = this.workbookOld.getSheetAt(i);
			
        sheetNew = this.workbookNew.getSheet(sheetOld.getSheetName());
			
        System.out.println(call + "Sheet created: " + sheetOld.getSheetName());
			
        sheetNew = this.workbookNew.duplicateSheet(sheetOld.getSheetName());
			
        this.transform(sheetOld, sheetNew);
			
    
		}
    System.out.println(call + "Number of styles used: " + this.styleMap.size());
		
    System.out.println(call + "Task accomplished");
		

	}


}