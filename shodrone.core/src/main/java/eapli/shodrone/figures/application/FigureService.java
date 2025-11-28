package eapli.shodrone.figures.application;

import eapli.shodrone.figures.domain.Figure;
import eapli.shodrone.figures.domain.FigureID;
import eapli.shodrone.figures.dto.CreateFigureDto;
import eapli.shodrone.figures.dto.FigureDto;
import eapli.shodrone.figures.repositories.FigureRepository;
import eapli.shodrone.infrastructure.persistence.RepositoryFactory;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class FigureService {

    private final FigureRepository figureRepository;
    private final FigureMapper mapper;

    @Autowired
    public FigureService(RepositoryFactory factory, FigureMapper mapper) {
        figureRepository = factory.figure();
        this.mapper = mapper;
    }

    public Iterable<FigureDto> obtainCatalog() {
        Iterable<Figure> figures = figureRepository.findAllActiveNotDecommissioned();
        List<FigureDto> result = new ArrayList<>();
        for (Figure figure : figures) {
            result.add(mapper.toDto(figure));
        }
        return result;
    }

    public Iterable<FigureDto> searchFigure(String searchTerm) {
        Iterable<Figure> figures = figureRepository.findBySearchTerm(searchTerm);
        List<FigureDto> result = new ArrayList<>();
        for (Figure figure : figures) {
            result.add(mapper.toDto(figure));
        }
        return result;
    }

    @Transactional
    public FigureDto decommissionFigure(FigureDto figureDto) throws IllegalArgumentException, AssertionError {
        Optional<Figure> opt = figureRepository.ofIdentity(FigureID.of(figureDto.getName(),figureDto.getVersion()));
        if (opt.isEmpty()) {
            throw new IllegalArgumentException("No figure found!");
        }
        Figure figure = opt.get();
        try {
            figure.decommission();
        } catch (RuntimeException e) {
            throw new AssertionError("Figure cannot be decommissioned!", e);
        }
        figure = figureRepository.save(figure);
        return mapper.toDto(figure);
    }


    public FigureDto createFigure(CreateFigureDto dto) {
        Figure figure = mapper.toEntityFromCreate(dto);
        figure = figureRepository.save(figure);
        if (figure == null) throw new IllegalArgumentException("Figure could not be created!");
        return mapper.toDto(figure);
    }
}
