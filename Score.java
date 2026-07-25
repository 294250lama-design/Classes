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

/* 
-------EXPLANATION-------- 

This Java class controls the process of playing a word matching game, which involves scoring and comparison of two different guesses against a secret word.
A score for a guess is determined by counting the number of occurrences of that guess within the secret word, including overlapping occurrences. 
In order to give extra credit to players who guess hard and long words, the score of a guess is multiplied by the square of the length of the guess.
Whenever there is a need to compare two different guesses, the program picks the guess with the highest computed score. 
In case of ties between two different guesses, the decision is made based on their alphabetical order.
*/

