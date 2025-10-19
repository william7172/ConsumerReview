package ConsumerReview;

public class Main {
public static void main(String[] args) { 
	
	
	 //System.out.println(Review.sentimentVal("america"));
	// System.out.println(Review.sentimentVal("china"));
	// System.out.println(Review.sentimentVal("sad"));
//	 
	System.out.println(Review.totalSentiment("foodreview.txt"));
	//System.out.println(Review.totalSentiment("Amazonreview.txt"));
	//System.out.println(Review.totalSentiment("review1.txt"));
	 
	
	
	 System.out.println(Review.starRating("foodreview.txt"));
	// System.out.println(Review.starRating("Amazonreview.txt"));
	 //System.out.println(Review.starRating("review1.txt"));
	 
	 
	
	 System.out.println(Review.strongerReview("foodreview.txt"));
	 
}
}
