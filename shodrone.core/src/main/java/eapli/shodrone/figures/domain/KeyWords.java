package eapli.shodrone.figures.domain;

import eapli.framework.domain.model.ValueObject;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Embeddable
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@EqualsAndHashCode
@ToString
public class KeyWords implements ValueObject {
    @ElementCollection
    private List<String> keywords;

    public static KeyWords of(List<String> keywords) {
        assert keywords != null;
        for (String keyword : keywords) {
            if (keyword == null) {
                keywords.remove(null);
            }
        }
        assert !keywords.isEmpty();
        return new KeyWords(new ArrayList<>(keywords));
    }

    public List<String> asString() {
        List<String> result = new ArrayList<>(keywords.size());
        result.addAll(keywords);
        return result;
    }

    public boolean matchesSearchTerm(String searchTerm){
        for (String keyword : keywords) {
            if (keyword.toLowerCase().contains(searchTerm.toLowerCase())) {
                return true;
            }
        }
        return false;
    }
}
