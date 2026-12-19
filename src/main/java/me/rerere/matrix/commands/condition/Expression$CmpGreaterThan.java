package me.rerere.matrix.commands.condition;

import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class Expression$CmpGreaterThan extends Expression$NonTerminal {
   @NotNull
   @Override
   public Object interpret() {
      double var1 = (Double)this.left.interpret();
      double var3 = (Double)this.right.interpret();
      return var1 > var3;
   }

   @Override
   public String toString() {
      return String.format("(%s > %s)", this.left, this.right);
   }
}
