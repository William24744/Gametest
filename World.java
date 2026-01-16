import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class World {
    // Air =  
    // Oak Log = O
    // Oak Leaves = L
    // Grass = G
    // Stone = S
    // Coal = C
    // Iron = I
    // Diamond = D
    // Crafting Table = T
    // Furnace = F
    // Player = P
    char blocks[][] = new char[8][8];
    int playerX = 7;
    int playerY = 4;
    int facing = 0;
    String tempStr;
    public World() {
        Random random = new Random();
        int tree = random.nextInt(7) + 1;
        List<Integer> names = Arrays.asList(0, 1, 2, 3, 4, 5, 6, 7);
        Collections.shuffle(names);
        List<Integer> selected = names.subList(0, 3);
        for (int i = 0; i < 8; i++) {
            blocks[3][i] = 'G';
            if (i == tree || i == tree + 1 || i == tree - 1) {
                blocks[7][i] = 'L';
                blocks[6][i] = 'L';
                if (i == tree) {
                    blocks[5][i] = 'O';
                    blocks[4][i] = 'O';
                } else {
                    blocks[5][i] = ' ';
                    blocks[4][i] = ' ';
                }
            } else {
                blocks[7][i] = ' ';
                blocks[6][i] = ' ';
            }
            if (selected.contains(i)) {
                blocks[2][i] = 'C';
                blocks[1][i] = 'I';
                blocks[0][i] = 'D';
            } else {
                blocks[2][i] = 'S';
                blocks[1][i] = 'S';
                blocks[0][i] = 'S';
            }
        }
        blocks[5][7] = 'P';
        blocks[4][7] = 'P';
    }
    public void movePlayer(String direction) {
        if (direction == "up") {
            facing = 1;
            if (playerY == 6 || playerY == 7) {
            } else {
                if (blocks[playerY + 2][playerX] != 0) {
                } else {
                    playerY++;
                }
            }
        } else if (direction == "left") {
            facing = 2;
            if (playerX == 0) {
            } else {
                if (blocks[playerY][playerX - 1] != ' ' || blocks[playerY + 1][playerX - 1] != ' ') {
                } else {
                    playerX += 1;
                }
            }
        } else if (direction == "down") {
            facing = 3;
        } else {
            if (playerX == 7) {
            } else {
                if (blocks[playerY][playerX + 1] != ' ' || blocks[playerY + 1][playerX + 1] != ' ') {
                } else {
                    playerX++;
                }
            }
        }
    }
    public String[] drawMap() {
        blocks[playerY][playerX] = 'P';
        blocks[playerY+1][playerX] = 'P';
        String tempArray[] = new String[8];
        for (int i = 0; i < 8; i++) {
            tempStr = "";
            for (int e = 0; e < 8; e++) {
                tempStr = tempStr + blocks[i][e];
            }
            tempArray[7-i] = tempStr;
        }
        return tempArray;
    }
    public void breakBlock() {
        int current0 = playerX + 1;
        int current1 = playerY + 2;
        int current2 = playerX - 1;
        int current3 = playerY - 1;
        switch (facing) {
            case 0:
                while (current0 < 8) {
                    if (blocks[playerY+1][current0] != ' ') {
                        blocks[playerY+1][current0] = ' ';
                        break;
                    } else if (blocks[playerY][current0] != ' ') {
                        blocks[playerY][current0] = ' ';
                        break;
                    }
                    current0++;
                }
            case 1:
                while (current1 < 8) {
                    if (blocks[current1][playerX] != ' ') {
                        blocks[current1][playerX] = ' ';
                        break;
                    }
                    current1++;
                }
            case 2:
                while (current2 < 8) {
                    if (blocks[playerY+1][current2] != ' ') {
                        blocks[playerY+1][current2] = ' ';
                        break;
                    } else if (blocks[playerY][current2] != ' ') {
                        blocks[playerY][current2] = ' ';
                        break;
                    }
                    current2++;
                }
            case 3:
                while (current3 < 8) {
                    if (blocks[current3][playerX] != ' ') {
                        blocks[current3][playerX] = ' ';
                        break;
                    }
                    current3++;
                }
        }
    }
}