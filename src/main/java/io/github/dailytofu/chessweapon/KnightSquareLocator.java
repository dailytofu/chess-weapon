package io.github.dailytofu.chessweapon;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;

// I am trying to make a method that returns a list of blocks a knight can move to if player is a knight
// and will pick the closest square the player is aiming towards

public class KnightSquareLocator {
    // 
    public static List<BlockPos> findSquares(Player player) {
        // make list of squares to return
        List<BlockPos> squares = new ArrayList<>();
        // current location
        BlockPos startPos = player.blockPosition();
        
        int[][] knightMoves = {
            // this like L shape that a knight moves in (in clockwise order)
            { 1, -2}, { 2, -1}, { 2, 1}, { 1, 2},
            { -1, 2}, { -2, 1}, { -2, -1}, { -1, -2}
        };
        
        // Use the knightMoves to find the target squares
        for (int i=0; i < knightMoves.length; i++) {
            // what to change the x by 
            int dx = knightMoves[i][0];
            // what to change the z by 
            int dz = knightMoves[i][1];
            // change by x and z to get the target position
            BlockPos targetPos = startPos.offset(dx, 0, dz);
            // add the position to list
            squares.add(targetPos);
        }
        
    
        return squares;
    }


    // which square is closest to where the player is facing
    public static BlockPos findAimedSquare(Player player) {
    
        // the current yaw of the player 
        float yaw = player.getYRot();
        
        int direction = 0;

        // split 360 into 8 equal sections
        // the player is facing North Northeast location closest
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
        List<BlockPos> squares = findSquares(player);
        // return the aimed square 
        return squares.get(direction);
    }
}



