package h1;

import java.security.AlgorithmConstraints;

public class H1_main {

	public static void main(String [] args)
	{
		
		double guthaben = 1500;
		double monEingang = 800;
		int rating = 26;
		boolean warnhinweis = true;
		boolean negativ	= false;
		
		double betragGuthaben; //für den Betrag von Guthaben
		
		if (guthaben < 0)
		{
			negativ = true;
		}
		
		else 
		{
			negativ = false;
		}
		
		
		
		if (guthaben > 0)
		{
			rating += 3;
		}
		
		else if (guthaben == 0)
		{
			rating += 2;
		}
		
		
		else 
		{
			betragGuthaben = -guthaben;			//Betrag von negativem Guthaben
			
			if (monEingang >= betragGuthaben)
			{
				rating += 1;
			}
			
			else
			{
				rating -= 1;
			}
					
		}
		
		if ((guthaben < 0) && (monEingang < -guthaben) && (rating < 0))
		{
			warnhinweis = true;				
		}
		else 
		{
			warnhinweis = false;
		}
		
		
		//System.out.println("Warnhinweis: " + warnhinweis);
		//System.out.println("Rating: " + rating);
		
		
		
		
		
	}
	
}
