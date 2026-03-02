
package Latihan;

// @author Dimas Indrawijaya

public class BingoTheDogSong {
    String lirik;

    public BingoTheDogSong() {
        this.lirik = "There was a farmer who had a dog,\nAnd Bingo was his name-o.\n";
    }

    void playMusic() {
        String[] bingo = {"B", "I", "N", "G", "O"};

        for (int i = 0; i <= 5; i++) {
            System.out.print(this.lirik);
            for (int j = 0; j < 3; j++) {
                for (int k = 0; k < 5; k++) {
                    if (k < i) {
                        System.out.print("(clap)");
                    } else {
                        System.out.print(bingo[k]);
                    }
                    if (k < 4) {
                        System.out.print("-");
                    }
                }
                System.out.println();
            }
            System.out.println("And Bingo was his name-o.\n");
        }
    }
}
