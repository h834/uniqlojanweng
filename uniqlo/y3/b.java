package y3;

import a2.p;
import ac.g;
import android.graphics.Color;
import android.graphics.PointF;
import d2.k;
import d2.y;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: SsaStyle.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f36487a;

    /* renamed from: b, reason: collision with root package name */
    public final int f36488b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f36489c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f36490d;

    /* renamed from: e, reason: collision with root package name */
    public final float f36491e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f36492f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f36493g;
    public final boolean h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f36494i;

    /* renamed from: j, reason: collision with root package name */
    public final int f36495j;

    /* compiled from: SsaStyle.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f36496a;

        /* renamed from: b, reason: collision with root package name */
        public final int f36497b;

        /* renamed from: c, reason: collision with root package name */
        public final int f36498c;

        /* renamed from: d, reason: collision with root package name */
        public final int f36499d;

        /* renamed from: e, reason: collision with root package name */
        public final int f36500e;

        /* renamed from: f, reason: collision with root package name */
        public final int f36501f;

        /* renamed from: g, reason: collision with root package name */
        public final int f36502g;
        public final int h;

        /* renamed from: i, reason: collision with root package name */
        public final int f36503i;

        /* renamed from: j, reason: collision with root package name */
        public final int f36504j;

        /* renamed from: k, reason: collision with root package name */
        public final int f36505k;

        public a(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20) {
            this.f36496a = i10;
            this.f36497b = i11;
            this.f36498c = i12;
            this.f36499d = i13;
            this.f36500e = i14;
            this.f36501f = i15;
            this.f36502g = i16;
            this.h = i17;
            this.f36503i = i18;
            this.f36504j = i19;
            this.f36505k = i20;
        }
    }

    /* compiled from: SsaStyle.java */
    /* renamed from: y3.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0526b {

        /* renamed from: a, reason: collision with root package name */
        public static final Pattern f36506a = Pattern.compile("\\{([^}]*)\\}");

        /* renamed from: b, reason: collision with root package name */
        public static final Pattern f36507b = Pattern.compile(y.l("\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* renamed from: c, reason: collision with root package name */
        public static final Pattern f36508c = Pattern.compile(y.l("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* renamed from: d, reason: collision with root package name */
        public static final Pattern f36509d = Pattern.compile("\\\\an(\\d+)");

        public static PointF a(String str) {
            String group;
            String group2;
            Matcher matcher = f36507b.matcher(str);
            Matcher matcher2 = f36508c.matcher(str);
            boolean find = matcher.find();
            boolean find2 = matcher2.find();
            if (find) {
                if (find2) {
                    k.e("SsaStyle.Overrides", "Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='" + str + "'");
                }
                group = matcher.group(1);
                group2 = matcher.group(2);
            } else if (find2) {
                group = matcher2.group(1);
                group2 = matcher2.group(2);
            } else {
                return null;
            }
            group.getClass();
            float parseFloat = Float.parseFloat(group.trim());
            group2.getClass();
            return new PointF(parseFloat, Float.parseFloat(group2.trim()));
        }
    }

    public b(String str, int i10, Integer num, Integer num2, float f10, boolean z10, boolean z11, boolean z12, boolean z13, int i11) {
        this.f36487a = str;
        this.f36488b = i10;
        this.f36489c = num;
        this.f36490d = num2;
        this.f36491e = f10;
        this.f36492f = z10;
        this.f36493g = z11;
        this.h = z12;
        this.f36494i = z13;
        this.f36495j = i11;
    }

    public static int a(String str) {
        boolean z10;
        try {
            int parseInt = Integer.parseInt(str.trim());
            switch (parseInt) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    z10 = true;
                    break;
                default:
                    z10 = false;
                    break;
            }
            if (z10) {
                return parseInt;
            }
        } catch (NumberFormatException unused) {
        }
        p.p("Ignoring unknown alignment: ", str, "SsaStyle");
        return -1;
    }

    public static boolean b(String str) {
        try {
            int parseInt = Integer.parseInt(str);
            if (parseInt != 1 && parseInt != -1) {
                return false;
            }
            return true;
        } catch (NumberFormatException e10) {
            k.g("SsaStyle", "Failed to parse boolean value: '" + str + "'", e10);
            return false;
        }
    }

    public static Integer c(String str) {
        long parseLong;
        boolean z10;
        try {
            if (str.startsWith("&H")) {
                parseLong = Long.parseLong(str.substring(2), 16);
            } else {
                parseLong = Long.parseLong(str);
            }
            if (parseLong <= 4294967295L) {
                z10 = true;
            } else {
                z10 = false;
            }
            g.c(z10);
            return Integer.valueOf(Color.argb(ae.a.a(((parseLong >> 24) & 255) ^ 255), ae.a.a(parseLong & 255), ae.a.a((parseLong >> 8) & 255), ae.a.a((parseLong >> 16) & 255)));
        } catch (IllegalArgumentException e10) {
            k.g("SsaStyle", "Failed to parse color expression: '" + str + "'", e10);
            return null;
        }
    }
}
