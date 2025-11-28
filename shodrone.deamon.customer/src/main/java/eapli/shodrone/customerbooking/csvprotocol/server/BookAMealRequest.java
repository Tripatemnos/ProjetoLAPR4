//package eapli.shodrone.customerbooking.csvprotocol.server;
//
//import eapli.framework.infrastructure.authz.application.Authenticator;
//import eapli.framework.strings.RandomString;
//import eapli.shodrone.shodroneusermanagement.domain.MecanographicNumber;
//
//public class BookAMealRequest extends CustomerAppRequest {
//
//    private final String mealid;
//    private final String userid;
//    private final String password;
//
//    private final Authenticator authenticationService;
//
//    public BookAMealRequest(final BookAMealForADayController controller, Authenticator authenticationService,
//                            final String request, final String mealId, final String username, String password) {
//        super(controller, request);
//        this.authenticationService = authenticationService;
//
//        this.mealid = mealId;
//        this.userid = username;
//        this.password = password;
//    }
//
//    @Override
//    public String execute() {
//        // semantic validation
//        Long meal;
//        try {
//            meal = Long.valueOf(mealid);
//        } catch (final NumberFormatException e) {
//            return buildBadRequest("Invalid meal id");
//        }
//
//        MecanographicNumber mec;
//        try {
//            mec = MecanographicNumber.valueOf(userid);
//        } catch (final IllegalArgumentException e) {
//            return buildBadRequest("Invalid user mec. number");
//        }
//
//        // authenticate
//        authenticationService.authenticate(userid, password);
//
//        // execution
//        try {
//            final BookingToken token = controller.bookMeal(meal, mec);
//            // response
//            return buildResponse(token);
//        } catch (final IllegalArgumentException e) {
//            return buildBadRequest("Unknown meal and/or user mec. number");
//        } catch (final Exception e) {
//            // we should be careful about exposing the Exception to the outside!
//            return buildServerError(e.getMessage());
//        } finally {
//            // logout
//            // FIXME for now just try to do an unexisting login.
//            final String user = RandomString.of(50).toString();
//            final String pwd = RandomString.of(128).toString();
//            authenticationService.authenticate(user, pwd);
//        }
//    }
//
//    private String buildResponse(final BookingToken token) {
//        return "BOOKED, \"" + token + "\"\n";
//    }
//}