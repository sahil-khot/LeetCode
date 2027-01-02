class Solution {
    public int secondHighest(String s) {
        int largest = Integer.MIN_VALUE;
        int secLargest = Integer.MIN_VALUE;

        for(char ch : s.toCharArray()) {
            if(Character.isDigit(ch)) {
                int num = ch - '0';
                if(num > largest) {
                    secLargest = largest;
                    largest = num;
                }
                if(num > secLargest && num != largest) {
                    secLargest = num;
                }
            } 
        }
        return (secLargest == Integer.MIN_VALUE) ? -1 : secLargest;
    }
}