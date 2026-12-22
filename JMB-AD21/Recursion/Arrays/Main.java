import java.util.Scanner; // package
// isme faith (num+1) hain kyuki yeh hamara right right ka hai -------> which is n+1 direction.

class Main {

  // print all elements of an array:

  public static void printArray(int[] arr, int idx) {

    // base condition
    if (idx == arr.length)
      return;

    // full ans:
    System.out.println(arr[idx]);

    // small Ans:
    printArray(arr, idx + 1);

  }

  // Find Max of Array Using Recursion

  public static int maxOfArray(int[] arr, int idx) {

    // base case:
    if (idx == arr.length) {
      return Integer.MIN_VALUE;
    }

    // smaller case:
    int smallerAns = maxOfArray(arr, idx + 1);

    // fullAnswer:
    int ans = Math.max(arr[idx], smallerAns);

    return ans;
  }

  // Find first index of a target element - Samajhna hain dry run mar, amit

  public static int firstIndexOfTarget(int[] arr, int idx, int target) {

    // base case:
    if (idx == arr.length) {
      return -1;
    }

    // smaller Ans:
    int furtherFirstIndex = firstIndexOfTarget(arr, idx + 1, target); // takening from 0 idx to n-1 by faith of idx+1.

    // full Ans:
    if (arr[idx] == target) {
      return idx;
    } else {
      return furtherFirstIndex; // agar pehla index hi hamara pehla target ka idx exist karta hoon, toh fiir
    }
  }

  // Find last index of a target element, initial input in function will be idx =
  // 0

  public static int findLastIndex(int[] arr, int target, int idx) { // need for dry run.

    // base condition:
    if (idx == arr.length) {
      return -1;
    }

    // smaller case:
    int lastIndex = findLastIndex(arr, target, idx+1); // takening from 0 idx to n-1 by faith of idx+1.

    // full ans:
    if (lastIndex == -1 && arr[idx] == target) { // agar lastIndex ke naam par pehle index par target yaddi exist nahi karta toh hi hamara idx return karega bur usme arr[idx] == target ke barabar hona chahiye.

      return idx;
    }

    return lastIndex; // kahi last index hi hamara pehla index of target hoon toh return lastIndex ke naam par first idx wala as a last index yaar! Amit.

    // isme last se suruvat ki taraf hi aar raha hoga toh ye sirf ek if condition
    // mein hi kaam karega.

  }

  // Return an array consisting of all indices of target element

  public static int[] findAllIndices(int[] arr, int target, int idx, int fsf){ // need for dry run.
    
    // base Case:
    if(idx == arr.length){
      int[] baseArray = new int[fsf]; // fsf -> find so far
      return baseArray;
    }

    int[] ans; // craeting an array named -> ans for storing an ans in this.

    // this will work like an smallerAns step like:

    if(arr[idx] == target){
      ans = findAllIndices(arr,target,idx+1,fsf+1);
    } else{
      ans = findAllIndices(arr,target,idx+1,fsf);
    }

    // fillAnswerArray -> This will work like an fullAns step type-3:
    if(arr[idx] == target){
      ans[fsf] = idx;
    }

    return ans;

  }


  public static void main(String[] args) {

    Scanner scn = new Scanner(System.in);

    System.out.println("Enter the size of an Array");
    int size = scn.nextInt();

    int[] arr = new int[size];

    for (int i = 0; i < arr.length; i++) {
      arr[i] = scn.nextInt();
    }

    // printArray(arr, 0);
    // int ans = maxOfArray(arr, 0);
    // int ans = firstIndexOfTarget(arr, 0, 4);
    // int ans = findLastIndex(arr,4,0);
    int[] ans = findAllIndices(arr,4,0,0);

    // System.out.println(ans);

    for(int i=0;i<ans.length;i++){
      System.out.print(ans[i] +", ");
    }

    scn.close();

  }
}