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

  // Print all keypad combinations - Q.143

  // keys logic 4 -> use:
  static String[] keys = { ";#,", "abc", "def", "ghi", "jkl", "mno", "pqr", "stu", "vwx", "yz" };

  public static void printKPC(String str, String asf) { // asf -> ans so far ...,

    // assume string -> "234";

    // 1
    // base condition: ,,,,,,
    if (str.length() == 0) {
      System.out.print(asf + ", ");
      return;
    }

    // 2
    // firstChar: ,,,,,
    char firstChar = str.charAt(0); // char -> '2'

    // 3
    // smaller string: ,,,,,
    String smallerString = str.substring(1); // "34" // first Part from str.

    // 4
    // Due to char = 2, that's why the 2 is an int number already so we have to
    // convert from char to int form by:
    int firstNum = firstChar - '0'; // int of firstNum -> 2, from conversion char to int.

    // 5
    // taking an string of an keys from idx -> 2 saved as firstNum, it's take like:
    String key = keys[firstNum]; // key[firstNum] -> take's as String "def" // sec part from keys.

    // ISME NO KA SCENE NAHI HAIN TOH HAM USE KARENGE CONTINUOUS SIMPLE -> FOR LOOP,
    // not taking a 2 fn:

    // 6
    for (int i = 0; i < key.length(); i++) {
      char keyChar = key.charAt(i); // mistake write (i) instead of 0
      printKPC(smallerString, asf + keyChar);
    }

  }

  // Print all stair paths, 1-2-3 steps allowed at a time - Q.144
  public static void printStairPaths(int num, String psf) { // psf -> path so far

    // 1.) 2 return statement:

    // a.) if it gone to less than 0,no path to take negative steps
    if (num < 0) {
      return;
    }

    // b.) if the number divides one by one then, when num equals to 0, print and
    // return's.
    if (num == 0) {
      System.out.print(psf + ", ");
      return;
    }

    // 2.) According to this we have to braek this in smaller fn's again and again:
    printStairPaths(num - 1, psf + "1");
    printStairPaths(num - 2, psf + "2");
    printStairPaths(num - 3, psf + "3");
  }

  // Print all maze paths if only right and down step allowed - Q.145
  public static void printMazePaths(int sr, int sc, int dr, int dc, String psf) { // psf -> path so far

    // return statement: bc-1:
    if (sr > dr || sc > dc) {
      return;
    }

    // bc-2:
    if (sr == dr && sc == dc) {
      System.out.print(psf + ", ");
    }

    printMazePaths(sr + 1, sc, dr, dc, psf + "h");
    printMazePaths(sr, sc + 1, dr, dc, psf + "v");
  }

  // Print Encodings of a string - Q.147
  public static void printEncodings(String str, String asf){ // asf -> ans so far
    // bc - 1:
    if(str.length() == 0){
      System.out.print(asf + ", ");
      return;
    }


    // we can take one char at a time 
    int firstNum = str.charAt(0) - '0'; // in starting get string firstChar in a int form as before

    if(firstNum == 0){ // no possible solutions
      return;
    }
  }
  public static void main(String[] args) {

    // printSubSequence("abc", ""); // call a function
    // printKPC("234", "");
    // printStairPaths(3,"");
    // printMazePaths(0,0,2,2,"");

  }
}