class Main {

  // Print numbers from n to 1:

  public static void printDecreasing(int num) {

    // base condition:
    if (num == 0) { // step-1
      return;
    }

    // full answer for complete working here
    System.out.println(num); // step-2

    // smaller ans mein braek:
    printDecreasing(num - 1); // step-3
  }

  // Print number's from 1 to N:

  public static void printIncreasing(int num) {

    // base condition:
    if (num == 0) {
      return;
    }

    // small answer:
    printIncreasing(num - 1);

    // full answer:
    System.out.println(num); // for print final 5 in first and complete full recursion step by step in a
                             // continous way.

  }

  // First Print numbers from N to 1, then 1 to N:

  public static void printDecreasingIncreasing(int num) {

    // base condition:
    if (num == 1) {
      System.out.println(num);
      return;
    }

    // full Answer:
    System.out.println(num);

    // smaller Ans:
    printDecreasingIncreasing(num - 1); // faith assumed by default in recursion

    // full answer:
    System.out.println(num);
  }

  // find factorial of a number:

  public static int findFactorial(int num) {

    // base case:

    if (num == 1) {
      return 1;
    }

    // smaller ans:
    int smallerAns = findFactorial(num - 1);

    // full ans:
    int ans = num * smallerAns;

    return ans;
  }

  // Find x raised to power y

  public static int xRaisedY(int x, int y) {

    // base condition:
    if (y == 0)
      return 1;

    // smaller Ans:
    int smallerAns = xRaisedY(x, y - 1);

    // full ans:
    int ans = x * smallerAns;

    return ans;
  }

  // Find x raised power y by optimized:

  public static int xRaisedYOptimized(int x, int y) {

    // base condition:
    if (y == 0) {
      return 1;
    }

    // smaller Ans:
    int smallerAns = xRaisedYOptimized(x, y / 2);

    // full Ans:
    int ans = smallerAns * smallerAns;

    // if y is odd - edge case:
    if (y % 2 != 0) {
      ans = x * ans;
    }

    return ans;
  }

  // print ZigZag:
  public static void printZigZag(int num) {

    // base case:
    if (num == 0) {
      return;
    }

    // full answer:
    System.out.print(num + ", ");

    // smaller case:
    printZigZag(num - 1);

    // full answer:
    System.out.print(num + ", ");

    // smaller case:
    printZigZag(num - 1);

    // full answer:
    System.out.print(num + ", ");

  }

  

  public static void main(String[] args) {

    // printDecreasing(5);
    // printIncreasing(5);
    // printDecreasingIncreasing(5);
    // int ans = findFactorial(5);
    // int ans = xRaisedY(2,7);
    // int ans = xRaisedYOptimized(2, 7);
    printZigZag(3);

    // System.out.println(ans);
  }
}