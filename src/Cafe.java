import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Cafe {
    private ArrayList<String> coffeeMenu;
    public Cafe() {
        coffeeMenu = new ArrayList<>(); // Initialiser ArrayListen
    }

    // Getter
    public ArrayList<String> getCoffeeMenu() {
        return coffeeMenu;
    }

    // Setter til ArrayList
    public void setCoffeeMenu(ArrayList<String> coffeeMenu) {
        this.coffeeMenu = coffeeMenu;
    }
    public void loadMenuData(){
        File file = new File("coffe.txt");//2.c
        try {
            Scanner scan = new Scanner(file); //2.d

            // 2.e - While loop der læser filen
            while(scan.hasNextLine()) {
                coffeeMenu.add(scan.nextLine());
            }
        } catch(FileNotFoundException e){
            System.out.println("File not found. Check path and filename");
        }
    }
}