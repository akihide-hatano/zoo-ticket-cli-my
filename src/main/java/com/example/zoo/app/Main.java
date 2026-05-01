package com.example.zoo.app;

import java.util.Scanner;

//importにてmodelとserviceとexceptionを呼び出す
import com.example.zoo.model.Visitor;
import com.example.zoo.service.TicketService;
import com.example.zoo.exception.InvalidTicketException;

//CLIアプリケーションのエントリーポイント
//whileループを活用して、ユーザーからの入力を継続的に受け付ける
//ユーザーが数字でなければ弾くようにscanner.hasNextInt()を活用する
public class Main{
    public static void main(String[] args) {
        TicketService ticketService = new TicketService();
        try(Scanner scanner = new Scanner(System.in)){

            while(true){
                try {
                    System.out.print("来場者の年齢を入力してください（終了するには-1を入力）: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("無効な入力です。数字を入力してください。");
                        scanner.next(); // 無効な入力を消費
                        continue;
                    }
                    int age = scanner.nextInt();
                    if (age == -1) {
                        System.out.println("アプリケーションを終了します。");
                        break;
                    }
                    //年齢が0以上でなければエラーを投げる
                    if (age < 0) {
                        throw new InvalidTicketException("年齢は0以上でなければなりません。");
                    }
                    System.out.print("週末料金を適用しますか？（true/false）: ");
                    if (!scanner.hasNextBoolean()) {
                        System.out.println("無効な入力です。trueまたはfalseを入力してください。");
                        scanner.next(); // 無効な入力を消費
                        continue;
                    }
                    boolean isWeekend = scanner.nextBoolean();
    
                    Visitor visitor = new Visitor(age, isWeekend);
                    int fee = ticketService.calculateTicketFee(visitor);
                    System.out.println("チケット料金は " + fee + " 円です。");
                } catch (InvalidTicketException e) {
                    System.out.println("エラー: " + e.getMessage());
                } catch (Exception e) {
                    System.out.println("予期せぬエラーが発生しました: " + e.getMessage());
                }
            }
        }
        }
}