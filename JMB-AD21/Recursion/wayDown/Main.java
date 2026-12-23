
// Recursion on the way down
import java.util.ArrayList;
// import java.util.Scanner; // package for taking any classes wrapper input's out of 8 anyone:

class Main {

  // Return arraylist of all the subsequence of a string - Q.137
  public static ArrayList<String> getSubSequence(String str) { // assume "abc";

    // base condition:
    if (str.length() == 0) {
      ArrayList<String> bans = new ArrayList<>();
      bans.add("");
      return bans;
    }

    char firstChar = str.charAt(0); // 'a';
    String smallerString = str.substring(1); // firstChar ke baad left version of string hain
    // smallerString -> "bc";

    // smallerAns
    ArrayList<String> smallerAns = getSubSequence(smallerString);

    // ful ans:
    ArrayList<String> ans = new ArrayList<>();

    // add all ans in arraylist using forEach Loop:
    // by having two conditions:-

    // first character said no
    for (String sub : smallerAns) {
      ans.add(sub);
    }

    // first character said yes
    for (String sub : smallerAns) {
      ans.add(firstChar + sub);
    }

    return ans;

  }

  // Get all keypad combinations - Q.138

  // keys logic No-(4):
  static String[] keys = { ";#,", "abc", "def", "ghi", "jkl", "mno", "pqr", "stu", "vwx", "yz" };

  public static ArrayList<String> getKPC(String str) { // arr of integer because -> "789" num are int.

    // base condition:
    if (str.length() == 0) {
      ArrayList<String> bans = new ArrayList<>();
      bans.add("");
      return bans;
    }

    char firstChar = str.charAt(0);
    String smallerString = str.substring(1);

    ArrayList<String> smallerAns = getKPC(smallerString);

    ArrayList<String> ans = new ArrayList<>();

    // for keys ke liye:

    int firstNum = firstChar - '0';
    String key = keys[firstNum];

    // for adding value's in an ans:
    // consists of 2 forEach Loops:

    // if one is 'no':
    for (int i = 0; i < key.length(); i++) {
      char keyChar = key.charAt(i);

      for (String sans : smallerAns) {
        ans.add(keyChar + sans);
      }
    }

    return ans;

  }

  // Get all stair paths, 1-2-3 steps allowed at a time - Q.139
  public static ArrayList<String> getStairPaths(int n) {

    // Base condition 1: Destination reached
    if (n == 0) { // kyuki hum decreasing mein ja rahe hain (-) operator hain toh isliye (n==0)
      // condition banegi.
      ArrayList<String> bans = new ArrayList<>();
      bans.add("");
      return bans;
    }

    // Base condition 2: Invalid path -> agar ye nhi karenge toh stack overflow ho
    // jayega.
    if (n < 0) {
      ArrayList<String> bans = new ArrayList<>();
      return bans;
    }

    // smallerAns:
    ArrayList<String> oneWayPaths = getStairPaths(n - 1);
    ArrayList<String> twoWayPaths = getStairPaths(n - 2);
    ArrayList<String> threeWayPaths = getStairPaths(n - 3);

    // fullAns:
    ArrayList<String> ans = new ArrayList<>();

    // path after taking 1st step:
    for (String path : oneWayPaths) {
      ans.add("1" + path);
    }

    // path after taking 2nd step:
    for (String path : twoWayPaths) {
      ans.add("2" + path);
    }

    // path after taking 3rd step:
    for (String path : threeWayPaths) {
      ans.add("3" + path);
    }

    return ans;

  }

  // Get all maze paths if only right and down step allowed - Q.140
  public static void printMazePaths(int sr, int sc, int dr, int dc, String psf) {
    // base condition:
    if (sr > dr || sc > dc)
      return;

    if (sr == dr && sc == dc) {
      System.out.print(psf + ", ");
      return;
    }

    // steps for print this:
    printMazePaths(sr, sc + 1, dr, dc, psf + "h");
    printMazePaths(sr + 1, sc, dr, dc, psf + "v");
  }

  // psf -> path so far
  // sr -> starting row
  // sc -> starting col
  // dr -> destination row
  // dc -> destination col

  // by gfg:
  class Solution {

    public int uniquePaths(int[][] grid) {

      int dr = grid.length - 1;
      int dc = grid[0].length - 1;

      return countPaths(grid, 0, 0, dr, dc);
    }

    public int countPaths(int[][] grid, int sr, int sc, int dr, int dc) {

      // Base condition 1: Out of boundary
      if (sr > dr || sc > dc) {
        return 0;
      }

      // Base condition 2: Blocked cell
      if (grid[sr][sc] == 1) {
        return 0;
      }

      // Base condition 3: Destination reached
      if (sr == dr && sc == dc) {
        return 1;
      }

      // Move right
      int rightPaths = countPaths(grid, sr, sc + 1, dr, dc);

      // Move down
      int downPaths = countPaths(grid, sr + 1, sc, dr, dc);

      return rightPaths + downPaths;
    }
  }

  // Get all maze paths if only right and down step with jumps allowed - Q.141

  public static ArrayList<String> getMazePathsWithJumps(int sr, int sc, int dr, int dc) {
    if (sr == dr && sc == dc) {
      ArrayList<String> baseAns = new ArrayList<>();
      baseAns.add("");
      return baseAns;
    }

    ArrayList<String> allPaths = new ArrayList<>();

    // horizontal jumps
    for (int jump = 1; jump <= dc - sc; jump++) {
      ArrayList<String> pathsAfterHJump = getMazePathsWithJumps(sr, sc + jump, dr, dc);

      for (String path : pathsAfterHJump) {
        allPaths.add("h" + jump + path);
      }
    }

    // vertical jumps
    for (int jump = 1; jump <= dr - sr; jump++) {
      ArrayList<String> pathsAfterVJump = getMazePathsWithJumps(sr + jump, sc, dr, dc);

      for (String path : pathsAfterVJump) {
        allPaths.add("v" + jump + path);
      }
    }

    return allPaths;
  }

  
  public static void main(String[] args) {
    // ArrayList<String> ans = getSubsequences("abc");
    // ArrayList<String> ans = getKeypadCombinations("789");
    // ArrayList<String> ans = getStairPaths(4);
    // ArrayList<String> ans = getMazePaths(0,0,2,2);
    ArrayList<String> ans = getMazePathsWithJumps(0, 0, 2, 2);

    System.out.println(ans);
  }
}
