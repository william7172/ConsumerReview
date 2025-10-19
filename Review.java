package ConsumerReview;
import java.util.Scanner;
import java.io.File;
import java.util.HashMap;
import java.util.ArrayList;
//import java.util.Random;
import java.io.*;

/**
 * Class that contains helper methods for the Review Lab
 **/
public class Review {
  
  private static HashMap<String, Double> sentiment = new HashMap<String, Double>();
  private static ArrayList<String> posAdjectives = new ArrayList<String>();
  private static ArrayList<String> negAdjectives = new ArrayList<String>();
 
  
  private static final String SPACE = " ";
  
  static{
    try {
      Scanner input = new Scanner(new File("cleanSentiment.csv"));
      while(input.hasNextLine()){
        String[] temp = input.nextLine().split(",");
        sentiment.put(temp[0],Double.parseDouble(temp[1]));
        //System.out.println("added "+ temp[0]+", "+temp[1]);
      }
      input.close();
    }
    catch(Exception e){
      System.out.println("Error reading or parsing cleanSentiment.csv");
    }
  
  
  //read in the positive adjectives in postiveAdjectives.txt
     try {
      Scanner input = new Scanner(new File("positiveAdjectives.txt"));
      while(input.hasNextLine()){
        String temp = input.nextLine().trim();
        System.out.println(temp);
        posAdjectives.add(temp);
      }
      input.close();
    }
    catch(Exception e){
      System.out.println("Error reading or parsing postitiveAdjectives.txt\n" + e);
    }   
 
  //read in the negative adjectives in negativeAdjectives.txt
     try {
      Scanner input = new Scanner(new File("negativeAdjectives.txt"));
      while(input.hasNextLine()){
        negAdjectives.add(input.nextLine().trim());
      }
      input.close();
    }
    catch(Exception e){
      System.out.println("Error reading or parsing negativeAdjectives.txt");
    }   
  }
  
  /** 
   * returns a string containing all of the text in fileName (including punctuation), 
   * with words separated by a single space 
   */
  public static String textToString( String fileName )
  {  
    String temp = "";
    try {
      Scanner input = new Scanner(new File(fileName));
      
      //add 'words' in the file to the string, separated by a single space
      while(input.hasNext()){
        temp = temp + input.next() + " ";
      }
      input.close();
      
    }
    catch(Exception e){
      System.out.println("Unable to locate " + fileName);
    }
    //make sure to remove any additional space that may have been added at the end of the string.
    return temp.trim();
  }
  
  /**
   * @returns the sentiment value of word as a number between -1 (very negative) to 1 (very positive sentiment) 
   */
  public static double sentimentVal( String word )
  {
    try
    {
      return sentiment.get(word.toLowerCase());
    }
    catch(Exception e)
    {
      return 0;
    }
  }
  
  /**
   * Returns the ending punctuation of a string, or the empty string if there is none 
   */
  public static String getPunctuation( String word )
  { 
    String punc = "";
    for(int i=word.length()-1; i >= 0; i--){
      if(!Character.isLetterOrDigit(word.charAt(i))){
        punc = punc + word.charAt(i);
      } else {
        return punc;
      }
    }
    return punc;
  }
  
    /**
   * Returns the word after removing any beginning or ending punctuation
   */
  public static String removePunctuation( String word )
  {
    while(word.length() > 0 && !Character.isAlphabetic(word.charAt(0)))
    {
      word = word.substring(1);
    }
    while(word.length() > 0 && !Character.isAlphabetic(word.charAt(word.length()-1)))
    {
      word = word.substring(0, word.length()-1);
    }
    
    return word;
  }
  
  /** 
   * Randomly picks a positive adjective from the positiveAdjectives.txt file and returns it.
   */
  public static String randomPositiveAdj()
  {
    int index = (int)(Math.random() * posAdjectives.size());
    return posAdjectives.get(index);
  }
  
  /** 
   * Randomly picks a negative adjective from the negativeAdjectives.txt file and returns it.
   */
  public static String randomNegativeAdj()
  {
    int index = (int)(Math.random() * negAdjectives.size());
    return negAdjectives.get(index);
  }
  /** 
   * Randomly picks a positive or negative adjective and returns it.
   */
  public static String randomAdjective()
  {
    boolean positive = Math.random() < .5;
    if(positive){
      return randomPositiveAdj();
    } else {
      return randomNegativeAdj();
    }
  }
  
  
  
