// Generated from D:/IdeaProjects/sem4pi-2024-2025-sem4pi_2024_2025_g43_v3/shodrone.integrations.plugin.dsl/src/main/antlr/shodrone/Integrations/plugins/dsl/Drone/Drone.g4 by ANTLR 4.13.2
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
	 * Visit a parse tree produced by {@link DroneParser#version_stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVersion_stmt(DroneParser.Version_stmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneParser#type_section}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType_section(DroneParser.Type_sectionContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneParser#type_description}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType_description(DroneParser.Type_descriptionContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneParser#description}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDescription(DroneParser.DescriptionContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(DroneParser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneParser#declaration_stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaration_stmt(DroneParser.Declaration_stmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneParser#type_spec}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType_spec(DroneParser.Type_specContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneParser#command_stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCommand_stmt(DroneParser.Command_stmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneParser#arguments}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArguments(DroneParser.ArgumentsContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression(DroneParser.ExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneParser#array_of_positions}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArray_of_positions(DroneParser.Array_of_positionsContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneParser#coordinate_literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCoordinate_literal(DroneParser.Coordinate_literalContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneParser#term}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTerm(DroneParser.TermContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneParser#literal_value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLiteral_value(DroneParser.Literal_valueContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneParser#unit}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnit(DroneParser.UnitContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneParser#float_val}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFloat_val(DroneParser.Float_valContext ctx);
	/**
	 * Visit a parse tree produced by {@link DroneParser#int_val}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInt_val(DroneParser.Int_valContext ctx);
}