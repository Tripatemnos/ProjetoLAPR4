package eapli.shodrone.figures.application;

import eapli.shodrone.figures.domain.*;
import eapli.shodrone.figures.dto.CreateFigureDto;
import eapli.shodrone.figures.dto.FigureDto;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.io.ByteArrayInputStream;

@Component
@AllArgsConstructor
public class FigureMapper {

    public FigureDto toDto(final Figure entity) {
        return new FigureDto(
                entity.identity().getName(),
                entity.getDslVersion().asLong(),
                //  entity.getAvailability(),
                entity.getDescription().asString(),
                entity.identity().getVersion(),
                entity.getCategory().getName(),
                entity.getKeyWords().asString(),
                entity.getDslCode() == null ? new ByteArrayInputStream(new byte[0]) : entity.getDslCode().asByteArrayInputStream(),
                entity.getDecommissioned().isDecommissioned()
        );
    }

    public Figure toEntityFromCreate(final CreateFigureDto dto) {
        Figure.FigureBuilder builder = Figure.builder();
        return builder
                .figureID(FigureID.of(dto.getName(), dto.getVersion()))
                .description(DSLDescription.of(dto.getDescription()))
                // .availability(dto.getAvailability())
                .category(Category.of(dto.getCategory()))
                .decommissioned(Decommissioned.not())
                .dslVersion(DSLVersion.of(dto.getDslVersion()))
                .keyWords(KeyWords.of(dto.getKeywords()))
                .dslCode(DSLCode.of(dto.getSourceCode()))
                .build();
    }


}
