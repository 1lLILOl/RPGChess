package controller;

import service.*;
import java.util.Arrays;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class GameController {
  
  private static Scanner scanner = new Scanner(System.in);
  private static Service service = new Service();
  private static GameCommand command = new GameCommand();
  
  //just terminal by now
  public static void doCommands() {
    
    System.out.println("Insira um comando");
    
    String input = scanner.nextLine();
    
    Parse.parse(input);
    
    command.gameCommand(Parse.type, Parse.args);
    
    String response = service.execute();
    
    System.out.println(response);
  }
  
  private static class Parse {
    static String type;
    static List<String> args;
    
    private static void parse(String input) {
    
      String[] parts = input.trim().split("\\s+");
    
      if (parts.length == 0) {
        throw new IllegalArgumentException("Comando vazio");
      }
    
      type = parts[0];
      args = List.of(Arrays.copyOfRange(parts, 1, parts.length));
  
      return;
    }
    
  }
  
}