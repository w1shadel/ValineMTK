package com.maxwell.valine_manaita.item;

import com.maxwell.valine_manaita.client.ValineGlitchRenderer;
import com.maxwell.valine_manaita.config.ValineConfig;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

import java.math.BigInteger;
import java.util.function.Consumer;

public class ItemValineManaita extends Item {
    private static final BigInteger BASE_VALUE = BigInteger.valueOf(3);
    private final int power;
    private final boolean hasSpecialEffect;

    public ItemValineManaita(Properties properties, int power, boolean hasSpecialEffect) {
        super(properties);
        this.power = power;
        this.hasSpecialEffect = hasSpecialEffect;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Player player = context.getPlayer();
        if (player == null) return InteractionResult.FAIL;
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Item targetItem = level.getBlockState(pos).getBlock().asItem();
        if (!level.isClientSide) {
            try {
                BigInteger totalCount = BASE_VALUE.pow(this.power);
                BigInteger intMax = BigInteger.valueOf(Integer.MAX_VALUE);
                Inventory inv = player.getInventory();
                ItemStack itemTemplate = new ItemStack(targetItem);
                for (int i = 0; i < inv.items.size(); i++) {
                    if (totalCount.compareTo(BigInteger.ZERO) <= 0) break;
                    ItemStack slotStack = inv.getItem(i);
                    if (slotStack.isEmpty() || ItemStack.isSameItemSameTags(slotStack, itemTemplate)) {
                        int currentCount = slotStack.isEmpty() ? 0 : slotStack.getCount();
                        int targetCount;
                        if (totalCount.compareTo(intMax) > 0) {
                            targetCount = Integer.MAX_VALUE;
                        } else {
                            targetCount = totalCount.intValue() + currentCount;
                            if (targetCount < 0) targetCount = Integer.MAX_VALUE;
                        }
                        int amountToAdd = targetCount - currentCount;
                        if (amountToAdd > 0) {
                            ItemStack newStack = itemTemplate.copy();
                            newStack.setCount(targetCount);
                            inv.setItem(i, newStack);
                            totalCount = totalCount.subtract(BigInteger.valueOf(amountToAdd));
                        }
                    }
                }
                if (player instanceof ServerPlayer serverPlayer) {
                    serverPlayer.inventoryMenu.sendAllDataToRemote();
                }
                if (totalCount.compareTo(BigInteger.ZERO) > 0) {
                    boolean doScatter = ValineConfig.COMMON.enableScatter.get();
                    int maxEntities = ValineConfig.COMMON.maxSpawnEntities.get();
                    if (!doScatter) {
                        player.sendSystemMessage(Component.literal("§7(Overflow items voided due to config)"));
                        return InteractionResult.SUCCESS;
                    }
                    int spawnedEntities = 0;
                    while (totalCount.compareTo(BigInteger.ZERO) > 0 && spawnedEntities < maxEntities) {
                        int stackSize;
                        if (totalCount.compareTo(intMax) > 0) {
                            stackSize = Integer.MAX_VALUE;
                        } else {
                            stackSize = totalCount.intValue();
                        }
                        ItemStack dropStack = itemTemplate.copy();
                        dropStack.setCount(stackSize);
                        ItemEntity entity = new ItemEntity(
                                level,
                                player.getX(), player.getY() + 1.0, player.getZ(),
                                dropStack
                        );
                        entity.setDeltaMovement(
                                (level.random.nextDouble() - 0.5) * 0.5,
                                level.random.nextDouble() * 0.5,
                                (level.random.nextDouble() - 0.5) * 0.5
                        );
                        entity.setPickUpDelay(40);
                        level.addFreshEntity(entity);
                        totalCount = totalCount.subtract(BigInteger.valueOf(stackSize));
                        spawnedEntities++;
                    }
                    if (totalCount.compareTo(BigInteger.ZERO) > 0) {
                        String countStr = totalCount.toString();
                        if (countStr.length() > 20) countStr = "Infinite";
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            private ValineGlitchRenderer renderer;

            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                if (renderer == null) {
                    renderer = new ValineGlitchRenderer();
                }
                return IClientItemExtensions.super.getCustomRenderer();
            }
        });
    }
}