public class WordMatch{  
   private String secret;
   public WordMatch(String s)
   {
      secret=s;
   }
   public int scoreGuess(String guess)
   {     
	   int length = guess.length();
	   int count =0;
	   int index=0;
	   while ((index = secret.indexOf(guess, index)) != -1) 
	   {	 
		   count++; 
		   index = index + 1; 
	   }
		return count*length*length;
   }
   public String findBetterGuess(String a,String b)
   {
	   int Guess1=scoreGuess(a);
	   int Guess2=scoreGuess(b);
	   if(Guess1<Guess2)
		   return b;
      else if(Guess2<Guess1)
		   return a;
      else{
         if(a.compareTo(b)>0)
            return a;
         else
            return b;
          }
   }
   
}



