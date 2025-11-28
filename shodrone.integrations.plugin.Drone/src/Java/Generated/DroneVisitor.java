// Generated from D:/IdeaProjects/sem4pi-2024-2025-sem4pi_2024_2025_g43_v3/shodrone.integrations.plugin.Drone/src/Grammar/Drone.g4 by ANTLR 4.13.2
package Generated;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link DroneParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface DroneVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link DroneParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(DroneParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneParser#versionHeader}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVersionHeader(DroneParser.VersionHeaderContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneParser#versionNumber}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVersionNumber(DroneParser.VersionNumberContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneParser#typeDescription}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTypeDescription(DroneParser.TypeDescriptionContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneParser#description}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDescription(DroneParser.DescriptionContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneParser#variableDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableDeclaration(DroneParser.VariableDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneParser#instruction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInstruction(DroneParser.InstructionContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression(DroneParser.ExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneParser#arithmetic}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArithmetic(DroneParser.ArithmeticContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneParser#term}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTerm(DroneParser.TermContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneParser#factor}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFactor(DroneParser.FactorContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneParser#point}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPoint(DroneParser.PointContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneParser#arrayOfPoints}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayOfPoints(DroneParser.ArrayOfPointsContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneParser#number}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumber(DroneParser.NumberContext ctx);
}