package Lab6;
import java.time.*;

public class Lab6Submission {
	public static void main (String[] args) {
		Ar_UList myArUList = new Ar_UList();
		
		LocalDateTime t1 = LocalDateTime.now();
		for (int i = 1; i <= 250000; i++)
			myArUList.putItem(i);
		LocalDateTime t2 = LocalDateTime.now();
		System.out.println("AR_UList putItem Duration: " + Duration.between(t1, t2).toMillis());
		
		LocalDateTime t3 = LocalDateTime.now();
		for (int i = 1; i <= 250000; i++)
			myArUList.getItem(i);
		LocalDateTime t4 = LocalDateTime.now();
		System.out.println("AR_UList getItem Duration: " + Duration.between(t3, t4).toMillis());
		
		LocalDateTime t5 = LocalDateTime.now();
		for (int i = 1; i <= 250000; i++)
			myArUList.getItem(i);
		LocalDateTime t6 = LocalDateTime.now();
		System.out.println("AR_UList getItem Duration: " + Duration.between(t5, t6).toMillis());
		
		LocalDateTime t7 = LocalDateTime.now();
		for (int i = 1; i <= 250000; i++)
			myArUList.getItem(i);
		LocalDateTime t8 = LocalDateTime.now();
		System.out.println("AR_UList getItem Duration: " + Duration.between(t7, t8).toMillis());
	}
}

