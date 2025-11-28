//package eapli.shodrone.figures.application;
//
//import eapli.shodrone.figures.dto.FigureDto;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import java.io.ByteArrayInputStream;
//import java.util.List;
//
//import static org.assertj.core.api.Assertions.assertThat;
//import static org.mockito.Mockito.*;
//
//class ObtainCatalogControllerTest {
//
//    private FigureService mockFigureService;
//    private CategoryService mockCategoryService;
//    private ObtainCatalogController controller;
//
//    @BeforeEach
//    void setUp() {
//        mockFigureService = mock(FigureService.class);
//        mockCategoryService = mock(CategoryService.class);
//        controller = new ObtainCatalogController(mockFigureService, mockCategoryService);
//    }
//
//    @Test
//    void obtainCatalog_ShouldReturnCatalog_WhenServiceReturnsFigures() {
//        // Arrange
//        FigureDto dto = new FigureDto(
//                1L,
//                1L,
//                "Descrição teste",
//                1L,
//                "Categoria teste",
//                List.of("tag1", "tag2"),
//                new ByteArrayInputStream("code".getBytes()),
//                false
//        );
//
//        when(mockFigureService.obtainCatalog()).thenReturn(List.of(dto));
//
//        // Act
//        Iterable<FigureDto> result = controller.obtainCatalog();
//
//        // Assert
//        assertThat(result).isNotNull();
//        assertThat(result).isNotEmpty();
//        assertThat(result.iterator().next().getId()).isEqualTo(1L);
//        verify(mockFigureService, times(1)).obtainCatalog();
//    }
//
//    @Test
//    void obtainCatalog_ShouldReturnEmptyList_WhenServiceThrowsException() {
//        // Arrange
//        when(mockFigureService.obtainCatalog()).thenThrow(new RuntimeException("Erro simulado"));
//
//        // Act
//        Iterable<FigureDto> result = controller.obtainCatalog();
//
//        // Assert
//        assertThat(result).isNotNull();
//        assertThat(result).isEmpty();
//        verify(mockFigureService, times(1)).obtainCatalog();
//    }
//
//    @Test
//    void obtainCatalog_ShouldCallServiceOnlyOnce() {
//        // Arrange
//        when(mockFigureService.obtainCatalog()).thenReturn(List.of());
//
//        // Act
//        controller.obtainCatalog();
//
//        // Assert
//        verify(mockFigureService, times(1)).obtainCatalog();
//        verifyNoMoreInteractions(mockFigureService);
//    }
//}
