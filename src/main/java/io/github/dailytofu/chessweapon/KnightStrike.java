package io.github.dailytofu.chessweapon;




import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.EntitySpawnReason;


// now just have to make it so that right click spawns lightning
// on the block that was found with the method 


public class KnightStrike {
    public static void strikefoundsquare(ServerPlayer player) {
        // if player is missing
        if (player == null) {
            return;
        }
        // use the method to find the right square to strike
        BlockPos targetPos = KnightSquareLocator.findAimedSquare(player);
        if (targetPos == null) {
            return;
        }

        // the server world you are in 
        ServerLevel level = (ServerLevel) player.level();

        // create the actual lightning
        LightningBolt bolt = EntityTypes.LIGHTNING_BOLT.create(level, EntitySpawnReason.TRIGGERED);
        if (bolt == null) {
            return;
        }
          

        // move bolt to center of square found
        bolt.setPos(
            targetPos.getX() + 0.5,
            targetPos.getY(), 
            targetPos.getZ() + 0.5 
        );
        
        // cause of lightning 
        bolt.setCause(player);
        // spawn lightning
        level.addFreshEntity(bolt);
    }
}




