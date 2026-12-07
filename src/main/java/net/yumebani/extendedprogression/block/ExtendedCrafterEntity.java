package net.yumebani.extendedprogression.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.Containers;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemStackHandler;
import net.yumebani.extendedprogression.recipe.ExtendedCraftingInput;
import net.yumebani.extendedprogression.recipe.OptionalItemIngredient;
import net.yumebani.extendedprogression.recipe.ShapelessExtendedCraftRecipe;
import net.yumebani.extendedprogression.screen.ExtendedCrafterMenu;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ExtendedCrafterEntity extends BlockEntity implements MenuProvider {

    public final ItemStackHandler inputItemHandler = new ItemStackHandler(49) {
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
            if (!level.isClientSide()){
                level.sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), 3);
                checkRecipe();
            }
        }

        @Override
        protected int getStackLimit(int slot, ItemStack stack) {
            return 1;
        }
    };

    public final ItemStackHandler outputItemHandler = new ItemStackHandler(1) {
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
            if (!level.isClientSide()){
                level.sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), 3);
            }
        }

        @Override
        public ItemStack extractItem(int slot, int amount, boolean simulate) {
            completeCraft();
            return super.extractItem(slot, amount, simulate);
        }
    };

    protected final ContainerData data;

    public ExtendedCrafterEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.EXTENDED_CRAFTER_ENTITY.get(), pos, blockState);
        this.data = new ContainerData(){

            @Override
            public int get(int i) {
                return 0;
            }

            @Override
            public void set(int i, int i1) {

            }

            @Override
            public int getCount() {
                return 0;
            }
        };
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.extendedprogression.extended_crafter");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int i, Inventory inventory, Player player) {
        return new ExtendedCrafterMenu(i, inventory, this, this.data);
    }

    public ItemStackHandler getItemHandler(Direction side) {
        if (side == Direction.DOWN){
            return outputItemHandler;
        }
        else{
            return inputItemHandler;
        }
    }

    public void drops() {
        SimpleContainer inventory = new SimpleContainer(50);
        for (int i = 0; i < 49; i++) {
            inventory.setItem(i, inputItemHandler.getStackInSlot(i));
        }
        inventory.setItem(49, outputItemHandler.getStackInSlot(0));

        Containers.dropContents(this.level, this.worldPosition, inventory);
    }

    @Override
    protected void saveAdditional(CompoundTag pTag, HolderLookup.Provider registries) {
        super.saveAdditional(pTag, registries);

        pTag.put("inputInventory", inputItemHandler.serializeNBT(registries));
        pTag.put("outputInventory", outputItemHandler.serializeNBT(registries));
    }

    @Override
    protected void loadAdditional(CompoundTag pTag, HolderLookup.Provider registries) {
        super.loadAdditional(pTag, registries);

        this.inputItemHandler.deserializeNBT(registries, pTag.getCompound("inputInventory"));
        this.outputItemHandler.deserializeNBT(registries, pTag.getCompound("outputInventory"));
    }

    public void completeCraft() {
        Optional<RecipeHolder<ShapelessExtendedCraftRecipe>> recipe = getCurrentRecipe();

        if (recipe.isEmpty()){
            return;
        }

        for (int slot = 0; slot < 49; slot++){
            if (!this.inputItemHandler.getStackInSlot(slot).isEmpty()){
                this.inputItemHandler.extractItem(slot, 1, false);
            }
        }
    }



    public void checkRecipe() {
        Optional<RecipeHolder<ShapelessExtendedCraftRecipe>> recipe = getCurrentRecipe();

        if (recipe.isEmpty()){
            return;
        }

        ItemStack result = recipe.get().value().getResultItem(null);
        outputItemHandler.setStackInSlot(0, result.copy());
    }

    public Optional<RecipeHolder<ShapelessExtendedCraftRecipe>> getCurrentRecipe() {
        List<ItemStack> list = new ArrayList<>();
        for (int i = 0; i < 49; i++) {
            list.add(inputItemHandler.getStackInSlot(i).copy());
        }

        return this.level.getRecipeManager().getRecipeFor(ShapelessExtendedCraftRecipe.Type.INSTANCE, new ExtendedCraftingInput(list), level);
    }

    @Nullable
    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return saveWithoutMetadata(registries);
    }
}
