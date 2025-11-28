//package eapli.shodrone.figures.application;
//
//import eapli.shodrone.figures.domain.Figure;
//import eapli.shodrone.figures.dto.CreateFigureDto;
//import eapli.shodrone.figures.dto.FigureDto;
//import eapli.shodrone.figures.repositories.FigureRepository;
//import eapli.shodrone.infrastructure.persistence.RepositoryFactory;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.MockitoAnnotations;
//
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.List;
//import java.util.Optional;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.*;
//
//class FigureServiceTest {
//
//    @Mock
//    private FigureRepository figureRepository;
//
//    @Mock
//    private RepositoryFactory repositoryFactory;
//
//    @Mock
//    private FigureMapper figureMapper;
//
//    @InjectMocks
//    private FigureService figureService;
//
//    private Figure mockFigure;
//    private FigureDto mockFigureDto;
//    private CreateFigureDto mockCreateFigureDto;
//
//    @BeforeEach
//    void setUp() {
//        MockitoAnnotations.openMocks(this);
//
//        // Mock do repositoryFactory.figure() para retornar o figureRepository mockado
//        when(repositoryFactory.figure()).thenReturn(figureRepository);
//
//        // Inicializa o serviço manualmente para garantir que o repositoryFactory é usado
//        figureService = new FigureService(repositoryFactory, figureMapper);
//
//        // Cria figura de teste
//        mockFigure = mock(Figure.class);
//        mockFigureDto = new FigureDto();
//        mockFigureDto.setId(1L);
//
//        mockCreateFigureDto = new CreateFigureDto();
//
//        // Configura comportamento do mapper
//        when(figureMapper.toDto(any(Figure.class))).thenReturn(mockFigureDto);
//        when(figureMapper.toEntityFromCreate(any(CreateFigureDto.class))).thenReturn(mockFigure);
//    }
//
//    @Test
//    void obtainCatalog_ShouldReturnListOfActiveFigures() {
//        // Arrange
//        List<Figure> figures = Arrays.asList(mockFigure, mockFigure);
//        when(figureRepository.findAllActiveNotDecommissioned()).thenReturn(figures);
//
//        // Act
//        Iterable<FigureDto> result = figureService.obtainCatalog();
//
//        // Assert
//        assertNotNull(result);
//        List<FigureDto> resultList = new ArrayList<>();
//        result.forEach(resultList::add);
//        assertEquals(2, resultList.size());
//        verify(figureRepository).findAllActiveNotDecommissioned();
//        verify(figureMapper, times(2)).toDto(any(Figure.class));
//    }
//
//    @Test
//    void obtainCatalog_WithEmptyRepository_ShouldReturnEmptyList() {
//        // Arrange
//        when(figureRepository.findAllActiveNotDecommissioned()).thenReturn(new ArrayList<>());
//
//        // Act
//        Iterable<FigureDto> result = figureService.obtainCatalog();
//
//        // Assert
//        assertNotNull(result);
//        List<FigureDto> resultList = new ArrayList<>();
//        result.forEach(resultList::add);
//        assertEquals(0, resultList.size());
//        verify(figureRepository).findAllActiveNotDecommissioned();
//        verify(figureMapper, never()).toDto(any(Figure.class));
//    }
//
//    @Test
//    void searchFigure_ShouldReturnMatchingFigures() {
//        // Arrange
//        String searchTerm = "test";
//        List<Figure> figures = Arrays.asList(mockFigure, mockFigure);
//        when(figureRepository.findBySearchTerm(searchTerm)).thenReturn(figures);
//
//        // Act
//        Iterable<FigureDto> result = figureService.searchFigure(searchTerm);
//
//        // Assert
//        assertNotNull(result);
//        List<FigureDto> resultList = new ArrayList<>();
//        result.forEach(resultList::add);
//        assertEquals(2, resultList.size());
//        verify(figureRepository).findBySearchTerm(searchTerm);
//        verify(figureMapper, times(2)).toDto(any(Figure.class));
//    }
//
//    @Test
//    void searchFigure_WithNoMatches_ShouldReturnEmptyList() {
//        // Arrange
//        String searchTerm = "nonexistent";
//        when(figureRepository.findBySearchTerm(searchTerm)).thenReturn(new ArrayList<>());
//
//        // Act
//        Iterable<FigureDto> result = figureService.searchFigure(searchTerm);
//
//        // Assert
//        assertNotNull(result);
//        List<FigureDto> resultList = new ArrayList<>();
//        result.forEach(resultList::add);
//        assertEquals(0, resultList.size());
//        verify(figureRepository).findBySearchTerm(searchTerm);
//        verify(figureMapper, never()).toDto(any(Figure.class));
//    }
//
//    @Test
//    void decommissionFigure_ShouldDecommissionAndReturnFigure() {
//        // Arrange
//        String figureId = "Máquina";
//        when(figureRepository.ofIdentity(figureId)).thenReturn(Optional.of(mockFigure));
//        when(figureRepository.save(mockFigure)).thenReturn(mockFigure);
//
//        // Act
//        FigureDto result = figureService.decommissionFigure(figureId);
//
//        // Assert
//        assertNotNull(result);
//        verify(figureRepository).ofIdentity(figureId);
//        verify(mockFigure).decommission();
//        verify(figureRepository).save(mockFigure);
//        verify(figureMapper).toDto(mockFigure);
//    }
//
//    @Test
//    void decommissionFigure_WithNonExistingId_ShouldThrowIllegalArgumentException() {
//        // Arrange
//        String figureId = "Campo";
//        when(figureRepository.ofIdentity(figureId)).thenReturn(Optional.empty());
//
//        // Act & Assert
//        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
//                () -> figureService.decommissionFigure(figureId));
//        assertEquals("No user found!", exception.getMessage());
//        verify(figureRepository).ofIdentity(figureId);
//        verify(mockFigure, never()).decommission();
//        verify(figureRepository, never()).save(any(Figure.class));
//    }
//
//    @Test
//    void decommissionFigure_WithDecommissionError_ShouldThrowAssertionError() {
//        // Arrange
//        String figureId = "Bola";
//        when(figureRepository.ofIdentity(figureId)).thenReturn(Optional.of(mockFigure));
//        doThrow(new RuntimeException("Cannot decommission")).when(mockFigure).decommission();
//
//        // Act & Assert
//        AssertionError exception = assertThrows(AssertionError.class,
//                () -> figureService.decommissionFigure(figureId));
//        assertEquals("Figure cannot be decommissioned!", exception.getMessage());
//        verify(figureRepository).ofIdentity(figureId);
//        verify(mockFigure).decommission();
//        verify(figureRepository, never()).save(any(Figure.class));
//    }
//
//    @Test
//    void createFigure_ShouldCreateAndReturnFigure() {
//        // Arrange
//        when(figureRepository.save(mockFigure)).thenReturn(mockFigure);
//
//        // Act
//        FigureDto result = figureService.createFigure(mockCreateFigureDto);
//
//        // Assert
//        assertNotNull(result);
//        verify(figureMapper).toEntityFromCreate(mockCreateFigureDto);
//        verify(figureRepository).save(mockFigure);
//        verify(figureMapper).toDto(mockFigure);
//    }
//
//    @Test
//    void createFigure_WithSaveError_ShouldThrowIllegalArgumentException() {
//        // Arrange
//        when(figureRepository.save(mockFigure)).thenReturn(null);
//
//        // Act & Assert
//        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
//                () -> figureService.createFigure(mockCreateFigureDto));
//        assertEquals("Figure could not be created!", exception.getMessage());
//        verify(figureMapper).toEntityFromCreate(mockCreateFigureDto);
//        verify(figureRepository).save(mockFigure);
//        verify(figureMapper, never()).toDto(any(Figure.class));
//    }
//}