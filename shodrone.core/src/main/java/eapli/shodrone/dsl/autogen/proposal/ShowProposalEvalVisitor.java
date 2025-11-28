// Generated from C:/LAPR4/sem4pi-2024-2025-sem4pi_2024_2025_g43/docs/Sprint3/LPROG_Gramaticas/ShowProposalEval.g4 by ANTLR 4.13.2
package eapli.shodrone.dsl.autogen.proposal;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link ShowProposalEvalParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface ShowProposalEvalVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link ShowProposalEvalParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(ShowProposalEvalParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalEvalParser#header}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHeader(ShowProposalEvalParser.HeaderContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalEvalParser#email_body}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEmail_body(ShowProposalEvalParser.Email_bodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalEvalParser#attatchements}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAttatchements(ShowProposalEvalParser.AttatchementsContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalEvalParser#attachements}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAttachements(ShowProposalEvalParser.AttachementsContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalEvalParser#drones}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDrones(ShowProposalEvalParser.DronesContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalEvalParser#droneList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDroneList(ShowProposalEvalParser.DroneListContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalEvalParser#drone}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDrone(ShowProposalEvalParser.DroneContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalEvalParser#figures}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFigures(ShowProposalEvalParser.FiguresContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalEvalParser#figureList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFigureList(ShowProposalEvalParser.FigureListContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalEvalParser#figure}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFigure(ShowProposalEvalParser.FigureContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalEvalParser#attribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAttribute(ShowProposalEvalParser.AttributeContext ctx);
}