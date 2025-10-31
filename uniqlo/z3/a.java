package z3;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import c2.a;
import d2.k;
import d2.l;
import d2.q;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import u3.c;
import u3.d;

/* compiled from: SubripDecoder.java */
/* loaded from: classes.dex */
public final class a extends c {

    /* renamed from: o, reason: collision with root package name */
    public static final Pattern f37957o = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");

    /* renamed from: p, reason: collision with root package name */
    public static final Pattern f37958p = Pattern.compile("\\{\\\\.*?\\}");

    /* renamed from: m, reason: collision with root package name */
    public final StringBuilder f37959m = new StringBuilder();

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList<String> f37960n = new ArrayList<>();

    public static long i(Matcher matcher, int i10) {
        long j10;
        String group = matcher.group(i10 + 1);
        if (group != null) {
            j10 = Long.parseLong(group) * 60 * 60 * 1000;
        } else {
            j10 = 0;
        }
        String group2 = matcher.group(i10 + 2);
        group2.getClass();
        long parseLong = (Long.parseLong(group2) * 60 * 1000) + j10;
        String group3 = matcher.group(i10 + 3);
        group3.getClass();
        long parseLong2 = (Long.parseLong(group3) * 1000) + parseLong;
        String group4 = matcher.group(i10 + 4);
        if (group4 != null) {
            parseLong2 += Long.parseLong(group4);
        }
        return parseLong2 * 1000;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0261, code lost:
    
        return new z3.b((c2.a[]) r2.toArray(new c2.a[r4]), java.util.Arrays.copyOf((long[]) r3.f11328b, r3.f11327a));
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:43:0x0105. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:61:0x0175. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0212  */
    @Override // u3.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final d h(byte[] bArr, int i10, boolean z10) {
        q qVar;
        Charset charset;
        String h;
        String str;
        char c10;
        char c11;
        int i11;
        int i12;
        float f10;
        int i13;
        c2.a a10;
        a aVar = this;
        ArrayList arrayList = new ArrayList();
        int i14 = 0;
        l lVar = new l(0);
        q qVar2 = new q(bArr, i10);
        Charset C = qVar2.C();
        if (C == null) {
            C = wd.d.f34170c;
        }
        while (true) {
            String h10 = qVar2.h(C);
            if (h10 != null) {
                if (h10.length() != 0) {
                    try {
                        Integer.parseInt(h10);
                        h = qVar2.h(C);
                    } catch (NumberFormatException unused) {
                        qVar = qVar2;
                        charset = C;
                        k.f("SubripDecoder", "Skipping invalid index: ".concat(h10));
                    }
                    if (h == null) {
                        k.f("SubripDecoder", "Unexpected end");
                    } else {
                        Matcher matcher = f37957o.matcher(h);
                        if (matcher.matches()) {
                            lVar.a(i(matcher, 1));
                            lVar.a(i(matcher, 6));
                            StringBuilder sb2 = aVar.f37959m;
                            sb2.setLength(i14);
                            ArrayList<String> arrayList2 = aVar.f37960n;
                            arrayList2.clear();
                            String h11 = qVar2.h(C);
                            while (!TextUtils.isEmpty(h11)) {
                                if (sb2.length() > 0) {
                                    sb2.append("<br>");
                                }
                                String trim = h11.trim();
                                StringBuilder sb3 = new StringBuilder(trim);
                                Matcher matcher2 = f37958p.matcher(trim);
                                int i15 = i14;
                                while (matcher2.find()) {
                                    String group = matcher2.group();
                                    arrayList2.add(group);
                                    int start = matcher2.start() - i15;
                                    int length = group.length();
                                    sb3.replace(start, start + length, "");
                                    i15 += length;
                                }
                                sb2.append(sb3.toString());
                                h11 = qVar2.h(C);
                                i14 = 0;
                            }
                            Spanned fromHtml = Html.fromHtml(sb2.toString());
                            int i16 = 0;
                            while (true) {
                                if (i16 < arrayList2.size()) {
                                    str = arrayList2.get(i16);
                                    if (!str.matches("\\{\\\\an[1-9]\\}")) {
                                        i16++;
                                    }
                                } else {
                                    str = null;
                                }
                            }
                            a.C0081a c0081a = new a.C0081a();
                            c0081a.f7043a = fromHtml;
                            if (str == null) {
                                a10 = c0081a.a();
                                qVar = qVar2;
                                charset = C;
                            } else {
                                qVar = qVar2;
                                switch (str.hashCode()) {
                                    case -685620710:
                                        if (str.equals("{\\an1}")) {
                                            c10 = 0;
                                            break;
                                        }
                                        c10 = 65535;
                                        break;
                                    case -685620679:
                                        if (str.equals("{\\an2}")) {
                                            c10 = 6;
                                            break;
                                        }
                                        c10 = 65535;
                                        break;
                                    case -685620648:
                                        if (str.equals("{\\an3}")) {
                                            c10 = 3;
                                            break;
                                        }
                                        c10 = 65535;
                                        break;
                                    case -685620617:
                                        if (str.equals("{\\an4}")) {
                                            c10 = 1;
                                            break;
                                        }
                                        c10 = 65535;
                                        break;
                                    case -685620586:
                                        if (str.equals("{\\an5}")) {
                                            c10 = 7;
                                            break;
                                        }
                                        c10 = 65535;
                                        break;
                                    case -685620555:
                                        if (str.equals("{\\an6}")) {
                                            c10 = 4;
                                            break;
                                        }
                                        c10 = 65535;
                                        break;
                                    case -685620524:
                                        if (str.equals("{\\an7}")) {
                                            c10 = 2;
                                            break;
                                        }
                                        c10 = 65535;
                                        break;
                                    case -685620493:
                                        if (str.equals("{\\an8}")) {
                                            c10 = '\b';
                                            break;
                                        }
                                        c10 = 65535;
                                        break;
                                    case -685620462:
                                        if (str.equals("{\\an9}")) {
                                            c10 = 5;
                                            break;
                                        }
                                        c10 = 65535;
                                        break;
                                    default:
                                        c10 = 65535;
                                        break;
                                }
                                charset = C;
                                if (c10 != 0 && c10 != 1 && c10 != 2) {
                                    if (c10 != 3 && c10 != 4 && c10 != 5) {
                                        c0081a.f7050i = 1;
                                    } else {
                                        c0081a.f7050i = 2;
                                    }
                                } else {
                                    c0081a.f7050i = 0;
                                }
                                switch (str.hashCode()) {
                                    case -685620710:
                                        if (str.equals("{\\an1}")) {
                                            c11 = 0;
                                            break;
                                        }
                                        c11 = 65535;
                                        break;
                                    case -685620679:
                                        if (str.equals("{\\an2}")) {
                                            c11 = 1;
                                            break;
                                        }
                                        c11 = 65535;
                                        break;
                                    case -685620648:
                                        if (str.equals("{\\an3}")) {
                                            c11 = 2;
                                            break;
                                        }
                                        c11 = 65535;
                                        break;
                                    case -685620617:
                                        if (str.equals("{\\an4}")) {
                                            c11 = 6;
                                            break;
                                        }
                                        c11 = 65535;
                                        break;
                                    case -685620586:
                                        if (str.equals("{\\an5}")) {
                                            c11 = 7;
                                            break;
                                        }
                                        c11 = 65535;
                                        break;
                                    case -685620555:
                                        if (str.equals("{\\an6}")) {
                                            c11 = '\b';
                                            break;
                                        }
                                        c11 = 65535;
                                        break;
                                    case -685620524:
                                        if (str.equals("{\\an7}")) {
                                            c11 = 3;
                                            break;
                                        }
                                        c11 = 65535;
                                        break;
                                    case -685620493:
                                        if (str.equals("{\\an8}")) {
                                            c11 = 4;
                                            break;
                                        }
                                        c11 = 65535;
                                        break;
                                    case -685620462:
                                        if (str.equals("{\\an9}")) {
                                            c11 = 5;
                                            break;
                                        }
                                        c11 = 65535;
                                        break;
                                    default:
                                        c11 = 65535;
                                        break;
                                }
                                if (c11 != 0 && c11 != 1) {
                                    if (c11 != 2) {
                                        if (c11 != 3 && c11 != 4 && c11 != 5) {
                                            c0081a.f7049g = 1;
                                        } else {
                                            c0081a.f7049g = 0;
                                        }
                                        i11 = 2;
                                        i12 = c0081a.f7050i;
                                        float f11 = 0.92f;
                                        if (i12 == 0) {
                                            if (i12 != 1) {
                                                if (i12 == i11) {
                                                    f10 = 0.92f;
                                                } else {
                                                    throw new IllegalArgumentException();
                                                }
                                            } else {
                                                f10 = 0.5f;
                                            }
                                        } else {
                                            f10 = 0.08f;
                                        }
                                        c0081a.h = f10;
                                        i13 = c0081a.f7049g;
                                        if (i13 == 0) {
                                            if (i13 != 1) {
                                                if (i13 != 2) {
                                                    throw new IllegalArgumentException();
                                                }
                                            } else {
                                                f11 = 0.5f;
                                            }
                                        } else {
                                            f11 = 0.08f;
                                        }
                                        c0081a.f7047e = f11;
                                        c0081a.f7048f = 0;
                                        a10 = c0081a.a();
                                    } else {
                                        i11 = 2;
                                    }
                                } else {
                                    i11 = 2;
                                }
                                c0081a.f7049g = i11;
                                i12 = c0081a.f7050i;
                                float f112 = 0.92f;
                                if (i12 == 0) {
                                }
                                c0081a.h = f10;
                                i13 = c0081a.f7049g;
                                if (i13 == 0) {
                                }
                                c0081a.f7047e = f112;
                                c0081a.f7048f = 0;
                                a10 = c0081a.a();
                            }
                            arrayList.add(a10);
                            arrayList.add(c2.a.f7026z);
                        } else {
                            qVar = qVar2;
                            charset = C;
                            k.f("SubripDecoder", "Skipping invalid timing: ".concat(h));
                        }
                        aVar = this;
                        qVar2 = qVar;
                        C = charset;
                        i14 = 0;
                    }
                }
            }
        }
    }
}
