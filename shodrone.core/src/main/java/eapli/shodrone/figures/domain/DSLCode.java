package eapli.shodrone.figures.domain;

import eapli.framework.domain.model.ValueObject;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Lob;
import lombok.*;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

@Embeddable
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@EqualsAndHashCode
@ToString
public class DSLCode implements ValueObject {
    @Lob
    private byte[] inputStream;

    public static DSLCode of(byte[] inputStream){
        return new DSLCode(inputStream);
    }

    public ByteArrayInputStream asByteArrayInputStream() {
        if(inputStream==null) return new ByteArrayInputStream(new byte[0]);
        return new ByteArrayInputStream(inputStream);
    }
}
