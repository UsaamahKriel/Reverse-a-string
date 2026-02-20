public class main{
  public static String Reverse(String word){
         char[] orginalWord = word.toCharArray();
         char[] tempClone = orginalWord.clone();
         for (int i = 0; i < orginalWord.length; i++){
            tempClone[i] = orginalWord[orginalWord.length-i-1];
         }
         return new String(tempClone);
      }
}
