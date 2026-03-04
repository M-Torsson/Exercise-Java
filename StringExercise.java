public class StringExercise {

    public static void main(String[] args) {

        // Exercise 1
        String s = "Java";
        System.out.println(s.length());

        // Exercise 2
        String s2 = "Long example sentence";
        System.out.println(s2.charAt(6));

        // Exercise 3
        String s3 = "Even longer example sentence";
        System.out.println(s3.indexOf("o"));

        // Exercise 4
        String s4 = "Ok this is not as long!";
        System.out.println(s4.substring(11,22));

        // Exercise 5
        String s5 = "CAPS EQUALS SCREAMING";
        System.out.println(s5.toLowerCase());
        System.out.println(s5.toUpperCase());

        // Exercise 6
        String s6 = "\tJ\ta\tv\ta\t";
        System.out.println(s6.trim());

        // Exercise 7
        int n = 20;
        String s7 = String.valueOf(n);
        System.out.println(s7 + 20);

        // Exercise 8
        String s8 = "Oil and Water";
        String[] arr = s8.split(" and ");
        System.out.println(arr[0]);
        System.out.println(arr[1]);

        // Exercise 9
        String names = "Carl,Susie,Fredrick,Bob,Erik";
        String[] arr2 = names.split(",");

        for(String name : arr2){
            System.out.println(name);
        }

        // Exercise 10
        String s10 = "ThisShouldBeConverted";
        char[] chars = s10.toCharArray();

        for(char c : chars){
            System.out.println(c);
        }

        // Exercise 11
        char[] word = {'J','a','v','a'};
        String result = new String(word);
        System.out.println(result);

    }
}