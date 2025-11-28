package eapli.shodrone.dsl.lang.figure.concept;

import eapli.shodrone.dsl.lang.figure.ModelingException;

public interface Expression {

    ExpressionType resultType();

    Object result();

    Expression addition(Expression e) throws ModelingException;
    Expression subtraction(Expression e) throws ModelingException;

    Expression multiplication(Expression e)throws ModelingException;

    Expression division(Expression e)throws ModelingException;

    Expression plus() throws ModelingException;

    Expression minus() throws ModelingException;

    Expression inc()  throws ModelingException;

    Expression dec()  throws ModelingException;


    static void throwModelingException(String operation, ExpressionType thisType, ExpressionType otherType) throws ModelingException {
        throw new ModelingException(String.format("Cannot perform \"%s\" with \"%s\" and \"%s\"!", operation, thisType, otherType));
    }


}
