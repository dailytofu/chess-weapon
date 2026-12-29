package io.github.dailytofu.chessweapon;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;

// I am trying to make a method that returns a list of blocks a knight can move to if player is a knight
// and will pick the closest square the player is aiming towards

public class KnightSquareLocator {
    // 
    public static List<BlockPos> findSquares(Player user) {
        // make list of squares to return
        List<BlockPos> squares = new ArrayList<>();
        // current location
        BlockPos startposition = user.blockPosition();
        // find the where the knight can move to based on current position
        // note the first knightmove is north northeast direction
        BlockPos knightmove1 = startposition.offset( 1, 0,-2);
        BlockPos knightmove2 = startposition.offset( 2, 0,-1);
        BlockPos knightmove3 = startposition.offset( 2, 0, 1);
        BlockPos knightmove4 = startposition.offset( 1, 0, 2);
        BlockPos knightmove5 = startposition.offset(-1, 0, 2);
        BlockPos knightmove6 = startposition.offset(-2, 0, 1);
        BlockPos knightmove7 = startposition.offset(-2, 0,-1);
        BlockPos knightmove8 = startposition.offset(-1, 0,-2);
        
        // add them in order to the arraylist
        squares.add(knightmove1);
        squares.add(knightmove2);
        squares.add(knightmove3);
        squares.add(knightmove4);
        squares.add(knightmove5);
        squares.add(knightmove6);
        squares.add(knightmove7);
        squares.add(knightmove8);
    
        return squares;
    }


    // which square is closest to where the player is facing
    public static BlockPos findAimedSquare(Player user) {
    
        // the current yaw of the player 
        float yaw = user.getYRot();
        
        int direction = 0;

        // split 360 into 8 equal sections
        // the player is facing north northeast location closest
        if (yaw < -135 && yaw >= -180){
            direction = 0; // the first one in the squares list
        }
        // do rest of direction in clockwise order
        else if (yaw < -90 && yaw >= -135){
            direction = 1; 
        }
        else if (yaw < -45 && yaw >= -90){
            direction = 2; 
        }
        else if (yaw < 0 && yaw >= -45){
            direction = 3; 
        }
        else if (yaw < 45 && yaw >= 0){
            direction = 4; 
        }
        else if (yaw < 90 && yaw >= 45){
            direction = 5; 
        }
        else if (yaw < 135 && yaw >= 90){
            direction = 6; 
        }
        else if (yaw < 180 && yaw >= 135){
            direction = 7; 
        }
        // call findSquares 
        List<BlockPos> squares = findSquares(user);
        // return the aimed square 
        return squares.get(direction);
    }
}



