package guru.springframework.sfgrestbrewery.web.mappers;

import guru.springframework.sfgrestbrewery.domain.Beer;
import guru.springframework.sfgrestbrewery.web.model.BeerDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

/**
 * Created by jt on 2019-05-25.
 */
@Mapper(uses = {DateMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BeerMapper {

    BeerDto beerToBeerDto(Beer beer);

    @Mapping(target = "lastUpdatedDate", source = "lastModifiedDate")
    BeerDto beerToBeerDtoWithInventory(Beer beer);

    @Mapping(target = "lastModifiedDate", source = "lastUpdatedDate")
    @Mapping(target = "version", ignore = true)
    Beer beerDtoToBeer(BeerDto dto);
}
