package me.rerere.matrix.commands.condition;

import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class Expression$And extends Expression$NonTerminal {
   @Override
   public String toString() {
      return String.format("(%s & %s)", this.left, this.right);
   }

   @NotNull
   @Override
   public Object interpret() {
      boolean var1 = (Boolean)this.left.interpret();
      boolean var2 = (Boolean)this.right.interpret();
      return var1 && var2;
   }
}
