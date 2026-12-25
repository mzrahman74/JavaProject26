package com.mohammad;

import java.util.Arrays;
import java.util.Comparator;

import static java.util.Arrays.stream;

public class NumberArray {
  public static void main(String[] args) {
      int [] arr = {100, 200, 300, 300, 400};
    System.out.println(duplicateExist(arr));
   NumberArray numberArray = new NumberArray();
   numberArray.method_eight();
  }

  /*
  find the lowest age from the array
   */
  public static int method_one(int [] ages) {
    int lowestAge = ages[0];
    for (int age : ages) {
      if (lowestAge > age) {
        lowestAge = age;
      }
    }
    return lowestAge;
  }

  /*
  find the highest number from the array
   */
  public int method_two(int [] numbers) {
 return stream(numbers).boxed().sorted(Comparator.reverseOrder()).findFirst().get();
  }
  /*
  find the second-lowest number from the array
   */
    public int method_three(int[] numbers) {
   return stream(numbers).boxed().sorted().distinct().skip(1).findFirst().get();
    }
    /*
    return boolean true for the duplicate array int
     */
    public static boolean hasDuplicate() {
        int [] numbers = {1, 4, 500, 400, 400, 600};
     boolean duplicate = stream(numbers).distinct().count() !=numbers.length;
     System.out.println(duplicate);
        return duplicate;
    }
    /*
    as a parameter hasDuplicate
     */
    public static boolean duplicateExist(int [] arr) {
        return Arrays.stream(arr).distinct().count() != arr.length;
    }
    /*
    find the second-highest number
     */
    public static int method_four(int [] numbers) {
   return stream(numbers).boxed().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
    }
    /*
    find the highest number
     */
    public static void method_five() {
        int [] arrays = {500, 400, 200, 300, 100, 10};
    stream(arrays)
        .boxed()
        .sorted(Comparator.reverseOrder())
        .findFirst()
        .ifPresent(System.out::println);
    }
    /*
    find the first lowest number from the array
     */
    public static int method_six() {
        int [] numbers = {45, 65, 100, 3, 3000, 2, 5000};
        return (int) stream(numbers).boxed().sorted().distinct().findFirst().get();
    }
    /*
    find the 3rd lowest number from the array
     */
    public  void method_seven() {
        int [] numbers = {100, 200, 400, 300, 600, 5000, 10000};
     int third_lowest_number = stream(numbers).boxed().sorted().distinct().skip(2).findFirst().get();
    System.out.println(third_lowest_number);
    }
    /*
    find the 2nd lowest number from the array
     */
    public void method_eight() {
        int [] numbers = {500, 600, 5000, 6000, 100000, 20000};
        int second_lowest_number = stream(numbers).boxed().sorted().distinct().skip(1).findFirst().get();
    System.out.println(second_lowest_number);
    }
}
