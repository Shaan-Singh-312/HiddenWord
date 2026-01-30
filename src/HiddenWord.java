public class HiddenWord{

    private final String word;

    public HiddenWord(String str){

        word = str;

    }

    public String getHint(String guess){

        String hint = "";

        for (int i = 0; i < word.length(); i++){
            int location = word.indexOf(guess.substring(i,i+1));
            if (location > -1){
                if (guess.substring(i,i+1).equals(word.substring(i,i+1))) {

                    hint += guess.substring(i,i+1);
                }else {
                    hint += "+";
                }

            }else {
                hint += "*";
            }
        }
        return hint;
    }

}
