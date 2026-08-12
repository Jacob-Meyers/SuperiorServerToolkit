package com.jeyers.sstkit;

import com.jeyers.sstkit.admin.*;
import com.jeyers.sstkit.admin.CommandsListCommand;
import com.jeyers.sstkit.admin_target_player.HealCommand;
import com.jeyers.sstkit.admin_target_player.ReadPlayerTransformCommand;
import com.jeyers.sstkit.admin_target_player.VPNCheckCommand;
import com.jeyers.sstkit.economy.*;
import com.jeyers.sstkit.player_used.HomeCommand;
import com.jeyers.sstkit.player_used.TPACommand;
import com.jeyers.sstkit.player_used.VoteCommand;
import com.jeyers.sstkit.sepcat_warp.WarpCommand;
import com.jeyers.sstkit.sepcat_warp.WarpCreateCommand;
import com.jeyers.sstkit.sepcat_warp.WarpListCommand;
import com.jeyers.sstkit.sepcat_warp.WarpRemoveCommand;
import com.jeyers.sstkit.server_stats.CPUUsageCommand;
import com.jeyers.sstkit.server_stats.MemoryUsageCommand;
import com.jeyers.sstkit.server_stats.PlayerListCommand;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Commands {
    private static final List<String> registeredCommands = new ArrayList<>();

    public static void registerAll(JavaPlugin plugin, CommandRegistry registry) {
        registry.register("sstkitcommands", new CommandsListCommand()); registeredCommands.add("sstkitcommands");
        registry.register("sstkitreload", new ReloadConfigCommand(plugin)); registeredCommands.add("sstkitreload");
        registry.register("readptransform", new ReadPlayerTransformCommand()); registeredCommands.add("readptransform");
        registry.register("broadcastmsg", new BroadcastCommand()); registeredCommands.add("broadcastmsg");
        registry.register("kickuntilrestart", new KickUntilRestartCommand()); registeredCommands.add("kickuntilrestart");
        registry.register("kickuntilrestartclear", new KickUntilRestartClearCommand()); registeredCommands.add("kickuntilrestartclear");
        registry.register("fly", new FlyCommand()); registeredCommands.add("fly");
        registry.register("ghost", new GhostCommand()); registeredCommands.add("ghost");

        registry.register("warpcreate", new WarpCreateCommand(plugin)); registeredCommands.add("warpcreate");
        registry.register("warpremove", new WarpRemoveCommand(plugin)); registeredCommands.add("warpremove");
        registry.register("warplist", new WarpListCommand(plugin)); registeredCommands.add("warplist");
        registry.register("warp", new WarpCommand(plugin)); registeredCommands.add("warp");

        registry.register("memoryusage", new MemoryUsageCommand()); registeredCommands.add("memoryusage");
        registry.register("cpuusage", new CPUUsageCommand()); registeredCommands.add("cpuusage");
        registry.register("heal", new HealCommand()); registeredCommands.add("heal");
        registry.register("list", new PlayerListCommand(plugin)); registeredCommands.add("list");

        registry.register("invsee", new InvSeeCommand()); registeredCommands.add("invsee");
        registry.register("invincible", new InvincibleCommand()); registeredCommands.add("invincible");
        registry.register("vpncheck", new VPNCheckCommand(plugin)); registeredCommands.add("vpncheck");
        registry.register("tempban", new TempBanCommand(plugin)); registeredCommands.add("tempban");
        registry.register("vote", new VoteCommand(plugin)); registeredCommands.add("vote");

        TPACommand tpaCommand = new TPACommand();
        registry.register("tpa", tpaCommand); registeredCommands.add("tpa");
        registry.register("tpyes", tpaCommand); registeredCommands.add("tpyes");
        registry.register("tpno", tpaCommand); registeredCommands.add("tpno");

        registry.register("sethome", new SetHomeCommand(plugin)); registeredCommands.add("sethome");
        registry.register("home", new HomeCommand(plugin)); registeredCommands.add("home");

        registry.register("balance", new ViewBalanceCommand((SupToolkit) plugin)); registeredCommands.add("balance");
        registry.register("addmoney", new AddMoneyCommand((SupToolkit) plugin)); registeredCommands.add("addmoney");
        registry.register("pay", new PayMoneyCommand((SupToolkit) plugin)); registeredCommands.add("pay");
        registry.register("sell", new SellCommand((SupToolkit) plugin)); registeredCommands.add("sell");
        registry.register("trade", new TradeCommand((SupToolkit) plugin)); registeredCommands.add("trade");
    }

    public static List<String> getRegisteredCommands() {
        return Collections.unmodifiableList(registeredCommands);
    }
}