package main;

import util.Menu;
import service.DatabaseService;

public class Main {
    public static void main(String[] args) {
        
        DatabaseService.connect();

       
        Menu menu = new Menu();
        menu.showMainMenu();
    }
}
