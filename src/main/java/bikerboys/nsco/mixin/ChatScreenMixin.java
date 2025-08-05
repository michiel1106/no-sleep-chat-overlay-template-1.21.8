package bikerboys.nsco.mixin;

import net.minecraft.client.gui.screen.ChatInputSuggestor;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.SleepingChatScreen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.server.MinecraftServer;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatScreen.class)
@Debug(export = true)
public abstract class ChatScreenMixin extends Screen {




	@Shadow private ChatInputSuggestor chatInputSuggestor;

	@Shadow protected TextFieldWidget chatField;

	protected ChatScreenMixin(Text title) {
		super(title);
	}


	@Inject(method = "init", at = @At(value = "TAIL"), cancellable = true)
	private void rendercancel(CallbackInfo ci) {
		ChatScreen chatScreen = (ChatScreen)(Object)this;

		if (chatScreen instanceof SleepingChatScreen) {
			System.out.println("aa");
			this.chatField.active = false;

			this.remove(this.chatField);
		}
	}


}