package me.rerere.matrix.commands.condition;

import me.rerere.matrix.commands.condition.placeholders.Placeholder;
import me.rerere.matrix.commands.condition.placeholders.PlaceholderChance;
import me.rerere.matrix.commands.condition.placeholders.PlaceholderLagPoint;
import me.rerere.matrix.commands.condition.placeholders.PlaceholderMatrixVL;
import me.rerere.matrix.commands.condition.placeholders.PlaceholderPerm;
import me.rerere.matrix.commands.condition.placeholders.PlaceholderPing;
import me.rerere.matrix.commands.condition.placeholders.PlaceholderPlayerCount;
import me.rerere.matrix.commands.condition.placeholders.PlaceholderTPS;
import me.rerere.matrix.commands.condition.placeholders.PlaceholderTimeOnline;
import me.rerere.matrix.commands.condition.placeholders.PlaceholderUptime;

public enum Placeholders {
   PERM(new PlaceholderPerm()),
   PLAYER_COUNT(new PlaceholderPlayerCount()),
   LAG_POINT(new PlaceholderLagPoint()),
   CHANCE(new PlaceholderChance()),
   PING(new PlaceholderPing()),
   UPTIME(new PlaceholderUptime()),
   TPS(new PlaceholderTPS()),
   VL(new PlaceholderMatrixVL()),
   TIME_ONLINE(new PlaceholderTimeOnline());

   private final Placeholder placeholder;

   public Placeholder getPlaceholder() {
      return this.placeholder;
   }
}
