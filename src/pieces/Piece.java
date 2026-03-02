package pieces;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

import model.*;

public abstract class Piece {
  
  private static Map<String, Supplier<Piece>> subClasses = new HashMap<>();
    
  static {
    subClasses.put("sword", Sword::new);
    subClasses.put("mage", Mage::new);
    subClasses.put("joker", Joker::new);
    subClasses.put("giant", Giant::new);
    subClasses.put("cannon", Cannon::new);
    subClasses.put("spear", Spear::new);
    subClasses.put("healer", Healer::new);
    subClasses.put("queen", Queen::new);
    subClasses.put("king", King::new);
  }
  
  static String[] pieces = {
    "cannon", "spear", "healer", "king", "queen", "healer", "spear", "cannon",
    "sword", "sword", "mage", "giant", "joker", "mage", "sword", "sword"
};
  
  protected int index;
  protected String name;
  protected Player player;
  protected int pos;
  protected int stunned = 0;
  
  public int getPos() {
    return this.pos;
  }
  public String getName() {
    return this.name;
  }
  public int getStunned() {
    return this.stunned;
  }
  public void setStunned(int time) {
    this.stunned = time;
  }
  
  public static Piece makePiece(int index, Player player) {
    
    Piece piece = setSubClass(pieces[index]);
    
    piece.index = index;
    piece.name = pieces[index];
    piece.player = player;
    
    if (player.getColor().equals("white")) {
      piece.pos = index;
    }else {
      piece.pos = 63 - index;
    }
    
    return piece;
  }
  
  private static Piece setSubClass(String pieceName) {
    
    Supplier<Piece> subClass = subClasses.get(pieceName);
    
    if (subClass != null) {
      return subClass.get();
    }
    throw new IllegalArgumentException("Sub classe não encontrada: " + pieceName);
  }
  
  public void movement() {
    System.out.println("movimentaçao padrao");
  };
}