  public static double totalSentiment(String fileName) {
	  String review = textToString(fileName); //call the textToString method to read the review file

	  double sentiment = 0.0;//set the initial sentiment value as 0.0
	  int initial = 0;//set the initial value as 0
	  for(int end = 0; end < review.length(); end++) {//make the for loop to loop all the word 
		  String Character = review.substring(end,end+1);
		// Check if the character is a space, indicating the end of a word
		  if(Character.equals(" ")) {
		  String word = review.substring(initial,end).toLowerCase();//start index to the current index
		  String removePunc = removePunctuation(word);// remove all the punctuation in the words
		  sentiment += sentimentVal(removePunc);// add each word's sentiment value
		   
		  initial = end+1;// Update the start index to the character after the space
		  
		  }
		  
		  else {
			  
		  }
		  

	  }
	  
	 return sentiment;//print the value
	  
  }

public static int starRating(String fileName) {
	  double sentiments = totalSentiment(fileName);
	  int answer = 0;
	  
	  if(sentiments <= 0.0) {
		 answer = 1;

	  }
	  else if(sentiments > 0.0 && sentiments <=10.0) {
		 answer = 2;
	  }
	  else if(sentiments > 10.0 && sentiments <=15.0) {
		  answer = 3;
	  }
	  else if(sentiments > 15.0 &&sentiments <=30.0) {
		  answer = 4;
	  }
	  else if(sentiments > 30.0) {
		  answer = 5;
	  }
	  return answer; 
  }
public static String fakeReview(String fileName) {
    String annotatedReview = textToString(fileName);  // Read the review text into a single string
    int initial = 0;  //set the initial value as 0
    String fakeReview = "";  // To store the fake review at the end

    // Loop through each character in the review
    for (int end = 0; end < annotatedReview.length(); end++) {
        String character = annotatedReview.substring(end, end + 1);  // Get current character

     // Check if the character is a space, indicating the end of a word
        if (character.equals(" ")) {
            String word = annotatedReview.substring(initial, end).toLowerCase();  //start index to the current index

            // Check if the word starts with '*'
            if (word.substring(0,1).equals("*")) {
            	 // Check if the word starts with '*'
                String adjPunc = word.substring(1);  // word needed to replace with punctuation
                String adj = removePunctuation(adjPunc);  // Remove punctuation from the adjective
                

                // Determine if the adjective is positive or negative
                String replacementword = "";
                if (sentimentVal(adj) > 0) {  // Positive sentiment
                    replacementword = randomPositiveAdj();  // Get a random positive adjective
                } else if (sentimentVal(adj) < 0) {  // Negative sentiment
                    replacementword = randomNegativeAdj();  // Get a random negative adjective
                } else {
                    replacementword = adj;  // If no sentiment value, retain the same adjective
                }
                System.out.println("Replacing: " + adj + " with " + replacementword);// this is the code I use to debug and trying to see if the program actually replace the word, it is really useful

                //add the new word to the original review.
                fakeReview += replacementword + " ";
                
            } else {
                // If the word isn't marked with '*', add it as it is
                fakeReview += word + " ";
            }

            // Update the starting index for the next word
            initial = end + 1;
        }
    }

    return fakeReview;  // Return the fake review
}
public static String strongerReview(String fileName) {
    String annotatedReview = textToString(fileName);  // Read the review text
    int initial = 0;  //set the initial value to 0
    String strongerReview = "";  // To store the stronger fake review
    int starRating = starRating(fileName);  // Get the star rating for the review we wanted.

    // Loop through each character in the review
    for (int end = 0; end < annotatedReview.length(); end++) {
        String character = annotatedReview.substring(end, end + 1);  // Current character

        if (character.equals(" ")) { // Check if the character is a space, indicating the end of a word
            String word = annotatedReview.substring(initial, end).toLowerCase();  //start index to the current index

            if (word.substring(0,1).equals("*")) {  // Check if the word starts with '*''
                String adjPunc = word.substring(1);   // Check if the word starts with '*'
                String adj = removePunctuation(adjPunc);  // Get adjective without punctuation
                String punctuation = getPunctuation(adjPunc);  // Get punctuation

                // the if the sentence rating is over 3 stars, then replace the words to positive words, if the review ratign is less than 3 star, replace the words to negative words.
                String replacementword;
                if (starRating(fileName) >= 3) {
                    replacementword = randomPositiveAdj();  // Make the adjective more positive
                } else if(starRating(fileName) < 3) {
                    replacementword = randomNegativeAdj();  // Make the adjective more negative
                }
                else {
                	replacementword = adj;
                }

                // Add the replacement word 
                strongerReview += replacementword + " ";
            } else {
                // If word is not in the given list, add it as is
                strongerReview += word + " ";
            }

            // Update the start index for the next word
            initial = end + 1;
        }
    }

    return strongerReview;  // Return the stronger fake review
}



}
