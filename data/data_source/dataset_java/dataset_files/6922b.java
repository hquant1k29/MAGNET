public class GPTCloneBench  {

public ResponseEntity<?> match(@PathVariable String matchId, @RequestBody String body, HttpServletRequest request, HttpServletResponse response)  {
	
    try  {
		
        var p = service.getProduct(request.getProductId());
			
        return new ResponseEntity<>(p, HttpStatus.OK);
			
    
		} catch (Exception ex)  {
		
        return ResponseEntity.badRequest().body("Invalid product id");
			
    
		}

	}


}