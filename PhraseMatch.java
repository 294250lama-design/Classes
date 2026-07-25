public class PhraseMatch
{
   private String phrase;

   public PhraseMatch(String p)
   {
      phrase = p;
   }

   public int scorePhrase(String word)
   {
      int length = word.length();
      int count = 0;
      int index = 0;

      while ((index = phrase.indexOf(word, index)) != -1)
      {
         count++;
         index = index + 1;
      }

      return count * length;
   }

   public String betterWord(String x, String y)
   {
      int score1 = scorePhrase(x);
      int score2 = scorePhrase(y);

      if (score1 > score2)
         return x;
      else if (score2 > score1)
         return y;
      else
      {
         if (x.compareTo(y) < 0)
            return x;
         else
            return y;
      }
   }
}
