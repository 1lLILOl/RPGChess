import model.*;
import controller.*;

import java.util.List;

public class Main {
  
  Board board = new Board();
  
  public Main() {
    
    Player p1 = new Player();
    p1.createPlayer("white");
    
    Player p2 = new Player();
    p2.createPlayer("black");
    
    board.makeBoard(p1, p2);
    
    mainLoop();
  }
  
  public static void main(String[] args) {
    new Main();
  }
  
  GameController gameController = new GameController();
  
  private void mainLoop() {
    
    System.out.println("Bem vindo ao RPGChess");
    System.out.println("Comandos: move...");
    
    while(true) {
      gameController.doCommands();
    }
    //System.out.println("loop iniciou");
  }
}