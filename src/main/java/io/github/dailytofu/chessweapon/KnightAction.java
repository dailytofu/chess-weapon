package io.github.dailytofu.chessweapon;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LightningBolt;



//inspired by fabric's custom item interactions 

public class KnightAction extends Item {

    public KnightAction(Properties properties){
        super(properties);        
    }
    
    @Override
    public InteractionResult use(Level level, Player user, InteractionHand hand) {
        if (level.isClientSide()) {
            return InteractionResult.PASS;
        }
        // use the aimed square method to pick the block instead
        BlockPos targetBlock = KnightSquareLocator.findAimedSquare(user);
        // make it centered, blockpos only holds integers 
        Vec3 centeredBlock = Vec3.atBottomCenterOf(targetBlock);

        LightningBolt lightningBolt = new LightningBolt(EntityTypes.LIGHTNING_BOLT, level);
        // put it on the centered block
        lightningBolt.setPos(centeredBlock);
        level.addFreshEntity(lightningBolt); 
        // added a 2 sec cooldown so it's not super op
        user.getCooldowns().addCooldown(user.getItemInHand(hand),40);
        return InteractionResult.SUCCESS;

            
            
        }
    
       
}
    
    

