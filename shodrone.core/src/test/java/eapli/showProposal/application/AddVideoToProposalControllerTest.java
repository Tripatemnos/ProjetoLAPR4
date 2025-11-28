package eapli.shodrone.showProposal.application;

import eapli.shodrone.showProposal.domain.PreviewVideo;
import eapli.shodrone.showProposal.domain.ProposalStatus;
import eapli.shodrone.showProposal.domain.ShowProposal;
import eapli.shodrone.showProposal.repositories.ShowProposalRepository;
import eapli.shodrone.shared.domain.Name;
import eapli.shodrone.shared.domain.Description;
import eapli.shodrone.shared.domain.Date;
import eapli.shodrone.showRequest.domain.ShowRequest;
import eapli.shodrone.showRequest.domain.Duration;
import eapli.shodrone.showRequest.domain.NumberOfDrones;
import eapli.shodrone.customer.domain.Address;
import eapli.shodrone.customer.domain.Entities.Customer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AddVideoToProposalControllerTest {

    private ShowProposalRepository repo;
    private AddVideoToProposalController controller;

    @BeforeEach
    void setUp() {
        repo = mock(ShowProposalRepository.class);
        controller = new AddVideoToProposalController(repo);
    }

    // Helper para criar uma proposta real
    private ShowProposal buildProposal(UUID id, ProposalStatus status, PreviewVideo video) {
        Name name = new Name("Show");
        // Supondo que ShowRequest tem um construtor público com argumentos mínimos válidos
        ShowRequest showRequest = new ShowRequest(/* preencha com valores válidos para o seu domínio */);
        Duration duration = new Duration(10, 0); // Exemplo: 10 horas, 0 minutos
        NumberOfDrones numberOfDrones = new NumberOfDrones(3);
        Date dateTime = new Date(java.time.LocalDateTime.now());
        Description description = new Description("desc");
        Address address = new Address("Rua Teste", "1234-567", "Cidade"); // 3 argumentos
        // Supondo que Customer tem um construtor público com argumentos mínimos válidos
        Customer customer = new Customer(/* preencha com valores válidos para o seu domínio */);

        return ShowProposal.builder()
                .showProposalId(id)
                .name(name)
                .showRequest(showRequest)
                .duration(duration)
                .numberOfDrones(numberOfDrones)
                .dateTime(dateTime)
                .description(description)
                .address(address)
                .customer(customer)
                .proposalStatus(status)
                .previewVideo(video)
                .build();
    }

    // T1: Upload válido para proposta simulada
    @Test
    void testAddValidVideoToSimulatedProposal() {
        UUID id = UUID.randomUUID();
        ShowProposal proposal = buildProposal(id, ProposalStatus.SIMULATED, null);
        when(repo.ofIdentity(id)).thenReturn(Optional.of(proposal));
        when(repo.save(proposal)).thenReturn(proposal);

        assertDoesNotThrow(() -> controller.addVideoToProposal(proposal,  "http://example.com/video.mp4"));
        assertNotNull(proposal.getPreviewVideo());
        assertEquals("http://example.com/video.mp4", proposal.getPreviewVideo().getVideoUrl());
        verify(repo).save(proposal);
    }

    // T2: Impede upload para proposta não simulada
    @Test
    void testPreventUploadToNonSimulatedProposal() {
        UUID id = UUID.randomUUID();
        ShowProposal proposal = buildProposal(id, ProposalStatus.DRAFT, null);
        when(repo.ofIdentity(id)).thenReturn(Optional.of(proposal));

        Exception ex = assertThrows(IllegalArgumentException.class,
                () -> controller.addVideoToProposal(proposal, "http://example.com/video.mp4"));
        assertTrue(ex.getMessage().contains("not eligible") || ex.getMessage().contains("Proposal not found"));
    }

    // T3: Valida tipos de ficheiro e restrições
    @Test
    void testValidateFileTypeAndSize() {
        UUID id = UUID.randomUUID();
        ShowProposal proposal = buildProposal(id, ProposalStatus.SIMULATED, null);
        when(repo.ofIdentity(id)).thenReturn(Optional.of(proposal));

        assertThrows(IllegalArgumentException.class,
                () -> controller.addVideoToProposal(proposal, "video.txt"));
        assertThrows(IllegalArgumentException.class,
                () -> controller.addVideoToProposal(proposal, ""));
        assertThrows(IllegalArgumentException.class,
                () -> controller.addVideoToProposal(proposal, null));
    }

    // T4: Recupera vídeo da proposta
    @Test
    void testRetrieveVideoFromProposal() {
        UUID id = UUID.randomUUID();
        PreviewVideo video = new PreviewVideo("http://example.com/video.mp4");
        ShowProposal proposal = buildProposal(id, ProposalStatus.SIMULATED, video);

        assertEquals("http://example.com/video.mp4", proposal.getPreviewVideo().getVideoUrl());
    }

    // T5: Garante que metadados do vídeo são armazenados
    @Test
    void testVideoMetadataStoredCorrectly() {
        UUID id = UUID.randomUUID();
        ShowProposal proposal = buildProposal(id, ProposalStatus.SIMULATED, null);
        when(repo.ofIdentity(id)).thenReturn(Optional.of(proposal));
        when(repo.save(proposal)).thenReturn(proposal);

        controller.addVideoToProposal(proposal, "http://example.com/video.mp4");
        assertNotNull(proposal.getPreviewVideo());
        assertEquals("http://example.com/video.mp4", proposal.getPreviewVideo().getVideoUrl());
        // Se PreviewVideo tiver data, verifica aqui também
    }
}