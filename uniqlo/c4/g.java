package c4;

import androidx.media3.common.ParserException;
import d2.q;
import d2.y;
import java.util.regex.Pattern;

/* compiled from: WebvttParserUtil.java */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final Pattern f7136a = Pattern.compile("^NOTE([ \t].*)?$");

    public static boolean a(q qVar) {
        String g4 = qVar.g();
        if (g4 != null && g4.startsWith("WEBVTT")) {
            return true;
        }
        return false;
    }

    public static float b(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long c(String str) {
        int i10 = y.f11361a;
        String[] split = str.split("\\.", 2);
        long j10 = 0;
        for (String str2 : split[0].split(":", -1)) {
            j10 = (j10 * 60) + Long.parseLong(str2);
        }
        long j11 = j10 * 1000;
        if (split.length == 2) {
            j11 += Long.parseLong(split[1]);
        }
        return j11 * 1000;
    }

    public static void d(q qVar) {
        int i10 = qVar.f11344b;
        if (a(qVar)) {
            return;
        }
        qVar.G(i10);
        throw ParserException.a("Expected WEBVTT. Got " + qVar.g(), null);
    }
}
