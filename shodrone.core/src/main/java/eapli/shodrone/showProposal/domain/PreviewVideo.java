package eapli.shodrone.showProposal.domain;

import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
@Getter
@Setter
@NoArgsConstructor

public class PreviewVideo {

    private String videoUrl;

    public PreviewVideo(String videoUrl) {
        if (videoUrl == null || videoUrl.isBlank()) {
            throw new IllegalArgumentException("Video URL cannot be null or blank");
        }
        if (!videoUrl.startsWith("http://") && !videoUrl.startsWith("https://")) {
            throw new IllegalArgumentException("Video URL must start with http:// or https://");
        }
        this.videoUrl = videoUrl;
    }
    @Override
    public String toString() {
        return
                "Url: '" + videoUrl + '\'';
    }
}