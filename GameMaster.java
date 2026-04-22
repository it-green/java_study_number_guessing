import java.util.Random;
import java.util.Scanner;
import java.util.InputMismatchException;

public class GameMaster
{
    // ベストスコア管理
    private static int bestScore = Integer.MAX_VALUE;
    
    private int answer;
    private int challengeCount;
    
    public enum Judge {
        HIT,
        LOW,
        HIGH,
    }
    
    private void gameInit() {
        Random rand = new Random();
        this.answer = rand.nextInt(100) + 1;
        this.challengeCount = 0;
    }
    
    // ゲーム全体の管理
    public void gameStart(Scanner sc) {
        this.gameInit();
        
        System.out.println("Q. 1 〜 100 で正解だと思う数字を入力してください。");
        System.out.println("");
        
        while (true) {
            try {
                challengeCount++;
            
                int input = sc.nextInt();
                Judge result = this.checkNumber(input);
                
                if (result == Judge.HIT) {
                    // スコアアップデート
                    GameMaster.updateBestScore(this.challengeCount);
                    
                    System.out.println("正解！答えは、「" + this.answer + "」でした。");
                    System.out.println("正解までのチャレンジ回数: " + this.challengeCount + "回");
                    System.out.println("");
                    break;
                }
                else if (result == Judge.LOW) {
                    System.out.println("ざんねん！答えは入力された「" + input + "」より大きいです。");
                    System.out.println("");
                }
                else if (result == Judge.HIGH) {
                    System.out.println("ざんねん！答えは入力された「" + input + "」より小さいです。");
                    System.out.println("");
                }
            }
            catch (InputMismatchException e) {
                sc.next();
                System.out.println("へそまがりだねぇ〜。不正な値なので、半角数字で小数点などは含まずに入力してね！");
                System.out.println("");
            }
        }
    }
    
    // 回答の比較で結果を出す。
    private Judge checkNumber(int num) {
        int inputNumber = num;
        int result = 0;
        
        if (inputNumber == this.answer) {
            return Judge.HIT;
        }
        else if (inputNumber < this.answer) {
            return Judge.LOW;
        }
        else {
            return Judge.HIGH;
        }
    }
    
    // ベストスコアを表示する処理
    public static void displayBestScore() {
        if (GameMaster.bestScore == Integer.MAX_VALUE) {
            System.out.println("スコアなし。");    
        }
        else {
            System.out.println("ベストスコア: 【" + GameMaster.bestScore + "】");
        }
    }
    
    // ベストスコアを更新する処理
    public static void updateBestScore(int score) {
        if (score < GameMaster.bestScore) {
            GameMaster.bestScore = score;
        }
    }
}