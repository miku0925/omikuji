package omikuji;

import java.util.Random;
import java.util.Scanner;

public class Test {
  public static void main(String[]args){

    //ココから　名前入力画面
    Scanner sc = new Scanner(System.in);
    System.out.println("名前を入力して下さい");
    String name = sc.nextLine();
    //ココまで　名前入力画面

    //ココから　おみくじの中身と乱数
    String[] result={"大吉","中吉","小吉"};
    Random rando = new Random();
    int RandomNumber = rando.nextInt(3);
    //ココまで　おみくじの中身と乱数

    //ココから　条件分岐
    switch(RandomNumber){
      case 0:
        System.out.println(result[RandomNumber]+"おめでとう！最高の一日になる！");
      break;
      case 1:
        System.out.println(result[RandomNumber]+"おめでとう！いいことがあるかも！");
        break;
      default:
        System.out.println(result[RandomNumber]+"小さな幸せが沢山あるかも！");
    };
  }
}