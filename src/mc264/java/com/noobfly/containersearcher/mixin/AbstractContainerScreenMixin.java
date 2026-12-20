package com.noobfly.containersearcher.mixin;

import com.noobfly.containersearcher.SearchController;
import com.noobfly.containersearcher.compat.Gfx;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractContainerScreen.class)
public abstract class AbstractContainerScreenMixin {
	@Shadow
	@Final
	protected AbstractContainerMenu menu;

	@Shadow
	protected int leftPos;

	@Shadow
	protected int topPos;

	@Inject(method = "extractSlots", at = @At("TAIL"))
	private void noobsContainerSearcher$renderMatchingSlots(
		GuiGraphicsExtractor graphics,
		CallbackInfo callbackInfo
	) {
		graphics.pose().pushMatrix();
		graphics.pose().translate(this.leftPos, this.topPos);
		try {
			Gfx gfx = new Gfx(graphics);
			for (Slot slot : this.menu.slots) {
				if (slot.isActive()) {
					SearchController.renderMatchingSlot(gfx, slot);
				}
			}
		} finally {
			graphics.pose().popMatrix();
		}
	}
}
