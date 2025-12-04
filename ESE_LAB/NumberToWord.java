public class NumberToWord {
    private static final String[] units = {
        "", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine",
        "ten", "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen", "eighteen", "nineteen"
    };
    private static final String[] tens = {
        "", "ten", "twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty", "ninety"  
    };

    String inToWord(long num) {
        if (num == 0)
            return "Zero";

        if (num < 20)
            return units[(int)num];

        if (num < 100)
            return tens[(int)num/10] + ((num % 10 != 0) ? " " + units[(int)num%10] : "");

        if (num < 1000)
            return units[(int)num/100] + " Hundred" + ((num % 100 != 0) ? " " + inToWord(num % 100) : "");

        if (num < 100000)
            return inToWord(num/1000) + " Thousand" + ((num % 1000 != 0) ? " " + inToWord(num % 1000) : "");

        if (num < 10000000)
            return inToWord(num/100000) + " Lakh" + ((num % 100000 != 0) ? " " + inToWord(num % 100000) : "");

        if (num < 1000000000)
            return inToWord(num/10000000) + " Crore" + ((num % 10000000 != 0) ? " " + inToWord(num % 10000000) : "");

        return "Number too large";
    }

    public static void main(String[] args) {
        NumberToWord ob = new NumberToWord();
        System.out.println(ob.inToWord(32000));  // Should print "Thirty Two Thousand"
        System.out.println(ob.inToWord(150000)); // Should print "One Lakh Fifty Thousand"
    }
}