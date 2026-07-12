public class GPTCloneBench  {

 static void investigate (ParameterizedType p, Type...typeArgs)  {
	 
    Class < ? > c = (Class < ? >) p.getRawType ();
		 
    StringBuilder b = new StringBuilder (c.getName ());
		 
    b.append ('<');
		 
    Type [] localArgs = p.getActualTypeArguments ();
		 
    int i = 0, nextTypeArg = 0;
		 
    for (Type local : localArgs)  {
		 
        if (local instanceof ParameterizedType)  {
			 
            ParameterizedType localP = (ParameterizedType) local;
				 
            b.append (localP.getRawType ()).append ('<');
				 
            if (typeArgs != null && typeArgs.length > 0 && nextTypeArg < typeArgs.length )  {
				 
                b.append (typeArgs [nextTypeArg ++]);
					 
            
				} else  {
				 
                b.append (local.toString ());
					 
            
				}
            b.append ('>');
				 
        
			} else if (local instanceof TypeVariable)  {
			 
            localArgs [nextTypeArg] = typeArgs [nextTypeArg];
				 
            b.append (localArgs [nextTypeArg]);
				 
            nextTypeArg ++;
				 
        
			} else  {
			 
            b.append (local.toString ());
				 
        
			}
        b.append (", ");
			 
        i ++;
			 
    
		} 
    if (typeArgs != null && typeArgs.length > 0)  {
		 
        b.delete (b.length () - 2, b.length ());
			 
    
		} 
    b.append ('>');
		 
    System.out.println (b);
		 
    investigate (c, localArgs);
		 

	}


}