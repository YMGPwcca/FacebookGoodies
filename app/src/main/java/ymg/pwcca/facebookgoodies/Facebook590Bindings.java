package ymg.pwcca.facebookgoodies;

/** Shared host types and members for Facebook 590.0.0.54.111 and 590.1.0.55.111. */
final class Facebook590Bindings {
    private Facebook590Bindings() { }

    static String typeName(String name) {
        return switch (name) {
            case "X.01Kp" -> "X.01HL";
            case "X.01Kv" -> "X.01HP";
            case "X.01Kx" -> "X.01HQ";
            case "X.01LV" -> "X.01OI";
            case "X.01Mw" -> "X.01dS";
            case "X.01PI" -> "X.01et";
            case "X.01Xh" -> "X.01Vs";
            case "X.01r0" -> "X.0230";
            case "X.01th" -> "X.01bL";
            case "X.027e" -> "X.028x";
            case "X.027i" -> "X.0293";
            case "X.02Cy" -> "X.02B0";
            case "X.02FH" -> "X.02Fw";
            case "X.02IJ" -> "X.02Ti";
            case "X.02JV" -> "X.02Ty";
            case "X.02JY" -> "X.02Um";
            case "X.02M7" -> "X.02VC";
            case "X.02Xb" -> "X.02eT";
            case "X.02cj" -> "X.02uI";
            case "X.02cx" -> "X.02uN";
            case "X.02fU" -> "X.02h6";
            case "X.02kG" -> "X.02n6";
            case "X.02mE" -> "X.02zw";
            case "X.02mF" -> "X.02zx";
            case "X.02us" -> "X.02gW";
            case "X.02y1" -> "X.02vz";
            case "X.03H1" -> "X.03BB";
            case "X.03HA" -> "X.03Bu";
            case "X.03HH" -> "X.03BL";
            case "X.03Ix" -> "X.03DX";
            case "X.03RY" -> "X.03Np";
            case "X.03Wk" -> "X.03TB";
            case "X.03Zl" -> "X.06Qj";
            case "X.03jf" -> "X.03sS";
            case "X.03jg" -> "X.03sT";
            case "X.03kZ" -> "X.03sN";
            case "X.03ka" -> "X.03tt";
            case "X.03uq" -> "X.02aA";
            case "X.04CT" -> "X.04Ld";
            case "X.04Ip" -> "X.04WI";
            case "X.04gF" -> "X.0576";
            case "X.04tY" -> "X.081v";
            case "X.04wh" -> "X.06F1";
            case "X.05M9" -> "X.05sR";
            case "X.05tK" -> "X.0ZoW";
            case "X.05uz" -> "X.0ZrH";
            case "X.05yk" -> "X.0Zrp";
            case "X.05z2" -> "X.03Nr";
            case "X.065q" -> "X.06yp";
            case "X.06I4" -> "X.075c";
            case "X.06I5" -> "X.075d";
            case "X.06Ue" -> "X.06nr";
            case "X.07U1" -> "X.0bc4";
            case "X.07U2" -> "X.0bc5";
            case "X.08NE" -> "X.09C6";
            case "X.08re" -> "X.06j5";
            case "X.08sS" -> "X.08aj";
            case "X.0A5B" -> "X.07Qy";
            case "X.0Biy" -> "X.0X2S";
            case "X.0CPN" -> "X.09Sg";
            case "X.0CPQ" -> "X.09Sk";
            case "X.0D8k" -> "X.0AG7";
            case "X.0Lkl" -> "X.0LtW";
            case "X.0UaS" -> "X.0bvm";
            case "X.0Udn" -> "X.0bu5";
            case "X.0Uk0" -> "X.0ACE";
            case "X.0Uk1" -> "X.11Mz";
            case "X.0VDC" -> "X.0cVJ";
            case "X.0Vrn" -> "X.0Oet";
            case "X.0Vro" -> "X.0Oeu";
            case "X.0W4Q" -> "X.0dZS";
            case "X.0W4U" -> "X.0dZR";
            case "X.0Wcj" -> "X.0AXG";
            case "X.0dCf" -> "X.0ZwD";
            case "X.108j" -> "X.12lY";
            default -> name;
        };
    }

    static String methodName(Class<?> owner, String name) {
        return switch (owner.getName() + "." + name) {
            case "X.0293.Bkr", "X.0Oet.Bkr", "X.0Oeu.Bkr" -> "BzL";
            case "X.028x.AAb" -> "ACc";
            case "X.06Qj.CVJ" -> "Cri";
            case "X.03BL.CPz" -> "ClT";
            case "X.03DR.GF5" -> "HKz";
            case "X.02uI.A19", "X.02uN.A19", "X.02gW.A19", "X.0X2S.A19",
                    "X.0bvm.A19", "X.12lY.A19", "X.0cVJ.A19", "X.0LtW.A19" -> "A16";
            case "X.06F1.A0V", "X.075c.A0V", "X.075d.A0V" -> "A0W";
            case "X.03Bu.A0T", "X.075c.A0T", "X.075d.A0T" -> "A0U";
            case "X.0ZoW.DM3" -> "Dss";
            case "X.0ZrH.CUj" -> "Cr1";
            case "X.05sR.GqR" -> "I43";
            case "X.05sR.JVF" -> "L2c";
            case "X.02Um.A28", "X.02zx.A28" -> "A1s";
            case "X.03BB.A0D", "X.02zx.A0D" -> "A1q";
            case "X.03BB.A1p" -> "A1a";
            case "X.03BB.A19" -> "A0z";
            case "X.03BB.A0p" -> "A0W";
            case "X.03BB.A0j" -> "A0e";
            case "X.0bc4.BWY" -> "Bki";
            case "X.0bc5.DEU" -> "Dju";
            default -> name;
        };
    }

    static String fieldName(Class<?> owner, String name) {
        return switch (owner.getName() + "." + name) {
            case "X.02Fw.A0D" -> "A0F";
            case "X.02aA.A0L" -> "A0N";
            case "X.03DX.A0A" -> "A0B";
            case "X.03tt.A01" -> "A02";
            case "X.03tt.A03" -> "A04";
            default -> name;
        };
    }
}
