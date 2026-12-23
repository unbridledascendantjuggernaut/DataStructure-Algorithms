// Recursion on the way up
// it always not let be a return statement. Why, what's the diff. btw is taking return satement or not taking!
// why and will it taking a space if a return statement using a arraylist, int, char, and many like stringbuilder etc why!

// 1.) without takening a return statement.
// 2.) base condition agar hamari length == 0 hogi, then print karega asf
// 3.) first take a firstChar from a given String from inp.
// 4.) then create a substring from idx = 1.
// 5.) it will call a two functions again and again for 2 condn:
// a.) for Yes
// b.) for No

class Main {

  // Print all subsequences of a string - Q.142
  public static void printSubSequence(String str, String asf) { // asf -> answer so far

    // base condition:
    if (str.length() == 0) {
      System.out.print(asf + ", "); // if str ki length empty, then print asf(path so far)
      return;
    }

    // example : "abc"
    char firstChar = str.charAt(0); // first char -> 'a'
    String smallerString = str.substring(1); // smaller string -> "bc"

    printSubSequence(smallerString, asf + firstChar); // firstChar said: yes
    printSubSequence(smallerString, asf); // firstChar said: no

  }

  public static void main(String[] args) {

    printSubSequence("abc",""); // call a function
  }
}