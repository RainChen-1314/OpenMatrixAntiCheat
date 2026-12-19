package me.rerere.matrix.commands.condition;

public abstract class Expression$NonTerminal implements Expression$BooleanExpression {
   public Expression$BooleanExpression right;
   public Expression$BooleanExpression left;

   public void setRight(Expression$BooleanExpression var1) {
      this.right = var1;
   }

   public void setLeft(Expression$BooleanExpression var1) {
      this.left = var1;
   }
}
