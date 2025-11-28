package eapli.shodrone.dsl.lang.figure.concept.expression;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import eapli.shodrone.dsl.lang.figure.ModelingException;
import eapli.shodrone.dsl.lang.figure.concept.Expression;
import eapli.shodrone.dsl.lang.figure.concept.ExpressionType;
import eapli.shodrone.dsl.lang.figure.concept.primitive.Distance;
import eapli.shodrone.dsl.lang.figure.concept.primitive.Velocity;

@AllArgsConstructor
@NoArgsConstructor
public class NumericExpression implements Expression {

    private double value;


    public Distance asDistance(String name) {
        return new Distance(name, value);
    }

    public Velocity asVelocity(String name) {
        return new Velocity(name, value);
    }


    @Override
    public ExpressionType resultType() {
        return ExpressionType.NUMBER;
    }

    @Override
    public Object result() {
        return value;
    }

    @Override
    public Expression addition(Expression e) throws ModelingException {
        if (e instanceof NumericExpression numericExpression) {
            return new NumericExpression(this.value + numericExpression.value);
        }
        Expression.throwModelingException("sum", this.resultType(), e.resultType());
        return null;
    }

    @Override
    public Expression subtraction(Expression e) throws ModelingException {
        if (e instanceof NumericExpression numericExpression) {
            return new NumericExpression(this.value - numericExpression.value);
        }
        Expression.throwModelingException("subtracting", this.resultType(), e.resultType());
        return null;
    }

    @Override
    public Expression multiplication(Expression e) throws ModelingException {
        if (e instanceof NumericExpression numericExpression) {
            return new NumericExpression(this.value * numericExpression.value);
        }
        Expression.throwModelingException("multiplication", this.resultType(), e.resultType());
        return null;
    }

    @Override
    public Expression division(Expression e) throws ModelingException {
        if (e instanceof NumericExpression numericExpression) {
            return new NumericExpression(this.value / numericExpression.value);
        }
        Expression.throwModelingException("division", this.resultType(), e.resultType());
        return null;
    }

    @Override
    public Expression plus() throws ModelingException {
        return new NumericExpression(value);
    }

    @Override
    public Expression minus() throws ModelingException {
        return new NumericExpression(-value);
    }

    @Override
    public Expression inc() {
        return new NumericExpression(value + 1);
    }

    @Override
    public Expression dec() {
        return new NumericExpression(value - 1);
    }

    public double asDouble() {
        return value;
    }
}
