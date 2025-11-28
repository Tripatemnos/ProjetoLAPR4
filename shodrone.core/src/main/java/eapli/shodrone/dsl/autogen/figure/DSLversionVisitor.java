// Generated from C:/Users/gonca/Downloads/sem4pi-2024-2025-sem4pi_2024_2025_g43/sem4pi-2024-2025-sem4pi_2024_2025_g43/docs/Sprint3/LPROG_Gramaticas/DSLversion.g4 by ANTLR 4.13.2
package eapli.shodrone.dsl.autogen.figure;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link DSLversionParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface DSLversionVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link DSLversionParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(DSLversionParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLversionParser#header}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHeader(DSLversionParser.HeaderContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLversionParser#actions}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitActions(DSLversionParser.ActionsContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLversionParser#declaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaration(DSLversionParser.DeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLversionParser#simpleAction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSimpleAction(DSLversionParser.SimpleActionContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLversionParser#declarationWithAssignment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclarationWithAssignment(DSLversionParser.DeclarationWithAssignmentContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLversionParser#constructorDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstructorDeclaration(DSLversionParser.ConstructorDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLversionParser#assignment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignment(DSLversionParser.AssignmentContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLversionParser#methods}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethods(DSLversionParser.MethodsContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLversionParser#objectMethod}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectMethod(DSLversionParser.ObjectMethodContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLversionParser#bareMethod}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBareMethod(DSLversionParser.BareMethodContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLversionParser#afterBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAfterBlock(DSLversionParser.AfterBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLversionParser#beforeBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBeforeBlock(DSLversionParser.BeforeBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLversionParser#groupBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGroupBlock(DSLversionParser.GroupBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLversionParser#groups}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGroups(DSLversionParser.GroupsContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLversionParser#statementList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatementList(DSLversionParser.StatementListContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLversionParser#pause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPause(DSLversionParser.PauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLversionParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType(DSLversionParser.TypeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code minExpression}
	 * labeled alternative in {@link DSLversionParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMinExpression(DSLversionParser.MinExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code nullExpression}
	 * labeled alternative in {@link DSLversionParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNullExpression(DSLversionParser.NullExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code atomic}
	 * labeled alternative in {@link DSLversionParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAtomic(DSLversionParser.AtomicContext ctx);
	/**
	 * Visit a parse tree produced by the {@code incExpression}
	 * labeled alternative in {@link DSLversionParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIncExpression(DSLversionParser.IncExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code decExpression}
	 * labeled alternative in {@link DSLversionParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDecExpression(DSLversionParser.DecExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code multExpression}
	 * labeled alternative in {@link DSLversionParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMultExpression(DSLversionParser.MultExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code divExpression}
	 * labeled alternative in {@link DSLversionParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDivExpression(DSLversionParser.DivExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code plusExpression}
	 * labeled alternative in {@link DSLversionParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPlusExpression(DSLversionParser.PlusExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code negateExpression}
	 * labeled alternative in {@link DSLversionParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNegateExpression(DSLversionParser.NegateExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expressionNumber}
	 * labeled alternative in {@link DSLversionParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionNumber(DSLversionParser.ExpressionNumberContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expressionPI}
	 * labeled alternative in {@link DSLversionParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionPI(DSLversionParser.ExpressionPIContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expressionColor}
	 * labeled alternative in {@link DSLversionParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionColor(DSLversionParser.ExpressionColorContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expressionIdentifier}
	 * labeled alternative in {@link DSLversionParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionIdentifier(DSLversionParser.ExpressionIdentifierContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expressionTuple}
	 * labeled alternative in {@link DSLversionParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionTuple(DSLversionParser.ExpressionTupleContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expressionPrimary}
	 * labeled alternative in {@link DSLversionParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionPrimary(DSLversionParser.ExpressionPrimaryContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLversionParser#method}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethod(DSLversionParser.MethodContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expressionArgument}
	 * labeled alternative in {@link DSLversionParser#arguments}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionArgument(DSLversionParser.ExpressionArgumentContext ctx);
	/**
	 * Visit a parse tree produced by the {@code atomicArgument}
	 * labeled alternative in {@link DSLversionParser#arguments}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAtomicArgument(DSLversionParser.AtomicArgumentContext ctx);
	/**
	 * Visit a parse tree produced by the {@code noArgs}
	 * labeled alternative in {@link DSLversionParser#arguments}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNoArgs(DSLversionParser.NoArgsContext ctx);
}