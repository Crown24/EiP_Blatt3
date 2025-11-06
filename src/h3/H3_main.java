package h3;

public class H3_main {

	public static void main (String[] args)
	{
		
		int max = 100;
		int fix = 35;
		int wartend = 400;
		boolean istVoll = false;
		
		if (((max - fix) > 0) && (wartend > 0))
		{
			if(max > fix + wartend)
			{
				fix = fix + wartend;
				wartend -= wartend;
				
				istVoll = false;
				
			}
			
			else if (max == fix + wartend)
			{
				fix = fix + wartend;
				wartend -= wartend;
				
				istVoll = true;
			}
			
			else	//max < fix + wartend
			{
				wartend = (fix + wartend) - max;
				fix = max;
				
				
				istVoll = true;
			}
			
		}
		
		/*
		System.out.println("Maximale Anzahl an Fixplätzen: " + max);
		System.out.println("Vergebene Fixplätze: "+ fix);
		System.out.println("Anzahl an Wartenden: " + wartend);
		System.out.println("Ob es voll ist: " + istVoll);
		*/
		
		
		
	}
	
}
