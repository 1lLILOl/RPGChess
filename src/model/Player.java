package model;

import java.util.List;
import java.util.ArrayList;

import pieces.Piece;

public class Player {
  
  private List<Piece> pieces = new ArrayList<>();
  
  String color;
  
  public void createPlayer(String color){
    this.color = color;
    return;
  }
  
  public List<Piece> getPieces() {
    return pieces;
  }
  public String getColor() {
    return color;
  }
}