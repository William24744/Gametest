import java.util.Scanner;

public class Minecraft {
    public static void main(String[] args) {
        System.out.println("Generating World...");
        World world1 = new World();
        String input;
        Scanner in = new Scanner(System.in);
        System.out.println("World Created!");
        System.out.println("Directions:");
        System.out.println("Inputs: 'up', 'down', 'left', 'right', 'break'");
        System.out.println("Blocks: Oak Log 'O', Oak Leaves 'L', Grass 'G'");
        System.out.println("Stone 'S', Coal 'C', Iron 'I', Diamond 'D'");
        System.out.println("Crafting Table 'T', Furnace 'F', Player 'P'");
        while (true) {
            System.out.println(world1.drawMap()[0]);
            System.out.println(world1.drawMap()[1]);
            System.out.println(world1.drawMap()[2]);
            System.out.println(world1.drawMap()[3]);
            System.out.println(world1.drawMap()[4]);
            System.out.println(world1.drawMap()[5]);
            System.out.println(world1.drawMap()[6]);
            System.out.println(world1.drawMap()[7]);
            System.out.print("Enter input: ");
            input = in.nextLine();
            if (input == "left" || input == "right" || input == "up" || input == "down") {
                world1.movePlayer(input);
            } else if (input == "break") {
                world1.breakBlock();
            } else {
                System.out.println("Wrong input.");
            }
        }
    }
}