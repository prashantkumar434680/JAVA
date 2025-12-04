class NumberToWords {
    private static final String[] units = {
        "", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine",
        "ten", "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen", "eighteen", "nineteen"
    };
    private static final String[] tens = {
        "", "", "twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty", "ninety"
    };
    
	String intToWord(long num){
		if(num == 0)
			return "Zero";
		if(num < 20)
			return units[(int)num];
		if(num < 100)
			return tens[(int)num/10] + " " + units[(int)num%10];
		if(num < 1000)
			return units[(int)num/100] + " " + "Hundred" + " " +  tens[((int)num/10)%10] + " " + units[(int)num%10];
		if(num < 100000)
			return intToWord((int)num/1000) + " " + "thousend" + " " +  intToWord((int)num%1000);
		if(num < 100000)
			return intToWord((int)num/100000) + " " + "Lakh" + " " +  intToWord((int)num%100000);
		if(num < 1000000000)
			return intToWord((int)num/1000000) + " " + "million" + " " +  intToWord((int)num%1000000);
		if(num < 1000000000000l)
			return intToWord(num/1000000000l) + " " + "billion" + " " +  intToWord(num%10000000000l);
		if(num < 10000000000000l)
			return intToWord(num/10000000000l) + " " + "trillion" + " " +  intToWord(num%10000000000l);
		return "Invalid number";
	}
	
    public static void main(String args[]) {
        NumberToWords ob = new NumberToWords();
		System.out.println(ob.intToWord(32432));
    }
}