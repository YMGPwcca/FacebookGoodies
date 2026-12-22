package ymg.pwcca.facebookgoodies;

enum FacebookBuild {
    FACEBOOK_582, FACEBOOK_583, FACEBOOK_584, FACEBOOK_584_476015532, FACEBOOK_585, FACEBOOK_586, FACEBOOK_587,
    FACEBOOK_588, FACEBOOK_589, FACEBOOK_590, FACEBOOK_592, UNSUPPORTED;

    static FacebookBuild identify(String versionName, long versionCode) {
        if ("582.0.0.50.54".equals(versionName) && versionCode == 475417129L)
            return FACEBOOK_582;
        if ("583.0.0.39.55".equals(versionName) && versionCode == 475614366L)
            return FACEBOOK_583;
        if ("584.0.0.51.56".equals(versionName) && versionCode == 475817510L)
            return FACEBOOK_584;
        if ("584.0.0.51.56".equals(versionName) && versionCode == 476015532L)
            return FACEBOOK_584_476015532;
        if ("585.0.0.47.54".equals(versionName) && versionCode == 476015694L)
            return FACEBOOK_585;
        if ("586.0.0.52.53".equals(versionName) && versionCode == 476217123L)
            return FACEBOOK_586;
        if ("587.0.0.39.55".equals(versionName) && versionCode == 707414483L)
            return FACEBOOK_587;
        if ("588.0.0.42.55".equals(versionName) && versionCode == 707615136L)
            return FACEBOOK_588;
        if ("589.0.0.103.55".equals(versionName) && versionCode == 707827228L)
            return FACEBOOK_589;
        if ("590.0.0.54.111".equals(versionName) && versionCode == 708024687L)
            return FACEBOOK_590;
        if ("590.1.0.55.111".equals(versionName) && versionCode == 708024990L)
            return FACEBOOK_590;
        if ("592.0.0.1.55".equals(versionName) && versionCode == 708208876L)
            return FACEBOOK_592;
        return UNSUPPORTED;
    }

}
