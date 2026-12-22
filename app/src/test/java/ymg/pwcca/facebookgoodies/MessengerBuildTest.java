package ymg.pwcca.facebookgoodies;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public final class MessengerBuildTest {
    @Test public void identifiesOnlyTheExact589Build() {
        assertEquals(MessengerBuild.MESSENGER_589, MessengerBuild.identify("589.0.0.118.98", 347826165L));
        assertEquals(MessengerBuild.UNSUPPORTED, MessengerBuild.identify("589.0.0.118.98", 347826164L));
        assertEquals(MessengerBuild.UNSUPPORTED, MessengerBuild.identify("589.0.0.118.97", 347826165L));
    }
    @Test public void identifiesOnlyTheExact591Build() {
        assertEquals(MessengerBuild.MESSENGER_591, MessengerBuild.identify("591.1.0.72.94", 348119570L));
        assertEquals(MessengerBuild.UNSUPPORTED, MessengerBuild.identify("591.1.0.72.94", 348119569L));
        assertEquals(MessengerBuild.UNSUPPORTED, MessengerBuild.identify("591.1.0.71.94", 348119570L));
        assertEquals(true, MessengerBuild.MESSENGER_591.usesGroupedRows());
    }


    @Test public void identifiesOnlyTheExact588MaintenanceBuild() {
        assertEquals(MessengerBuild.MESSENGER_588_1, MessengerBuild.identify("588.1.0.66.98", 347617585L));
        assertEquals(MessengerBuild.UNSUPPORTED, MessengerBuild.identify("588.1.0.66.98", 347617584L));
        assertEquals(MessengerBuild.UNSUPPORTED, MessengerBuild.identify("588.0.0.20.98", 347617585L));
    }

    @Test public void identifiesExactSupportedBuilds() {
        assertEquals(MessengerBuild.MESSENGER_584_1,
                MessengerBuild.identify("584.1.0.61.98", 346817021L));
        assertEquals(MessengerBuild.MESSENGER_585,
                MessengerBuild.identify("585.0.0.53.94", 347015062L));
        assertEquals(MessengerBuild.MESSENGER_586,
                MessengerBuild.identify("586.0.0.55.92", 347215273L));
        assertEquals(MessengerBuild.MESSENGER_586_REBUILD,
                MessengerBuild.identify("586.0.0.55.92", 347215343L));
    }

    @Test public void marksBoth586BuildsAs586() {
        assertEquals(true, MessengerBuild.MESSENGER_586.is586());
        assertEquals(true, MessengerBuild.MESSENGER_586_REBUILD.is586());
        assertEquals(false, MessengerBuild.MESSENGER_585.is586());
        assertEquals(false, MessengerBuild.MESSENGER_584_1.is586());
        assertEquals(false, MessengerBuild.UNSUPPORTED.is586());
    }

    @Test public void rejectsMismatchedAndUnknownBuilds() {
        assertEquals(MessengerBuild.UNSUPPORTED,
                MessengerBuild.identify("584.1.0.61.98", 347015062L));
        assertEquals(MessengerBuild.UNSUPPORTED,
                MessengerBuild.identify("585.0.0.53.94", 346817021L));
        assertEquals(MessengerBuild.UNSUPPORTED,
                MessengerBuild.identify("585.0.0.53.94", 347015061L));
        assertEquals(MessengerBuild.UNSUPPORTED,
                MessengerBuild.identify("586.0.0.55.92", 347215272L));
        assertEquals(MessengerBuild.UNSUPPORTED,
                MessengerBuild.identify("586.0.0.55.92", 347215342L));
        assertEquals(MessengerBuild.UNSUPPORTED,
                MessengerBuild.identify("586.0.0.55.92", 347215344L));
        assertEquals(MessengerBuild.UNSUPPORTED,
                MessengerBuild.identify("586.0.0.55.91", 347215273L));
        assertEquals(MessengerBuild.UNSUPPORTED,
                MessengerBuild.identify(null, 347015062L));
    }

    @Test public void identifiesOnlyTheExact588Build() {
        assertEquals(MessengerBuild.MESSENGER_588, MessengerBuild.identify("588.0.0.20.98", 347610371L));
        assertEquals(MessengerBuild.UNSUPPORTED, MessengerBuild.identify("588.0.0.20.98", 347610370L));
        assertEquals(MessengerBuild.UNSUPPORTED, MessengerBuild.identify("588.0.0.20.97", 347610371L));
    }
}
