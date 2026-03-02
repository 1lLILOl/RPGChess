package service;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import pieces.*;
import controller.*;
import model.*;

public class Service {
  
  public String execute() {
    
    String type = GameCommand.getType();
    List<String> args = GameCommand.getArgs();
    
    Map<Integer, Piece> positions = Board.getPositions();
    Piece from = positions.get(Integer.parseInt(args.get(0)));
    
    if (from != null) {
      positions.put(Integer.parseInt(args.get(1)), from);
      positions.remove(Integer.parseInt(args.get(0)));
    }
    
    positions.forEach((position, piece) -> {
      System.out.println(position);
    });
    
    return "Executei " + type;
  }
}