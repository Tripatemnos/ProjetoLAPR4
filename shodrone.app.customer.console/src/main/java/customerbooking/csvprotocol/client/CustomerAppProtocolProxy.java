/*
 * Copyright (c) 2013-2024 the original author or authors.
 *
 * MIT License
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy of this software and
 * associated documentation files (the "Software"), to deal in the Software without restriction,
 * including without limitation the rights to use, copy, modify, merge, publish, distribute,
 * sublicense, and/or sell copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all copies or
 * substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING BUT
 * NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
 * NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM,
 * DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 */
package customerbooking.csvprotocol.client;

import eapli.shodrone.showProposal.dto.ShowDetailsDTO;
import eapli.shodrone.showProposal.dto.ShowProposalDTO;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

/**
 * Proxy for the CsvBookingProtocol.
 *
 * @author Paulo Gandra de Sousa 2021.05.25
 */
public class CustomerAppProtocolProxy {
	private static final Logger LOGGER = LogManager.getLogger(CustomerAppProtocolProxy.class);

	/**
	 * @author Paulo Gandra de Sousa 2021.05.25
	 */
	private static class ClientSocket {

		private Socket sock;
		private PrintWriter output;
		private BufferedReader input;

		/**
		 * @param address
		 * @param port
		 *
		 * @throws IOException
		 */
		public void connect(final String address, final int port) throws IOException {
			InetAddress serverIP;

			serverIP = InetAddress.getByName(address);

			sock = new Socket(serverIP, port);
			output = new PrintWriter(sock.getOutputStream(), true);
			input = new BufferedReader(new InputStreamReader(sock.getInputStream()));
			LOGGER.debug("Connected to {}", address);
		}

		/**
		 * @param request
		 */
		public void send(final String request) {
			output.println(request);
			LOGGER.debug("Sent message\n-----\n{}\n-----", request);
		}

		public List<String> recv() throws IOException {
			final var resp = new ArrayList<String>();

			var eof = false;
			do {
				final String inputLine = input.readLine();
				if (inputLine != null) {
					if (inputLine.equals("")) {
						eof = true;
					} else {
						resp.add(inputLine);
					}
				}
			} while (!eof);

			LOGGER.debug("Received message:\n----\n{}\n----", resp);

			return resp;
		}

		/**
		 * @param request
		 *
		 * @return
		 *
		 * @throws IOException
		 */
		public List<String> sendAndRecv(final String request) throws IOException {
			send(request);
			return recv();
		}

		/**
		 * @throws IOException
		 */
		public void stop() throws IOException {
			input.close();
			output.close();
			sock.close();
		}
	}

	public Iterable<ShowProposalDTO> getShowProposals(String customerId) {
		final var clientSocket = new ClientSocket();
		try {
			clientSocket.connect(getAddress(), getPort());
			final String request = "GET_SHOW_PROPOSALS;" + customerId;
			clientSocket.send(request);
			final List<String> response = clientSocket.recv();
			return ShowProposalDTO.fromCsv(response);
		} catch (final IOException e) {
			LOGGER.error("Error while getting show proposals for customer {}: {}", customerId, e.getMessage());
			return List.of();
		} finally {
			try {
				clientSocket.stop();
			} catch (final IOException e) {
				LOGGER.error("Error while closing client socket: {}", e.getMessage());
			}
		}
	}

	public Iterable<ShowProposalDTO> getShowsInfo(String proposalId) {
		final var clientSocket = new ClientSocket();
		try {
			clientSocket.connect(getAddress(), getPort());
			final String request = "GET_SHOWS_BY_PROPOSAL_ID;" + proposalId;
			clientSocket.send(request);
			final List<String> response = clientSocket.recv();
			return ShowProposalDTO.fromCsv(response);
		} catch (final IOException e) {
			LOGGER.error("Error while getting shows by proposal ID {}: {}", proposalId, e.getMessage());
			return List.of();
		} finally {
			try {
				clientSocket.stop();
			} catch (final IOException e) {
				LOGGER.error("Error while closing client socket: {}", e.getMessage());
			}
		}
	}

    public String acceptOrRejectProposal(String proposalId, boolean accept, String feedback) {
        final var clientSocket = new ClientSocket();
        try {
            clientSocket.connect(getAddress(), getPort());
            String action = accept ? "accept" : "reject";
            String request = "ACCEPT_REJECT_PROPOSAL;" + proposalId + ";" + action + (feedback != null ? ";" + feedback : "");
            clientSocket.send(request);
            List<String> response = clientSocket.recv();
            return response.isEmpty() ? "" : response.get(0);
        } catch (final IOException e) {
            LOGGER.error("Error while accepting/rejecting proposal {}: {}", proposalId, e.getMessage());
            return "ERROR;" + e.getMessage();
        } finally {
            try {
                clientSocket.stop();
            } catch (final IOException e) {
                LOGGER.error("Error while closing client socket: {}", e.getMessage());
            }
        }
    }

    public Iterable<ShowProposalDTO> getScheduledShows(String customerId) {
        final var clientSocket = new ClientSocket();
        try {
            clientSocket.connect(getAddress(), getPort());
            final String request = "GET_SCHEDULED_SHOWS;" + customerId;
            clientSocket.send(request);
            final List<String> response = clientSocket.recv();
            return ShowProposalDTO.fromCsv(response);
        } catch (final IOException e) {
            LOGGER.error("Error while getting scheduled shows for customer {}: {}", customerId, e.getMessage());
            return List.of();
        } finally {
            try {
                clientSocket.stop();
            } catch (final IOException e) {
                LOGGER.error("Error while closing client socket: {}", e.getMessage());
            }
        }
    }


    public ShowDetailsDTO getShowDetails(String showId) {
        final var clientSocket = new ClientSocket();
        try {
            clientSocket.connect(getAddress(), getPort());
            final String request = "GET_SHOW_DETAILS;" + showId;
            clientSocket.send(request);
            final List<String> response = clientSocket.recv();
            if (response.isEmpty() || response.get(0).startsWith("INFO;")) return null;
            return parseShowDetailsDTO(response.get(0));
        } catch (final IOException e) {
            LOGGER.error("Error while getting show details for show {}: {}", showId, e.getMessage());
            return null;
        } finally {
            try {
                clientSocket.stop();
            } catch (final IOException e) {
                LOGGER.error("Error while closing client socket: {}", e.getMessage());
            }
        }
    }

    private ShowDetailsDTO parseShowDetailsDTO(String csv) {
        String[] parts = csv.split(";");
        return new ShowDetailsDTO(
            java.util.UUID.fromString(parts[0]),
            parts[1],
            parts[2],
            parts[3],
            parts[4],
            parts[5],
            Integer.parseInt(parts[6]),
            Integer.parseInt(parts[7]),
            java.util.Arrays.stream(parts[8].split(",")).filter(s -> s.contains(":")).map(s -> s.split(":")).collect(java.util.stream.Collectors.toMap(a -> a[0], a -> Integer.parseInt(a[1]))),
            java.util.Arrays.asList(parts[9].split(",")),
            parts[10]
        );
    }


	private int getPort() {
		// TODO read from config file
		return 8890;
	}

	private String getAddress() {
		// TODO read from config file
		return "127.0.0.1";
	}


}
