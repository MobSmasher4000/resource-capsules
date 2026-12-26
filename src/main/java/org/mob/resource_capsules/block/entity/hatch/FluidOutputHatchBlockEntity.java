package org.mob.resource_capsules.block.entity.hatch;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mob.resource_capsules.block.entity.FluidGenMultiblockBlockEntity;
import org.mob.resource_capsules.block.entity.ModBlockEntities;
import org.mob.resource_capsules.screen.menu.FluidOutputHatchMenu;

import java.util.Objects;

public class FluidOutputHatchBlockEntity extends BlockEntity implements MenuProvider {

    protected final ContainerData data;
    private int linkedTank = 0;
    @Nullable
    private BlockPos controllerPos = null;

    @Nullable
    private FluidGenMultiblockBlockEntity cachedController = null;

    private final IFluidHandler fluidHandlerWrapper = new IFluidHandler() {
        @Nullable
        private IFluidHandler getTargetTank() {
            FluidGenMultiblockBlockEntity controller = getController();
            if (controller == null) return null;
            if (linkedTank >= 0 && linkedTank < controller.fluidTanks.length) {
                return controller.fluidTanks[linkedTank];
            }
            return null;
        }

        @Override
        public int getTanks() {
            IFluidHandler tank = getTargetTank();
            return tank != null ? tank.getTanks() : 0;
        }

        @Override
        public @NotNull FluidStack getFluidInTank(int tankId) {
            IFluidHandler tank = getTargetTank();
            return tank != null ? tank.getFluidInTank(tankId) : FluidStack.EMPTY;
        }

        @Override
        public int getTankCapacity(int tankId) {
            IFluidHandler tank = getTargetTank();
            return tank != null ? tank.getTankCapacity(tankId) : 0;
        }

        @Override
        public boolean isFluidValid(int tankId, @NotNull FluidStack stack) {
            return false;
        }

        @Override
        public int fill(FluidStack resource, FluidAction action) {
            return 0;
        }

        @Override
        public @NotNull FluidStack drain(FluidStack resource, FluidAction action) {
            IFluidHandler tank = getTargetTank();
            return tank != null ? tank.drain(resource, action) : FluidStack.EMPTY;
        }

        @Override
        public @NotNull FluidStack drain(int maxDrain, FluidAction action) {
            IFluidHandler tank = getTargetTank();
            return tank != null ? tank.drain(maxDrain, action) : FluidStack.EMPTY;
        }
    };

    public FluidOutputHatchBlockEntity(BlockPos pPos, BlockState pBlockState) {
        super(ModBlockEntities.FLUID_OUTPUT_HATCH_BE.get(), pPos, pBlockState);

        this.data = new ContainerData() {
            @Override
            public int get(int pIndex) {
                if (controllerPos == null) return 0;
                return switch (pIndex) {
                    case 0 -> controllerPos.getX();
                    case 1 -> controllerPos.getY();
                    case 2 -> controllerPos.getZ();
                    case 3 -> 1;
                    default -> 0;
                };
            }
            @Override public void set(int pIndex, int pValue) {}
            @Override public int getCount() { return 4; }
        };
    }

    @Nullable
    private FluidGenMultiblockBlockEntity getController() {
        if (level == null || controllerPos == null || !level.isLoaded(controllerPos)) {
            cachedController = null;
            return null;
        }
        if (cachedController != null && !cachedController.isRemoved() && cachedController.getBlockPos().equals(controllerPos)) {
            return cachedController;
        }
        BlockEntity be = level.getBlockEntity(controllerPos);
        if (be instanceof FluidGenMultiblockBlockEntity controller && !controller.isRemoved()) {
            cachedController = controller;
            return controller;
        }
        cachedController = null;
        return null;
    }

    private void onLinkChanged(boolean sendClientUpdate) {
        cachedController = null;
        setChanged();
        if (level != null && !level.isClientSide()) {
            level.invalidateCapabilities(worldPosition);
            if (sendClientUpdate) {
                level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
            }
        }
    }

    public void setLinkedTank(int tankIndex) {
        if (this.linkedTank == tankIndex) return;
        this.linkedTank = tankIndex;
        onLinkChanged(true);
    }

    public int getLinkedTank() {
        return this.linkedTank;
    }

    public void setControllerPos(@Nullable BlockPos pos) {
        if (Objects.equals(this.controllerPos, pos)) return;
        boolean multiblockBroken = (this.controllerPos != null && pos == null);
        this.controllerPos = pos;
        onLinkChanged(multiblockBroken || pos != null);
    }

    @Nullable
    public IFluidHandler getFluidHandler() {
        return this.fluidHandlerWrapper;
    }

    @Override
    public void setRemoved() {
        cachedController = null;
        super.setRemoved();
    }

    @Override
    protected void saveAdditional(CompoundTag pTag, HolderLookup.Provider pRegistries) {
        super.saveAdditional(pTag, pRegistries);
        pTag.putInt("LinkedTank", this.linkedTank);
        if (this.controllerPos != null) {
            pTag.putLong("ControllerPos", this.controllerPos.asLong());
        }
    }

    @Override
    public void loadAdditional(CompoundTag pTag, HolderLookup.Provider pRegistries) {
        super.loadAdditional(pTag, pRegistries);
        this.linkedTank = pTag.getInt("LinkedTank");
        this.controllerPos = pTag.contains("ControllerPos")
                ? BlockPos.of(pTag.getLong("ControllerPos"))
                : null;
        cachedController = null;
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.resource_capsules.fluid_output_hatch");
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int pContainerId, Inventory pPlayerInventory, Player pPlayer) {
        return new FluidOutputHatchMenu(pContainerId, pPlayerInventory, this, this.data);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider pRegistries) {
        CompoundTag tag = new CompoundTag();
        saveAdditional(tag, pRegistries);
        return tag;
    }

    @Nullable
    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }
}