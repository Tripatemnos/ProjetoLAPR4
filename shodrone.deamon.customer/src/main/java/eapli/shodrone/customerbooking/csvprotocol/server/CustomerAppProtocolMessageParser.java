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
package eapli.shodrone.customerbooking.csvprotocol.server;

import eapli.shodrone.customerbooking.application.CustomerAppController;
import eapli.framework.csv.util.CsvLineMarshaler;
import eapli.framework.infrastructure.authz.application.Authenticator;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.text.ParseException;

/**
 * The message parser for the Booking protocol.
 *
 * @author Paulo Gandra Sousa 01/06/2020
 */
public class CustomerAppProtocolMessageParser {

	private static final Logger LOGGER = LogManager.getLogger(CustomerAppProtocolMessageParser.class);

	private final CustomerAppController controller;
	private final Authenticator authenticationService;

	public CustomerAppProtocolMessageParser(final CustomerAppController controller,
											Authenticator authenticationService) {
		this.controller = controller;
		this.authenticationService = authenticationService;
	}

	private CustomerAppController getController() {

		return controller;
	}

	/**
	 * Parse and build the request.
	 *
	 * @param inputLine
	 *
	 * @return
	 */
	public CustomerAppRequest parse(final String inputLine) {
		// as a fallback make sure we return unknown
		CustomerAppRequest request = new UnknownRequest(inputLine);

		// parse to determine which type of request and if it is syntactically valid
		String[] tokens;
		try {
			tokens = CsvLineMarshaler.tokenize(inputLine).toArray(new String[0]);
			if ("GET_AVAILABLE_MEALS".equals(tokens[0])) {
//				request = parseGetAvailableMeals(inputLine, tokens);
			} else if ("BOOK_A_MEAL".equals(tokens[0])) {
//				request = parseBookAMeal(inputLine, tokens);
			}
		} catch (final ParseException e) {
			LOGGER.info("Unable to parse request: {}", inputLine);
			request = new BadRequest(inputLine, "Unable to parse request");
		}

		return request;
	}

//	private CustomerAppRequest parseBookAMeal(final String inputLine, final String[] tokens) {
//		CustomerAppRequest request;
//		if (tokens.length != 4) {
//			request = new BadRequest(inputLine, "Wrong number of parameters");
//		} else if (isStringParam(tokens[1])) {
//			request = new BadRequest(inputLine, "meal id must not be inside quotes");
//		} else if (!isStringParam(tokens[2])) {
//			request = new BadRequest(inputLine, "user id must be inside quotes");
//		} else if (!isStringParam(tokens[3])) {
//			request = new BadRequest(inputLine, "password must be inside quotes");
//		} else {
//			request = new CustomerAppController(getController(), authenticationService, inputLine,
//					CsvLineMarshaler.unquote(tokens[1]), CsvLineMarshaler.unquote(tokens[2]),
//					CsvLineMarshaler.unquote(tokens[3]));
//		}
//		return request;
//	}

	private boolean isStringParam(final String string) {
		return string.length() >= 2 && string.charAt(0) == '"' && string.charAt(string.length() - 1) == '"';
	}

//	private CustomerAppRequest parseGetAvailableMeals(final String inputLine, final String[] tokens) {
//		CustomerAppRequest request;
//		if (tokens.length != 3) {
//			request = new BadRequest(inputLine, "Wrong number of parameters");
//		} else if (!isStringParam(tokens[1]) || !isStringParam(tokens[2])) {
//			request = new BadRequest(inputLine, "Both date and meal type must be inside quotes");
//		} else {
//			request = new CustomerAppController(getController(), inputLine, CsvLineMarshaler.unquote(tokens[1]),
//					CsvLineMarshaler.unquote(tokens[2]));
//		}
//		return request;
//	}
}
