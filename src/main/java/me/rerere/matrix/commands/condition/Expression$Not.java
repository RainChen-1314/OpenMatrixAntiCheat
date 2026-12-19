package me.rerere.matrix.commands.condition;

import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class Expression$Not extends Expression$NonTerminal {
   @NotNull
   @Override
   public Object interpret() {
      return !(Boolean)this.left.interpret();
   }

   public void setChild(Expression$BooleanExpression var1) {
      this.setLeft(var1);
   }

   @Override
   public String toString() {
      return String.format("!%s", this.left);
   }

   @Override
   public void setRight(Expression$BooleanExpression var1) {
      throw new UnsupportedOperationException();
   }
}
