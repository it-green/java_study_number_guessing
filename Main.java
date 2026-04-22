import java.util.Scanner;

public class Main
{
    // 起動してからのプレイ回数の記録
    private int playCount;
    // ゲームのメインロジック
    private GameMaster gm = new GameMaster();
    // スキャナーのインスタンス化
    private Scanner sc = new Scanner(System.in);
    
    // メッセージのフラグを策定
    private static final int MSG_MENU    = 0;
    private static final int MSG_START   = 1;
    private static final int MSG_RULE    = 2;
    private static final int MSG_EXIT    = 3;
    private static final int MSG_INVALID = 4;
    
    public Main() {
        this.playCount = 0;
    }
    
    // アプリケーションの開始地点
    void main(String[] args) {
        Main app = new Main();
        app.start();
    }
    
    // ゲームのエントリーポイント
    public void start() {
        this.gameCtrl();
    }
    
    // ゲーム全体の制御
    private void gameCtrl() {
        while (true) {
            this.gameMsg(MSG_MENU);
            String input = sc.next();
            
            // ゲーム開始
            if (input.equals("1")) {
                this.playCount++;
                this.gameMsg(MSG_START);
                gm.gameStart(sc);
            }
            // ゲームの説明表示
            else if (input.equals("2")) {
                this.gameMsg(MSG_RULE);
            }
            // ゲーム終了
            else if (input.equals("3")) {
                this.gameMsg(MSG_EXIT);
                
                // 最後にスコアを表示
                GameMaster.displayBestScore();
                
                break;
            }
            // 1 〜 3以外の入力検知
            else {
                this.gameMsg(MSG_INVALID);
            }
        }
    }
    
    private void gameMsg(int flg) {
        if (flg == 0) {
            System.out.println("数字当てゲームへようこそ。1から3の数字を選んで、次に進んでください。");
            System.out.println("");
            System.out.println("1.ゲームを開始 / 2.ルール説明 / 3.ゲーム終了");
        }
        else if (flg == 1) {
            System.out.println("");
            System.out.println("=========================================");
            System.out.println("ゲームを開始します。");
            System.out.println("=========================================");
            System.out.println("");
        }
        else if (flg == 2) {
            System.out.println("");
            System.out.println("【ルール説明】");
            System.out.println("=========================================");
            System.out.println("ゲームを開始すると、コンソールより数字の入力が求められます。");
            System.out.println("数字は、1 〜 100 が回答としてセットされます。");
            System.out.println("入力した数字に対して回答が「大きい」か「小さい」かでヒントを出します。");
            System.out.println("ヒントを活用して答えの数字を導き出そう！");
            System.out.println("=========================================");
            System.out.println("");
        }
        else if (flg == 3) {
            System.out.println("");
            System.out.println("ゲームを終了しました。");
            System.out.println("総プレイ回数：" + this.playCount + "回");
            System.out.println("");
        }
        else {
            System.out.println("");
            System.out.println("=========================================");
            System.out.println("入力は半角数字の 1 〜 3 のみ受け付けます。");
            System.out.println("=========================================");
            System.out.println("");
        }
    }
}