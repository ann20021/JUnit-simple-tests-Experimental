public class StringUtils {

    //Задание 2
    public boolean isPalindrom(String input){
        if (input == null){
            return false;
        }

        String inputCleaned = input.toLowerCase().replaceAll("[^a-zа-я0-9]", "");

        String inputReversed = new StringBuilder(inputCleaned).reverse().toString();

        return inputCleaned.equals(inputReversed);
    }

    //Задание 3
    public int countVowels(String input){
        if (input == null || input.isBlank()){
            return 0;
        }

        //почему-то по условию задачи "y" согласная
        String vowels = input.replaceAll("[^AaEeIiOoUu]", "");
        return vowels.length();

    }

    //фикс
}
