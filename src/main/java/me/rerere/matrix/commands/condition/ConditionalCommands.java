/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull
 *  org.bukkit.Bukkit
 *  org.bukkit.ChatColor
 *  org.bukkit.command.Command
 *  org.bukkit.command.CommandException
 *  org.bukkit.command.CommandExecutor
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 *  org.bukkit.plugin.Plugin
 */
package me.rerere.matrix.commands.condition;

import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import me.rerere.matrix.Matrix;
import me.rerere.matrix.commands.condition.Expression;
import me.rerere.matrix.commands.condition.Expression$ParseException;
import me.rerere.matrix.commands.condition.Placeholders;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandException;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

public class ConditionalCommands
implements CommandExecutor {
    private static final Pattern SPLIT_PATTERN = Pattern.compile("/([0-9]*)/");

    private static /* synthetic */ String jvmdowngrader$concat$onCommand$7(String string) {
        return string + "Please note that conditions cannot include any spaces.";
    }

    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String string, String[] stringArray) {
        Expression expression;
        boolean bl = commandSender instanceof Player;
        if (bl) {
            commandSender.sendMessage(ConditionalCommands.jvmdowngrader$concat$onCommand$1(String.valueOf(ChatColor.RED)));
            return true;
        }
        if (stringArray.length == 0 || stringArray.length > 1 && stringArray.length < 5) {
            commandSender.sendMessage(ConditionalCommands.jvmdowngrader$concat$onCommand$2(String.valueOf(bl ? ChatColor.GOLD : "")));
            commandSender.sendMessage(ConditionalCommands.jvmdowngrader$concat$onCommand$1(String.valueOf(bl ? ChatColor.GOLD : ""), String.valueOf(bl ? ChatColor.GREEN : "")));
            return false;
        }
        if (stringArray.length == 1) {
            if (stringArray[0].equals("help")) {
                commandSender.sendMessage(ConditionalCommands.jvmdowngrader$concat$onCommand$3(String.valueOf(bl ? ChatColor.GOLD : "")));
                commandSender.sendMessage(ConditionalCommands.jvmdowngrader$concat$onCommand$4(String.valueOf(bl ? ChatColor.GREEN : "")));
                commandSender.sendMessage(ConditionalCommands.jvmdowngrader$concat$onCommand$1(String.valueOf(bl ? ChatColor.GREEN : ""), String.valueOf(bl ? ChatColor.LIGHT_PURPLE : ""), String.valueOf(bl ? ChatColor.GREEN : ""), String.valueOf(bl ? ChatColor.LIGHT_PURPLE : ""), String.valueOf(bl ? ChatColor.GREEN : "")));
                commandSender.sendMessage(ConditionalCommands.jvmdowngrader$concat$onCommand$2(String.valueOf(bl ? ChatColor.GREEN : ""), String.valueOf(bl ? ChatColor.LIGHT_PURPLE : ""), String.valueOf(bl ? ChatColor.GREEN : ""), String.valueOf(bl ? ChatColor.LIGHT_PURPLE : ""), String.valueOf(bl ? ChatColor.GREEN : "")));
                commandSender.sendMessage(ConditionalCommands.jvmdowngrader$concat$onCommand$5(String.valueOf(bl ? ChatColor.GRAY : "")));
                commandSender.sendMessage(ConditionalCommands.jvmdowngrader$concat$onCommand$6(String.valueOf(bl ? ChatColor.GREEN : "")));
                commandSender.sendMessage(ConditionalCommands.jvmdowngrader$concat$onCommand$7(String.valueOf(bl ? ChatColor.GRAY : "")));
                commandSender.sendMessage(ConditionalCommands.jvmdowngrader$concat$onCommand$8(String.valueOf(bl ? ChatColor.GRAY : "")));
                commandSender.sendMessage(ConditionalCommands.jvmdowngrader$concat$onCommand$9(String.valueOf(bl ? ChatColor.GOLD : "")));
            } else {
                commandSender.sendMessage(ConditionalCommands.jvmdowngrader$concat$onCommand$10(String.valueOf(bl ? ChatColor.GOLD : "")));
                commandSender.sendMessage(ConditionalCommands.jvmdowngrader$concat$onCommand$1(String.valueOf(bl ? ChatColor.GOLD : ""), String.valueOf(bl ? ChatColor.GREEN : "")));
            }
            return false;
        }
        String string2 = stringArray[1];
        Player player = Bukkit.getPlayer((String)stringArray[0]);
        if (player == null || !player.isOnline()) {
            commandSender.sendMessage(ConditionalCommands.jvmdowngrader$concat$onCommand$2(String.valueOf(bl ? ChatColor.GOLD : ""), stringArray[0]));
            return true;
        }
        String string3 = stringArray[2];
        for (Placeholders placeholders : Placeholders.values()) {
            if (!placeholders.getPlaceholder().shouldApply(string3)) continue;
            try {
                string3 = placeholders.getPlaceholder().doSubstitution(string3, player);
            }
            catch (Exception exception) {
                commandSender.sendMessage(ConditionalCommands.jvmdowngrader$concat$onCommand$11(String.valueOf(bl ? ChatColor.GOLD : "")));
                return true;
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 4; i < stringArray.length; ++i) {
            stringBuilder.append(stringArray[i]).append(' ');
        }
        if (!stringArray[3].equals("do")) {
            commandSender.sendMessage(ConditionalCommands.jvmdowngrader$concat$onCommand$12(String.valueOf(bl ? ChatColor.GOLD : "")));
            return true;
        }
        try {
            expression = new Expression(string3);
        }
        catch (Expression$ParseException expression$ParseException) {
            commandSender.sendMessage(ConditionalCommands.jvmdowngrader$concat$onCommand$13(String.valueOf(bl ? ChatColor.GOLD : "")));
            return false;
        }
        switch (string2) {
            case "unless": {
                if (!expression.evaluate()) {
                    this.dispatchCommand(commandSender, stringBuilder.toString());
                    break;
                }
                commandSender.sendMessage(ConditionalCommands.jvmdowngrader$concat$onCommand$3(String.valueOf(bl ? ChatColor.GOLD : ""), stringArray[2]));
                break;
            }
            case "if": {
                if (expression.evaluate()) {
                    this.dispatchCommand(commandSender, stringBuilder.toString());
                    break;
                }
                commandSender.sendMessage(ConditionalCommands.jvmdowngrader$concat$onCommand$4(String.valueOf(bl ? ChatColor.GOLD : ""), stringArray[2]));
                break;
            }
            default: {
                commandSender.sendMessage(ConditionalCommands.jvmdowngrader$concat$onCommand$10(String.valueOf(bl ? ChatColor.GOLD : "")));
                commandSender.sendMessage(ConditionalCommands.jvmdowngrader$concat$onCommand$1(String.valueOf(bl ? ChatColor.GOLD : ""), String.valueOf(bl ? ChatColor.GREEN : "")));
                return false;
            }
        }
        return true;
    }

    private static /* synthetic */ String jvmdowngrader$concat$onCommand$5(String string) {
        return string + "e.g.";
    }

    private static /* synthetic */ String jvmdowngrader$concat$onCommand$12(String string) {
        return string + "[ConditionalCommands] > Command has no action.";
    }

    private static /* synthetic */ String jvmdowngrader$concat$onCommand$4(String string) {
        return string + "  /cc help";
    }

    private /* synthetic */ void dispatchCommand(CommandSender commandSender, @NotNull String string) {
        boolean bl = commandSender instanceof Player;
        Matcher matcher = SPLIT_PATTERN.matcher(string);
        if (!matcher.find()) {
            this.protectedDispatch(commandSender, string);
        } else {
            try {
                int n2;
                do {
                    int n3 = Integer.parseInt(matcher.group(1));
                    int n4 = matcher.end();
                    n2 = !matcher.find() ? string.length() : matcher.start();
                    String string2 = string.substring(n4, n2).trim();
                    Bukkit.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)Matrix.m_x_R0(), () -> this.protectedDispatch(commandSender, string2), (long)n3);
                } while (n2 != string.length());
            }
            catch (NumberFormatException numberFormatException) {
                commandSender.sendMessage(ConditionalCommands.jvmdowngrader$concat$dispatchCommand$1(String.valueOf(bl ? ChatColor.GOLD : "")));
            }
        }
    }

    private static /* synthetic */ String jvmdowngrader$concat$onCommand$3(String string, String string2) {
        return string + "[ConditionalCommands] > Not dispatching command because \"" + string2 + "\" evaluated to true";
    }

    private static /* synthetic */ String jvmdowngrader$concat$protectedDispatch$1(String string) {
        return string + "[ConditionalCommands] > There was a problem trying to run the command.";
    }

    private static /* synthetic */ String jvmdowngrader$concat$onCommand$1(String string) {
        return string + "This command is only available in console.";
    }

    private /* synthetic */ void protectedDispatch(CommandSender commandSender, @NotNull String string) {
        boolean bl = commandSender instanceof Player;
        try {
            commandSender.sendMessage(ConditionalCommands.jvmdowngrader$concat$protectedDispatch$1(String.valueOf(bl ? ChatColor.GOLD : ""), string));
            Bukkit.getServer().dispatchCommand(commandSender, string);
        }
        catch (CommandException commandException) {
            commandSender.sendMessage(ConditionalCommands.jvmdowngrader$concat$protectedDispatch$1(String.valueOf(bl ? ChatColor.GOLD : "")));
        }
    }

    private static /* synthetic */ String jvmdowngrader$concat$onCommand$1(String string, String string2) {
        return string + "[ConditionalCommands] >" + string2 + "   /cc help";
    }

    public void enable() {
        for (Placeholders placeholders : Placeholders.values()) {
            placeholders.getPlaceholder().init((Plugin)Matrix.m_x_R0());
        }
        Objects.requireNonNull(Bukkit.getPluginCommand((String)"coc"), "Command `coc` didn't registered in plugin.yml!").setExecutor((CommandExecutor)this);
    }

    private static /* synthetic */ String jvmdowngrader$concat$onCommand$11(String string) {
        return string + "[ConditionalCommands] > Couldn't process placeholder.";
    }

    private static /* synthetic */ String jvmdowngrader$concat$dispatchCommand$1(String string) {
        return string + "[ConditionalCommands] > Couldn't process delayed command.";
    }

    private static /* synthetic */ String jvmdowngrader$concat$onCommand$13(String string) {
        return string + "[ConditionalCommands] > Couldn't process command (syntax error).";
    }

    private static /* synthetic */ String jvmdowngrader$concat$onCommand$2(String string, String string2, String string3, String string4, String string5) {
        return string + "  /cc <player> if \"" + string2 + "condition" + string3 + "\" do \"" + string4 + "command" + string5 + "\"";
    }

    private static /* synthetic */ String jvmdowngrader$concat$onCommand$3(String string) {
        return string + "--------=ConditionalCommands=--------";
    }

    private static /* synthetic */ String jvmdowngrader$concat$onCommand$6(String string) {
        return string + "  /cc konsolas unless -ping->100|-tps-<10.0 do kick konsolas";
    }

    private static /* synthetic */ String jvmdowngrader$concat$onCommand$1(String string, String string2, String string3, String string4, String string5) {
        return string + "  /cc <player> unless \"" + string2 + "condition" + string3 + "\" do \"" + string4 + "command" + string5 + "\"";
    }

    private static /* synthetic */ String jvmdowngrader$concat$protectedDispatch$1(String string, String string2) {
        return string + "[ConditionalCommands] > Dispatching command \"" + string2 + "\"";
    }

    private static /* synthetic */ String jvmdowngrader$concat$onCommand$2(String string, String string2) {
        return string + "[ConditionalCommands] > Not dispatching command because " + string2 + " is not online...";
    }

    private static /* synthetic */ String jvmdowngrader$concat$onCommand$2(String string) {
        return string + "[ConditionalCommands] > Incorrect number of arguments.";
    }

    private static /* synthetic */ String jvmdowngrader$concat$onCommand$9(String string) {
        return string + "-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-";
    }

    private static /* synthetic */ String jvmdowngrader$concat$onCommand$10(String string) {
        return string + "[ConditionalCommands] > Incorrect subcommand.";
    }

    private static /* synthetic */ String jvmdowngrader$concat$onCommand$8(String string) {
        return string + "For debug information, enable dev mode in the configuration file. ";
    }

    private static /* synthetic */ String jvmdowngrader$concat$onCommand$4(String string, String string2) {
        return string + "[ConditionalCommands] > Not dispatching command because \"" + string2 + "\" evaluated to false";
    }
}

