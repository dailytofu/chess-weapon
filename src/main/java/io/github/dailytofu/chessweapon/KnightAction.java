package io.github.dailytofu.chessweapon;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;



public class KnightAction extends Item {

    public KnightAction(Properties properties){
        super(properties);        
    }
    
    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (!level.isClientSide() && player instanceof ServerPlayer serverPlayer) {

            // use the methods made earlier and hit the square
            KnightStrike.strikefoundsquare(serverPlayer);
            
            // added a 2 sec cooldown so it's not super op
            serverPlayer.getCooldowns().addCooldown(player.getItemInHand(hand), 40);
            
            
        }
    
        return InteractionResult.SUCCESS;
    }
    
    

}
