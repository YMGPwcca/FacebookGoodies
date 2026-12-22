package ymg.pwcca.facebookgoodies;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public final class FacebookBuildTest {
    @Test public void preservesAllSupportedBuilds() {
        assertEquals(FacebookBuild.FACEBOOK_582, FacebookBuild.identify("582.0.0.50.54", 475417129L));
        assertEquals(FacebookBuild.FACEBOOK_583, FacebookBuild.identify("583.0.0.39.55", 475614366L));
        assertEquals(FacebookBuild.FACEBOOK_584, FacebookBuild.identify("584.0.0.51.56", 475817510L));
        assertEquals(FacebookBuild.FACEBOOK_584_476015532, FacebookBuild.identify("584.0.0.51.56", 476015532L));
        assertEquals(FacebookBuild.FACEBOOK_585, FacebookBuild.identify("585.0.0.47.54", 476015694L));
        assertEquals(FacebookBuild.FACEBOOK_586, FacebookBuild.identify("586.0.0.52.53", 476217123L));
    }

    @Test public void rejectsMismatchedAndUnknownBuilds() {
        assertEquals(FacebookBuild.UNSUPPORTED, FacebookBuild.identify("582.0.0.50.54", 475614366L));
        assertEquals(FacebookBuild.UNSUPPORTED, FacebookBuild.identify("583.0.0.39.55", 475417129L));
        assertEquals(FacebookBuild.UNSUPPORTED, FacebookBuild.identify("583.0.0.39.55", 475614365L));
        assertEquals(FacebookBuild.UNSUPPORTED, FacebookBuild.identify("584.0.0.51.56", 475817509L));
        assertEquals(FacebookBuild.UNSUPPORTED, FacebookBuild.identify("584.0.0.51.56", 476015531L));
        assertEquals(FacebookBuild.UNSUPPORTED, FacebookBuild.identify(null, 475614366L));
        assertEquals(FacebookBuild.UNSUPPORTED, FacebookBuild.identify("585.0.0.47.54", 476015693L));
        assertEquals(FacebookBuild.UNSUPPORTED, FacebookBuild.identify("584.0.0.51.56", 476015694L));
        assertEquals(FacebookBuild.UNSUPPORTED, FacebookBuild.identify("586.0.0.52.53", 476217122L));
        assertEquals(FacebookBuild.UNSUPPORTED, FacebookBuild.identify("585.0.0.47.54", 476217123L));
    }

    @Test public void identifiesOnlyTheExact587Build() {
        assertEquals(FacebookBuild.FACEBOOK_587, FacebookBuild.identify("587.0.0.39.55", 707414483L));
        assertEquals(FacebookBuild.UNSUPPORTED, FacebookBuild.identify("587.0.0.39.55", 707414482L));
        assertEquals(FacebookBuild.UNSUPPORTED, FacebookBuild.identify("587.0.0.39.54", 707414483L));
    }

    @Test public void identifiesOnlyTheExact588Build() {
        assertEquals(FacebookBuild.FACEBOOK_588, FacebookBuild.identify("588.0.0.42.55", 707615136L));
        assertEquals(FacebookBuild.UNSUPPORTED, FacebookBuild.identify("588.0.0.42.55", 707615135L));
        assertEquals(FacebookBuild.UNSUPPORTED, FacebookBuild.identify("588.0.0.42.54", 707615136L));
    }
    @Test public void identifiesOnlyTheExact592Build() {
        assertEquals(FacebookBuild.FACEBOOK_592, FacebookBuild.identify("592.0.0.1.55", 708208876L));
        assertEquals(FacebookBuild.UNSUPPORTED, FacebookBuild.identify("592.0.0.1.55", 708208875L));
        assertEquals(FacebookBuild.UNSUPPORTED, FacebookBuild.identify("592.0.0.1.54", 708208876L));
    }
}
