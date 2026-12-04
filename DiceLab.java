public class DiceLab {

	public static void main (String[] args) {
	// Start of B1a
	Die a = new Die();
	Die b = new Die();
	int sum7 = 0;
	for (int i = 0; i < 1000; i++) {
		a.roll();
		b.roll();
		if (a.getValue() + b.getValue() == 7) {
			sum7++;
		}
		}
	double percentage = (double) sum7 / 1000 * 100;
	System.out.println(sum7);
	System.out.println(percentage + "%");
	// Start of B1b
	Die one = new Die();
	Die two = new Die();
	Die three = new Die();
	Die four = new Die();
	Die five = new Die();
	int a2 = 0;
	int b2 = 0;
	int c = 0;
	int d = 0;
	int e = 0;
	int numRolls = 0;
	while (true) {
		one.roll();
		two.roll();
		three.roll();
		four.roll();
		five.roll();
	a2 = one.getValue();
	b2 = two.getValue();
	c = three.getValue();
	d = four.getValue();
	e = five.getValue();
	numRolls++;
	if (a2 == b2 && b2 == c && c == d && d == e) {
		break;
	}
	}
	System.out.println(a2);
	System.out.println(numRolls);
	// Start of B1c
	Die d20 = new Die(20);
	Die oned6 = new Die();
	Die twod6 = new Die();
	int numRolls15 = 0;
	for (int i = 0; i < 10000; i++) {
		d20.roll();
	if (d20.getValue() == 15) {
		numRolls15++;
	}
	}
	System.out.println("Number of rolls to get 15; " + numRolls15);
	int numRolls9 = 0;
	for (int i = 0; i < 10000; i++) {
		oned6.roll();
		twod6.roll();
	if (oned6.getValue() + twod6.getValue() >= 9) {
		numRolls9++;
	}
	}
	System.out.println("Number of rolls to get 9+: " + numRolls9);
	if (numRolls15 > numRolls9) {
	System.out.println("2d6 rolling 9 or more is more likely");
	}
	if (numRolls9 > numRolls15) {
	System.out.println("d20 rolling a 15 is more likely");
	}
}
}

	
	
	
	
	
	
	
	
	
	
