package y3;

import ac.g;
import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import c2.a;
import d2.k;
import d2.q;
import d2.y;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import wd.d;
import y3.b;

/* compiled from: SsaDecoder.java */
/* loaded from: classes.dex */
public final class a extends u3.c {

    /* renamed from: r, reason: collision with root package name */
    public static final Pattern f36481r = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* renamed from: m, reason: collision with root package name */
    public final boolean f36482m;

    /* renamed from: n, reason: collision with root package name */
    public final xr.b f36483n;

    /* renamed from: o, reason: collision with root package name */
    public LinkedHashMap f36484o;

    /* renamed from: p, reason: collision with root package name */
    public float f36485p = -3.4028235E38f;

    /* renamed from: q, reason: collision with root package name */
    public float f36486q = -3.4028235E38f;

    public a(List<byte[]> list) {
        if (list != null && !list.isEmpty()) {
            this.f36482m = true;
            String m4 = y.m(list.get(0));
            g.c(m4.startsWith("Format:"));
            xr.b a10 = xr.b.a(m4);
            a10.getClass();
            this.f36483n = a10;
            j(new q(list.get(1)), d.f34170c);
            return;
        }
        this.f36482m = false;
        this.f36483n = null;
    }

    public static int i(long j10, ArrayList arrayList, ArrayList arrayList2) {
        int i10;
        ArrayList arrayList3;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size >= 0) {
                if (((Long) arrayList.get(size)).longValue() == j10) {
                    return size;
                }
                if (((Long) arrayList.get(size)).longValue() < j10) {
                    i10 = size + 1;
                    break;
                }
            } else {
                i10 = 0;
                break;
            }
        }
        arrayList.add(i10, Long.valueOf(j10));
        if (i10 == 0) {
            arrayList3 = new ArrayList();
        } else {
            arrayList3 = new ArrayList((Collection) arrayList2.get(i10 - 1));
        }
        arrayList2.add(i10, arrayList3);
        return i10;
    }

    public static long k(String str) {
        Matcher matcher = f36481r.matcher(str.trim());
        if (!matcher.matches()) {
            return -9223372036854775807L;
        }
        String group = matcher.group(1);
        int i10 = y.f11361a;
        return (Long.parseLong(matcher.group(4)) * 10000) + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(2)) * 60 * 1000000) + (Long.parseLong(group) * 60 * 60 * 1000000);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0225, code lost:
    
        r7.f7049g = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0227, code lost:
    
        if (r13 == null) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x022b, code lost:
    
        if (r14 == (-3.4028235E38f)) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x022f, code lost:
    
        if (r12 == (-3.4028235E38f)) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0231, code lost:
    
        r7.h = r13.x / r12;
        r7.f7047e = r13.y / r14;
        r7.f7048f = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x026c, code lost:
    
        r0 = r7.a();
        r3 = i(r9, r2, r1);
        r4 = i(r17, r2, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x027a, code lost:
    
        if (r3 >= r4) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x027c, code lost:
    
        ((java.util.List) r1.get(r3)).add(r0);
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x023f, code lost:
    
        r0 = r7.f7050i;
        r4 = 0.95f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x024b, code lost:
    
        if (r0 == 0) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x024d, code lost:
    
        if (r0 == 1) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x024f, code lost:
    
        if (r0 == 2) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0251, code lost:
    
        r0 = -3.4028235E38f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0259, code lost:
    
        r7.h = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x025b, code lost:
    
        if (r3 == 0) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x025d, code lost:
    
        if (r3 == 1) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x025f, code lost:
    
        if (r3 == 2) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0261, code lost:
    
        r4 = -3.4028235E38f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0267, code lost:
    
        r7.f7047e = r4;
        r7.f7048f = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0264, code lost:
    
        r4 = 0.5f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0266, code lost:
    
        r4 = 0.05f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0254, code lost:
    
        r0 = 0.95f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0256, code lost:
    
        r0 = 0.5f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0258, code lost:
    
        r0 = 0.05f;
     */
    @Override // u3.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final u3.d h(byte[] bArr, int i10, boolean z10) {
        xr.b bVar;
        q qVar;
        Charset charset;
        xr.b bVar2;
        b bVar3;
        long j10;
        Layout.Alignment alignment;
        int i11;
        int i12;
        int i13;
        Integer num;
        int i14;
        int i15;
        a aVar = this;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        q qVar2 = new q(bArr, i10);
        Charset C = qVar2.C();
        if (C == null) {
            C = d.f34170c;
        }
        boolean z11 = aVar.f36482m;
        if (!z11) {
            aVar.j(qVar2, C);
        }
        if (z11) {
            bVar = aVar.f36483n;
        } else {
            bVar = null;
        }
        while (true) {
            String h = qVar2.h(C);
            if (h != null) {
                if (h.startsWith("Format:")) {
                    bVar = xr.b.a(h);
                } else {
                    if (h.startsWith("Dialogue:")) {
                        if (bVar == null) {
                            k.f("SsaDecoder", "Skipping dialogue line before complete format: ".concat(h));
                        } else {
                            g.c(h.startsWith("Dialogue:"));
                            String substring = h.substring(9);
                            int i16 = bVar.f36370e;
                            String[] split = substring.split(",", i16);
                            if (split.length != i16) {
                                k.f("SsaDecoder", "Skipping dialogue line with fewer columns than format: ".concat(h));
                            } else {
                                long k10 = k(split[bVar.f36366a]);
                                if (k10 == -9223372036854775807L) {
                                    k.f("SsaDecoder", "Skipping invalid timing: ".concat(h));
                                } else {
                                    qVar = qVar2;
                                    charset = C;
                                    long k11 = k(split[bVar.f36367b]);
                                    if (k11 == -9223372036854775807L) {
                                        k.f("SsaDecoder", "Skipping invalid timing: ".concat(h));
                                        bVar2 = bVar;
                                        aVar = this;
                                        C = charset;
                                        bVar = bVar2;
                                        qVar2 = qVar;
                                    } else {
                                        LinkedHashMap linkedHashMap = aVar.f36484o;
                                        int i17 = -1;
                                        if (linkedHashMap != null && (i15 = bVar.f36368c) != -1) {
                                            bVar3 = (b) linkedHashMap.get(split[i15].trim());
                                        } else {
                                            bVar3 = null;
                                        }
                                        String str = split[bVar.f36369d];
                                        Matcher matcher = b.C0526b.f36506a.matcher(str);
                                        PointF pointF = null;
                                        while (matcher.find()) {
                                            String group = matcher.group(1);
                                            group.getClass();
                                            try {
                                                PointF a10 = b.C0526b.a(group);
                                                if (a10 != null) {
                                                    pointF = a10;
                                                }
                                            } catch (RuntimeException unused) {
                                            }
                                            try {
                                                Matcher matcher2 = b.C0526b.f36509d.matcher(group);
                                                if (matcher2.find()) {
                                                    String group2 = matcher2.group(1);
                                                    group2.getClass();
                                                    i14 = b.a(group2);
                                                } else {
                                                    i14 = -1;
                                                }
                                                if (i14 != -1) {
                                                    i17 = i14;
                                                }
                                            } catch (RuntimeException unused2) {
                                            }
                                        }
                                        String replace = b.C0526b.f36506a.matcher(str).replaceAll("").replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " ");
                                        float f10 = aVar.f36485p;
                                        float f11 = aVar.f36486q;
                                        SpannableString spannableString = new SpannableString(replace);
                                        a.C0081a c0081a = new a.C0081a();
                                        c0081a.f7043a = spannableString;
                                        if (bVar3 != null) {
                                            Integer num2 = bVar3.f36489c;
                                            if (num2 != null) {
                                                bVar2 = bVar;
                                                j10 = k11;
                                                spannableString.setSpan(new ForegroundColorSpan(num2.intValue()), 0, spannableString.length(), 33);
                                            } else {
                                                j10 = k11;
                                                bVar2 = bVar;
                                            }
                                            if (bVar3.f36495j == 3 && (num = bVar3.f36490d) != null) {
                                                spannableString.setSpan(new BackgroundColorSpan(num.intValue()), 0, spannableString.length(), 33);
                                            }
                                            float f12 = bVar3.f36491e;
                                            if (f12 != -3.4028235E38f && f11 != -3.4028235E38f) {
                                                c0081a.f7052k = f12 / f11;
                                                c0081a.f7051j = 1;
                                            }
                                            boolean z12 = bVar3.f36493g;
                                            boolean z13 = bVar3.f36492f;
                                            if (z13 && z12) {
                                                i12 = 33;
                                                i13 = 0;
                                                spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
                                            } else {
                                                i12 = 33;
                                                i13 = 0;
                                                if (z13) {
                                                    spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
                                                } else if (z12) {
                                                    spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
                                                }
                                            }
                                            if (bVar3.h) {
                                                spannableString.setSpan(new UnderlineSpan(), i13, spannableString.length(), i12);
                                            }
                                            if (bVar3.f36494i) {
                                                spannableString.setSpan(new StrikethroughSpan(), i13, spannableString.length(), i12);
                                            }
                                        } else {
                                            j10 = k11;
                                            bVar2 = bVar;
                                        }
                                        if (i17 == -1) {
                                            if (bVar3 != null) {
                                                i17 = bVar3.f36488b;
                                            } else {
                                                i17 = -1;
                                            }
                                        }
                                        switch (i17) {
                                            case -1:
                                                break;
                                            case 0:
                                            default:
                                                androidx.activity.b.n("Unknown alignment: ", i17, "SsaDecoder");
                                                break;
                                            case 1:
                                            case 4:
                                            case 7:
                                                alignment = Layout.Alignment.ALIGN_NORMAL;
                                                break;
                                            case 2:
                                            case 5:
                                            case 8:
                                                alignment = Layout.Alignment.ALIGN_CENTER;
                                                break;
                                            case 3:
                                            case 6:
                                            case 9:
                                                alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                                break;
                                        }
                                        alignment = null;
                                        c0081a.f7045c = alignment;
                                        int i18 = Integer.MIN_VALUE;
                                        switch (i17) {
                                            case -1:
                                                break;
                                            case 0:
                                            default:
                                                androidx.activity.b.n("Unknown alignment: ", i17, "SsaDecoder");
                                                break;
                                            case 1:
                                            case 4:
                                            case 7:
                                                i11 = 0;
                                                break;
                                            case 2:
                                            case 5:
                                            case 8:
                                                i11 = 1;
                                                break;
                                            case 3:
                                            case 6:
                                            case 9:
                                                i11 = 2;
                                                break;
                                        }
                                        i11 = Integer.MIN_VALUE;
                                        c0081a.f7050i = i11;
                                        switch (i17) {
                                            case -1:
                                                break;
                                            case 0:
                                            default:
                                                androidx.activity.b.n("Unknown alignment: ", i17, "SsaDecoder");
                                                break;
                                            case 1:
                                            case 2:
                                            case 3:
                                                i18 = 2;
                                                break;
                                            case 4:
                                            case 5:
                                            case 6:
                                                i18 = 1;
                                                break;
                                            case 7:
                                            case 8:
                                            case 9:
                                                i18 = 0;
                                                break;
                                        }
                                        aVar = this;
                                        C = charset;
                                        bVar = bVar2;
                                        qVar2 = qVar;
                                    }
                                }
                            }
                        }
                    }
                    qVar = qVar2;
                    charset = C;
                    bVar2 = bVar;
                    aVar = this;
                    C = charset;
                    bVar = bVar2;
                    qVar2 = qVar;
                }
            } else {
                return new c(arrayList, arrayList2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:195:0x0034 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0017 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0294 A[Catch: RuntimeException -> 0x02c8, TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x02c8, blocks: (B:49:0x01cf, B:51:0x01dd, B:52:0x01ec, B:54:0x01f0, B:55:0x01ff, B:57:0x0203, B:58:0x0212, B:60:0x0216, B:62:0x021c, B:63:0x023a, B:65:0x0240, B:68:0x0251, B:70:0x0255, B:73:0x0266, B:75:0x026a, B:78:0x027b, B:80:0x027f, B:83:0x0290, B:85:0x0294, B:87:0x029a, B:94:0x02c2, B:95:0x02af, B:107:0x0223), top: B:48:0x01cf, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(q qVar, Charset charset) {
        int i10;
        b bVar;
        String trim;
        int i11;
        Integer num;
        Integer num2;
        int i12;
        float f10;
        int i13;
        boolean z10;
        int i14;
        boolean z11;
        int i15;
        boolean z12;
        int i16;
        boolean z13;
        int i17;
        int i18;
        int parseInt;
        boolean z14;
        while (true) {
            String h = qVar.h(charset);
            if (h != null) {
                int i19 = 2;
                char c10 = '[';
                int i20 = 0;
                if ("[Script Info]".equalsIgnoreCase(h)) {
                    while (true) {
                        String h10 = qVar.h(charset);
                        if (h10 == null && (qVar.f11345c - qVar.f11344b == 0 || qVar.b(charset) != '[')) {
                            String[] split = h10.split(":");
                            if (split.length != 2) {
                                String p10 = fe.b.p(split[0].trim());
                                p10.getClass();
                                if (!p10.equals("playresx")) {
                                    if (p10.equals("playresy")) {
                                        try {
                                            this.f36486q = Float.parseFloat(split[1].trim());
                                        } catch (NumberFormatException unused) {
                                        }
                                    }
                                    String h102 = qVar.h(charset);
                                    if (h102 == null) {
                                        break;
                                    }
                                    String[] split2 = h102.split(":");
                                    if (split2.length != 2) {
                                    }
                                } else {
                                    this.f36485p = Float.parseFloat(split2[1].trim());
                                }
                            }
                        }
                    }
                } else if ("[V4+ Styles]".equalsIgnoreCase(h)) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    while (true) {
                        b.a aVar = null;
                        while (true) {
                            String h11 = qVar.h(charset);
                            if (h11 != null && (qVar.f11345c - qVar.f11344b == 0 || qVar.b(charset) != c10)) {
                                if (h11.startsWith("Format:")) {
                                    String[] split3 = TextUtils.split(h11.substring(7), ",");
                                    int i21 = -1;
                                    int i22 = -1;
                                    int i23 = -1;
                                    int i24 = -1;
                                    int i25 = -1;
                                    int i26 = -1;
                                    int i27 = -1;
                                    int i28 = -1;
                                    int i29 = -1;
                                    int i30 = -1;
                                    for (int i31 = i20; i31 < split3.length; i31++) {
                                        String p11 = fe.b.p(split3[i31].trim());
                                        p11.getClass();
                                        switch (p11.hashCode()) {
                                            case -1178781136:
                                                if (p11.equals("italic")) {
                                                    i10 = i20;
                                                    break;
                                                }
                                                break;
                                            case -1026963764:
                                                if (p11.equals("underline")) {
                                                    i10 = 1;
                                                    break;
                                                }
                                                break;
                                            case -192095652:
                                                if (p11.equals("strikeout")) {
                                                    i10 = i19;
                                                    break;
                                                }
                                                break;
                                            case -70925746:
                                                if (p11.equals("primarycolour")) {
                                                    i10 = 3;
                                                    break;
                                                }
                                                break;
                                            case 3029637:
                                                if (p11.equals("bold")) {
                                                    i10 = 4;
                                                    break;
                                                }
                                                break;
                                            case 3373707:
                                                if (p11.equals("name")) {
                                                    i10 = 5;
                                                    break;
                                                }
                                                break;
                                            case 366554320:
                                                if (p11.equals("fontsize")) {
                                                    i10 = 6;
                                                    break;
                                                }
                                                break;
                                            case 767321349:
                                                if (p11.equals("borderstyle")) {
                                                    i10 = 7;
                                                    break;
                                                }
                                                break;
                                            case 1767875043:
                                                if (p11.equals("alignment")) {
                                                    i10 = 8;
                                                    break;
                                                }
                                                break;
                                            case 1988365454:
                                                if (p11.equals("outlinecolour")) {
                                                    i10 = 9;
                                                    break;
                                                }
                                                break;
                                        }
                                        i10 = -1;
                                        switch (i10) {
                                            case 0:
                                                i27 = i31;
                                                break;
                                            case 1:
                                                i28 = i31;
                                                break;
                                            case 2:
                                                i29 = i31;
                                                break;
                                            case 3:
                                                i23 = i31;
                                                break;
                                            case 4:
                                                i26 = i31;
                                                break;
                                            case 5:
                                                i21 = i31;
                                                break;
                                            case 6:
                                                i25 = i31;
                                                break;
                                            case 7:
                                                i30 = i31;
                                                break;
                                            case 8:
                                                i22 = i31;
                                                break;
                                            case 9:
                                                i24 = i31;
                                                break;
                                        }
                                    }
                                    if (i21 != -1) {
                                        aVar = new b.a(i21, i22, i23, i24, i25, i26, i27, i28, i29, i30, split3.length);
                                        c10 = '[';
                                    }
                                } else {
                                    if (h11.startsWith("Style:")) {
                                        if (aVar == null) {
                                            k.f("SsaDecoder", "Skipping 'Style:' line before 'Format:' line: ".concat(h11));
                                        } else {
                                            g.c(h11.startsWith("Style:"));
                                            String[] split4 = TextUtils.split(h11.substring(6), ",");
                                            int length = split4.length;
                                            int i32 = aVar.f36505k;
                                            if (length != i32) {
                                                Object[] objArr = new Object[3];
                                                objArr[i20] = Integer.valueOf(i32);
                                                objArr[1] = Integer.valueOf(split4.length);
                                                objArr[i19] = h11;
                                                k.f("SsaStyle", y.l("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", objArr));
                                            } else {
                                                try {
                                                    trim = split4[aVar.f36496a].trim();
                                                    int i33 = aVar.f36497b;
                                                    if (i33 != -1) {
                                                        i11 = b.a(split4[i33].trim());
                                                    } else {
                                                        i11 = -1;
                                                    }
                                                    int i34 = aVar.f36498c;
                                                    if (i34 != -1) {
                                                        num = b.c(split4[i34].trim());
                                                    } else {
                                                        num = null;
                                                    }
                                                    int i35 = aVar.f36499d;
                                                    if (i35 != -1) {
                                                        num2 = b.c(split4[i35].trim());
                                                    } else {
                                                        num2 = null;
                                                    }
                                                    i12 = aVar.f36500e;
                                                } catch (RuntimeException e10) {
                                                    k.g("SsaStyle", "Skipping malformed 'Style:' line: '" + h11 + "'", e10);
                                                }
                                                if (i12 != -1) {
                                                    String trim2 = split4[i12].trim();
                                                    try {
                                                        f10 = Float.parseFloat(trim2);
                                                    } catch (NumberFormatException e11) {
                                                        k.g("SsaStyle", "Failed to parse font size: '" + trim2 + "'", e11);
                                                    }
                                                    float f11 = f10;
                                                    i13 = aVar.f36501f;
                                                    if (i13 == -1 && b.b(split4[i13].trim())) {
                                                        z10 = true;
                                                    } else {
                                                        z10 = false;
                                                    }
                                                    i14 = aVar.f36502g;
                                                    if (i14 == -1 && b.b(split4[i14].trim())) {
                                                        z11 = true;
                                                    } else {
                                                        z11 = false;
                                                    }
                                                    i15 = aVar.h;
                                                    if (i15 == -1 && b.b(split4[i15].trim())) {
                                                        z12 = true;
                                                    } else {
                                                        z12 = false;
                                                    }
                                                    i16 = aVar.f36503i;
                                                    if (i16 == -1 && b.b(split4[i16].trim())) {
                                                        z13 = true;
                                                    } else {
                                                        z13 = false;
                                                    }
                                                    i17 = aVar.f36504j;
                                                    if (i17 != -1) {
                                                        String trim3 = split4[i17].trim();
                                                        try {
                                                            parseInt = Integer.parseInt(trim3.trim());
                                                            if (parseInt != 1 && parseInt != 3) {
                                                                z14 = false;
                                                            } else {
                                                                z14 = true;
                                                            }
                                                        } catch (NumberFormatException unused2) {
                                                        }
                                                        if (z14) {
                                                            i18 = parseInt;
                                                            bVar = new b(trim, i11, num, num2, f11, z10, z11, z12, z13, i18);
                                                            if (bVar != null) {
                                                                linkedHashMap.put(bVar.f36487a, bVar);
                                                            }
                                                        }
                                                        k.f("SsaStyle", "Ignoring unknown BorderStyle: " + trim3);
                                                    }
                                                    i18 = -1;
                                                    bVar = new b(trim, i11, num, num2, f11, z10, z11, z12, z13, i18);
                                                    if (bVar != null) {
                                                    }
                                                }
                                                f10 = -3.4028235E38f;
                                                float f112 = f10;
                                                i13 = aVar.f36501f;
                                                if (i13 == -1) {
                                                }
                                                z10 = false;
                                                i14 = aVar.f36502g;
                                                if (i14 == -1) {
                                                }
                                                z11 = false;
                                                i15 = aVar.h;
                                                if (i15 == -1) {
                                                }
                                                z12 = false;
                                                i16 = aVar.f36503i;
                                                if (i16 == -1) {
                                                }
                                                z13 = false;
                                                i17 = aVar.f36504j;
                                                if (i17 != -1) {
                                                }
                                                i18 = -1;
                                                bVar = new b(trim, i11, num, num2, f112, z10, z11, z12, z13, i18);
                                                if (bVar != null) {
                                                }
                                            }
                                            bVar = null;
                                            if (bVar != null) {
                                            }
                                        }
                                    }
                                    i19 = 2;
                                    c10 = '[';
                                    i20 = 0;
                                }
                            }
                        }
                        c10 = '[';
                    }
                    this.f36484o = linkedHashMap;
                } else if ("[V4 Styles]".equalsIgnoreCase(h)) {
                    k.e("SsaDecoder", "[V4 Styles] are not supported");
                } else if ("[Events]".equalsIgnoreCase(h)) {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
