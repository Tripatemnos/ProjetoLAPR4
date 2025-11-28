package eapli.shodrone.figures.application;

import eapli.shodrone.figures.domain.FigureID;
import eapli.shodrone.figures.dto.FigureDto;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;

@AllArgsConstructor
@Controller
public class DecommissionFigureController {
    private static final Logger LOGGER = LoggerFactory.getLogger(DecommissionFigureController.class);
    private final FigureService service;


    public boolean decommission(FigureDto figure){
        try {
            service.decommissionFigure(figure);
            return true;
        }catch (IllegalArgumentException e){
            LOGGER.error("No figure with that ID!",e);
            return false;
        }catch (AssertionError e){
            LOGGER.error("Figure already decommissioned!",e);
            return false;
        }
    }

}
