package Week_9;
import java.util.Scanner;
import java.io.FileNotFoundException;
import java.io.File;
public class Textual_Analysis_App {
	static Scanner datainput = new Scanner(System.in);
	public static void main(String[] args) throws FileNotFoundException {
		String fileName = "C:\\Users\\Boyum\\Desktop\\Text_File_for_Textual_Analysis_App.txt";
		File textFile = new File(fileName);
		Scanner datainput = new Scanner(textFile);
		String s;
		double letters = 0;
		double words = 0;
		double sentences = 0;

		while (datainput.hasNextLine()) {
			words++;
			s = datainput.nextLine();
			s = s.trim();
			System.out.println(s);
			for (int i=0; i<s.length(); i++) {
				//count the letters
				if ((((int) s.charAt(i) > 64) && ((int) s.charAt(i) < 91)) || (((int) s.charAt(i) > 96) &&((int) s.charAt(i) < 123))) {
					letters++;
				}
				//count the words
				if ((s.charAt(i) == ' ') && (s.charAt(i + 1) != ' ')) {
					words++;
				}
				//count the sentences
				if ((s.charAt(i) == '.') || (s.charAt(i) == '!') || (s.charAt(i) == '?')) {
					sentences++;
				}
			}
		}
		
		//calculate letters per word and words per sentence
		double let_per_word = letters/words;
		double word_per_sen = words/sentences;
		
		System.out.format("Number of letters: %.0f\n", letters);
		System.out.format("Number of words: %.0f\n", words);
		System.out.format("Number of sentences: %.0f\n", sentences);
		System.out.format("Average number of letters per word: %.1f\n", let_per_word);
		System.out.format("Average number of words per sentence: %.1f\n", word_per_sen);		
		datainput.close();
		
	}
}
