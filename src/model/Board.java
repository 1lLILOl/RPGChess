package model;

import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;

import pieces.Piece;

public class Board {
  
  static List<Player> players = new ArrayList<>();
  static Map<Integer, Piece> positions = new HashMap<>();
  
  Player turn;
  
  public void makeBoard(Player p1, Player p2) {
    
    turn = p1;
    players = List.of(p1, p2);
    
    for (int i = 0; i < players.size(); i++){
      
      for (int j = 0; j < 16; j++) {
        
        Player p = players.get(i);
        
        Piece piece = Piece.makePiece(j, p);
        
        p.getPieces().add(piece);
        
        positions.put(piece.getPos(), piece);
      }
    }
    
    //positions.forEach((position, piece) -> {
    //  System.out.println(position);
    //});
  }
  
  public static List<Player> getPlayers(){
    return players;
  }
    
  public static Map<Integer, Piece> getPositions() {
    return positions;
  }
}