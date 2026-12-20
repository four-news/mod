package com.leo.incubatormod.block;
import com.leo.incubatormod.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemStackHandler;
public class IncubatorBlockEntity extends BlockEntity {
    private long lastExtractTime = -1000L;
    private final ItemStackHandler inventory = new ItemStackHandler(1) {
        @Override public boolean isItemValid(int slot, ItemStack stack) { return false; }
        @Override public ItemStack getStackInSlot(int slot) { return slot == 0 ? new ItemStack(Items.EGG, 1) : ItemStack.EMPTY; }
        @Override public ItemStack extractItem(int slot, int amount, boolean simulate) {
            if (slot != 0 || amount <= 0 || level == null) return ItemStack.EMPTY;
            long time = level.getGameTime();
            if (time - lastExtractTime < 20) return ItemStack.EMPTY;
            if (!simulate) lastExtractTime = time;
            return new ItemStack(Items.EGG, 1);
        }
        @Override public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) { return stack; }
    };
    public IncubatorBlockEntity(BlockPos pos, BlockState state) { super(ModBlockEntities.INCUBATOR.get(), pos, state); }
    public ItemStackHandler getInventory() { return inventory; }
    @Override protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) { super.saveAdditional(tag, registries); tag.put("Inventory", inventory.serializeNBT(registries)); }
    @Override protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) { super.loadAdditional(tag, registries); if (tag.contains("Inventory")) inventory.deserializeNBT(registries, tag.getCompound("Inventory")); }
}