package org.black_ixx.playerpoints.commands;

import dev.rosewood.rosegarden.command.framework.CommandContext;
import dev.rosewood.rosegarden.command.framework.CommandInfo;
import dev.rosewood.rosegarden.command.framework.annotation.RoseExecutable;
import dev.rosewood.rosegarden.utils.StringPlaceholders;
import org.black_ixx.playerpoints.PlayerPoints;
import org.black_ixx.playerpoints.manager.LocaleManager;
import org.black_ixx.playerpoints.util.PointsUtils;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ShopCommand extends BasePointsCommand {

    public ShopCommand(PlayerPoints playerPoints) {
        super(playerPoints);
    }

    @RoseExecutable
    public void execute(CommandContext context) {
        CommandSender sender = context.getSender();
        LocaleManager localeManager = this.rosePlugin.getManager(LocaleManager.class);

        if (!(sender instanceof Player)) {
            localeManager.sendMessage(sender, "no-console");
            return;
        }

        ((Player) sender).performCommand("shop");
    }

    @Override
    protected CommandInfo createCommandInfo() {
        return CommandInfo.builder("loja")
                .descriptionKey("command-me-description")
                .permission("playerpoints.me")
                .playerOnly()
                .build();
    }

}
