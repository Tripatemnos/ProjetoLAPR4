package eapli.shodrone.dsl.lang.figure.concept.expression;

import lombok.AllArgsConstructor;
import lombok.Getter;
import eapli.shodrone.dsl.lang.figure.ModelingException;
import eapli.shodrone.dsl.lang.figure.concept.Expression;
import eapli.shodrone.dsl.lang.figure.concept.ExpressionType;
import eapli.shodrone.dsl.lang.figure.concept.Variable;

@AllArgsConstructor
public class VariableExpression implements Expression {
    @Getter
    private Variable variable;

    @Override
    public ExpressionType resultType() {
        return ExpressionType.VARIABLE;
    }

    @Override
    public Object result() {
        return variable;
    }

    @Override
    public Expression addition(Expression e) throws ModelingException {
        throw new ModelingException("Cannot operate on variable expression!");
    }

    @Override
    public Expression subtraction(Expression e) throws ModelingException {
        throw new ModelingException("Cannot operate on variable expression!");
    }

    @Override
    public Expression multiplication(Expression e) throws ModelingException {
        throw new ModelingException("Cannot operate on variable expression!");
    }

    @Override
    public Expression division(Expression e) throws ModelingException {
        throw new ModelingException("Cannot operate on variable expression!");
    }

    @Override
    public Expression plus() throws ModelingException {
        throw new ModelingException("Cannot operate on variable expression!");
    }

    @Override
    public Expression minus() throws ModelingException {
        throw new ModelingException("Cannot operate on variable expression!");
    }

    @Override
    public Expression inc() throws ModelingException {
        throw new ModelingException("Cannot operate on variable expression!");
    }

    @Override
    public Expression dec() throws ModelingException {
        throw new ModelingException("Cannot operate on variable expression!");
    }
}
