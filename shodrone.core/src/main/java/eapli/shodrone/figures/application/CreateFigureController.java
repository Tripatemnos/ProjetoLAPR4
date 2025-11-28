package eapli.shodrone.figures.application;

import eapli.shodrone.figures.dto.CreateFigureDto;
import eapli.shodrone.figures.dto.FigureDto;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@AllArgsConstructor
@Component
public class CreateFigureController {

    private static final Logger LOGGER = LoggerFactory.getLogger(CreateFigureController.class);
    private final FigureService service;


//    public FigureDto addFigureToCatalog(CreateFigureDto dto) {
//        try {
//            return service.createFigure(dto);
//        } catch (Exception e) {
//            LOGGER.error("Could not create figure!", e);
//            return null;
//        }
//    }


}
