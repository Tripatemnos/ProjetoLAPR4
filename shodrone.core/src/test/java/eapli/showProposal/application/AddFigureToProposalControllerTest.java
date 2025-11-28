//package eapli.showProposal.application;
//
//import eapli.shodrone.figures.domain.Figure;
//import eapli.shodrone.showproposal.domain.ShowProposal;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//class ShowProposalTest {
//
//    private ShowProposal proposal;
//    private Figure figureA;
//    private Figure figureB;
//
//    @BeforeEach
//    void setUp() {
//        proposal = new ShowProposal(/* parâmetros necessários */);
//        figureA = new Figure(/* parâmetros necessários */);
//        figureB = new Figure(/* parâmetros necessários */);
//    }
//
//    @Test
//    void shouldAddActiveFigureSuccessfully() {
//        boolean result = proposal.canAddFigure(figureA);
//        assertTrue(result);
//        proposal.addFigure(figureA);
//        assertEquals(1, proposal.figures().size());
//    }
//
//    @Test
//    void shouldNotAddSameFigureConsecutively() {
//        proposal.addFigure(figureA);
//        boolean result = proposal.canAddFigure(figureA);
//        assertFalse(result);
//    }
//
//    @Test
//    void shouldAddSameFigureInNonConsecutivePositions() {
//        proposal.addFigure(figureA);
//        proposal.addFigure(figureB);
//        boolean result = proposal.canAddFigure(figureA);
//        assertTrue(result);
//    }
//
//    @Test
//    void shouldNotAddInactiveFigure() {
//        figureA.deactivate();
//        boolean result = proposal.canAddFigure(figureA);
//        assertFalse(result);
//    }
//
//    @Test
//    void shouldNotAllowAddWhenProposalNotDraft() {
//        proposal.markAsSimulated(); // alterar estado para não DRAFT
//        boolean result = proposal.canAddFigure(figureA);
//        assertFalse(result);
//    }
//}