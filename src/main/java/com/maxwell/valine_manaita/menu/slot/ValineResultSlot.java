package com.maxwell.valine_manaita.menu.slot;

import com.maxwell.valine_manaita.config.ValineConfig;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.inventory.ResultContainer;
import net.minecraft.world.inventory.ResultSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.math.BigInteger;

public class ValineResultSlot extends ResultSlot {
    private final int power;

    public ValineResultSlot(Player player, CraftingContainer craftSlots, ResultContainer resultSlots, int index, int x, int y, int power) {
        super(player, craftSlots, resultSlots, index, x, y);
        this.power = power;
    }

    @Override
    public void onTake(Player pPlayer, ItemStack pStack) {
        this.checkTakeAchievements(pStack);
        net.minecraftforge.common.ForgeHooks.setCraftingPlayer(pPlayer);
        super.onTake(pPlayer, pStack);
        net.minecraftforge.common.ForgeHooks.setCraftingPlayer(null);
        if (!pPlayer.level().isClientSide) {
            try {
                long baseCount = Math.max(1, pStack.getCount());
                BigInteger multiplier = BigInteger.valueOf(3).pow(this.power);
                BigInteger totalCount = multiplier.multiply(BigInteger.valueOf(baseCount));
                totalCount = totalCount.subtract(BigInteger.valueOf(pStack.getCount()));
                Inventory inv = pPlayer.getInventory();
                ItemStack itemTemplate = pStack.copy();
                BigInteger intMax = BigInteger.valueOf(Integer.MAX_VALUE);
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
                if (pPlayer instanceof ServerPlayer serverPlayer) {
                    serverPlayer.inventoryMenu.sendAllDataToRemote();
                    if (!pPlayer.containerMenu.getCarried().isEmpty()) {
                        pPlayer.containerMenu.getCarried().setCount(Integer.MAX_VALUE);
                        serverPlayer.connection.send(new net.minecraft.network.protocol.game.ClientboundContainerSetSlotPacket(-1, -1, -1, pPlayer.containerMenu.getCarried()));
                    }
                }
                if (totalCount.compareTo(BigInteger.ZERO) > 0) {
                    boolean doScatter = ValineConfig.COMMON.enableScatter.get();
                    int maxEntities = ValineConfig.COMMON.maxSpawnEntities.get();
                    if (!doScatter) return;
                    Level level = pPlayer.level();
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
                                pPlayer.getX(), pPlayer.getY() + 0.5, pPlayer.getZ(),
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
                        pPlayer.sendSystemMessage(Component.literal(
                                "§c[Valine Craft] §eWorld Limit! §7Dropped " + spawnedEntities + " stacks. Remaining " + countStr + " voided."
                        ));
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}