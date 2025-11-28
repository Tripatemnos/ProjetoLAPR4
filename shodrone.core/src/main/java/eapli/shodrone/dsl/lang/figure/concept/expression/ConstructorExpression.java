package eapli.shodrone.dsl.lang.figure.concept.expression;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import eapli.shodrone.dsl.lang.figure.ModelingException;
import eapli.shodrone.dsl.lang.figure.concept.Expression;
import eapli.shodrone.dsl.lang.figure.concept.ExpressionType;

@AllArgsConstructor
@NoArgsConstructor
@Getter
public class ConstructorExpression implements Expression {

    private Expression[] arguments;


    @Override
    public ExpressionType resultType() {
        return ExpressionType.CONSTRUCTOR;
    }

    @Override
    public Object result() {
        return arguments;
    }

    @Override
    public Expression addition(Expression e) throws ModelingException {
        if (!(e instanceof NumericExpression numericExpression)) {
            Expression.throwModelingException("sum", this.resultType(), e.resultType());
        }
        throw new ModelingException("Cannot operate on constructor expression!");
    }

    @Override
    public Expression subtraction(Expression e) throws ModelingException {
        if (!(e instanceof NumericExpression numericExpression)) {
            Expression.throwModelingException("subtraction", this.resultType(), e.resultType());
        }
        throw new ModelingException("Cannot operate on constructor expression!");
    }

    @Override
    public Expression multiplication(Expression e) throws ModelingException {
        if (!(e instanceof NumericExpression numericExpression)) {
            Expression.throwModelingException("multiplication", this.resultType(), e.resultType());
        }
        throw new ModelingException("Cannot operate on constructor expression!");
    }

    @Override
    public Expression division(Expression e) throws ModelingException {
        if (!(e instanceof NumericExpression numericExpression)) {
            Expression.throwModelingException("division", this.resultType(), e.resultType());
        }
        throw new ModelingException("Cannot operate on constructor expression!");
    }

    @Override
    public Expression plus() throws ModelingException {
        throw new ModelingException("Cannot operate on constructor expression!");
    }

    @Override
    public Expression minus() throws ModelingException {
        throw new ModelingException("Cannot operate on constructor expression!");
    }

    @Override
    public Expression inc() throws ModelingException {
        throw new ModelingException("Cannot operate on constructor expression!");
    }

    @Override
    public Expression dec() throws ModelingException {
        throw new ModelingException("Cannot operate on constructor expression!");
    }
}
