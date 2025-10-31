package a4;

import a2.p;
import android.text.Layout;
import android.text.TextUtils;
import androidx.media3.extractor.text.SubtitleDecoderException;
import d2.k;
import d2.y;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import xd.b0;
import xd.p0;
import xd.u0;
import xd.v0;
import xd.w0;
import xd.x;
import xd.x0;

/* compiled from: TtmlDecoder.java */
/* loaded from: classes.dex */
public final class c extends u3.c {

    /* renamed from: n, reason: collision with root package name */
    public static final Pattern f255n = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* renamed from: o, reason: collision with root package name */
    public static final Pattern f256o = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* renamed from: p, reason: collision with root package name */
    public static final Pattern f257p = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* renamed from: q, reason: collision with root package name */
    public static final Pattern f258q = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* renamed from: r, reason: collision with root package name */
    public static final Pattern f259r = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");

    /* renamed from: s, reason: collision with root package name */
    public static final Pattern f260s = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");

    /* renamed from: t, reason: collision with root package name */
    public static final Pattern f261t = Pattern.compile("^(\\d+) (\\d+)$");
    public static final b u = new b(30.0f, 1, 1);

    /* renamed from: v, reason: collision with root package name */
    public static final a f262v = new a(15);

    /* renamed from: m, reason: collision with root package name */
    public final XmlPullParserFactory f263m;

    /* compiled from: TtmlDecoder.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f264a;

        public a(int i10) {
            this.f264a = i10;
        }
    }

    /* compiled from: TtmlDecoder.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final float f265a;

        /* renamed from: b, reason: collision with root package name */
        public final int f266b;

        /* renamed from: c, reason: collision with root package name */
        public final int f267c;

        public b(float f10, int i10, int i11) {
            this.f265a = f10;
            this.f266b = i10;
            this.f267c = i11;
        }
    }

    /* compiled from: TtmlDecoder.java */
    /* renamed from: a4.c$c, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0000c {

        /* renamed from: a, reason: collision with root package name */
        public final int f268a;

        /* renamed from: b, reason: collision with root package name */
        public final int f269b;

        public C0000c(int i10, int i11) {
            this.f268a = i10;
            this.f269b = i11;
        }
    }

    public c() {
        try {
            XmlPullParserFactory newInstance = XmlPullParserFactory.newInstance();
            this.f263m = newInstance;
            newInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e10) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e10);
        }
    }

    public static f i(f fVar) {
        if (fVar == null) {
            return new f();
        }
        return fVar;
    }

    public static boolean j(String str) {
        if (!str.equals("tt") && !str.equals("head") && !str.equals("body") && !str.equals("div") && !str.equals("p") && !str.equals("span") && !str.equals("br") && !str.equals("style") && !str.equals("styling") && !str.equals("layout") && !str.equals("region") && !str.equals("metadata") && !str.equals("image") && !str.equals("data") && !str.equals("information")) {
            return false;
        }
        return true;
    }

    public static Layout.Alignment k(String str) {
        String p10 = fe.b.p(str);
        p10.getClass();
        char c10 = 65535;
        switch (p10.hashCode()) {
            case -1364013995:
                if (p10.equals("center")) {
                    c10 = 0;
                    break;
                }
                break;
            case 100571:
                if (p10.equals("end")) {
                    c10 = 1;
                    break;
                }
                break;
            case 3317767:
                if (p10.equals("left")) {
                    c10 = 2;
                    break;
                }
                break;
            case 108511772:
                if (p10.equals("right")) {
                    c10 = 3;
                    break;
                }
                break;
            case 109757538:
                if (p10.equals("start")) {
                    c10 = 4;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return Layout.Alignment.ALIGN_CENTER;
            case 1:
            case 3:
                return Layout.Alignment.ALIGN_OPPOSITE;
            case 2:
            case 4:
                return Layout.Alignment.ALIGN_NORMAL;
            default:
                return null;
        }
    }

    public static a l(XmlPullParser xmlPullParser, a aVar) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return aVar;
        }
        Matcher matcher = f261t.matcher(attributeValue);
        if (!matcher.matches()) {
            k.f("TtmlDecoder", "Ignoring malformed cell resolution: ".concat(attributeValue));
            return aVar;
        }
        try {
            String group = matcher.group(1);
            group.getClass();
            int parseInt = Integer.parseInt(group);
            String group2 = matcher.group(2);
            group2.getClass();
            int parseInt2 = Integer.parseInt(group2);
            if (parseInt != 0 && parseInt2 != 0) {
                return new a(parseInt2);
            }
            throw new SubtitleDecoderException("Invalid cell resolution " + parseInt + " " + parseInt2);
        } catch (NumberFormatException unused) {
            k.f("TtmlDecoder", "Ignoring malformed cell resolution: ".concat(attributeValue));
            return aVar;
        }
    }

    public static void m(String str, f fVar) {
        Matcher matcher;
        int i10 = y.f11361a;
        String[] split = str.split("\\s+", -1);
        int length = split.length;
        Pattern pattern = f257p;
        if (length == 1) {
            matcher = pattern.matcher(str);
        } else if (split.length == 2) {
            matcher = pattern.matcher(split[1]);
            k.f("TtmlDecoder", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        } else {
            throw new SubtitleDecoderException(a0.f.k(new StringBuilder("Invalid number of entries for fontSize: "), split.length, "."));
        }
        if (matcher.matches()) {
            String group = matcher.group(3);
            group.getClass();
            group.hashCode();
            char c10 = 65535;
            switch (group.hashCode()) {
                case 37:
                    if (group.equals("%")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 3240:
                    if (group.equals("em")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 3592:
                    if (group.equals("px")) {
                        c10 = 2;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    fVar.f299j = 3;
                    break;
                case 1:
                    fVar.f299j = 2;
                    break;
                case 2:
                    fVar.f299j = 1;
                    break;
                default:
                    throw new SubtitleDecoderException(a0.f.i("Invalid unit for fontSize: '", group, "'."));
            }
            String group2 = matcher.group(1);
            group2.getClass();
            fVar.f300k = Float.parseFloat(group2);
            return;
        }
        throw new SubtitleDecoderException(a0.f.i("Invalid expression for fontSize: '", str, "'."));
    }

    public static b n(XmlPullParser xmlPullParser) {
        int i10;
        float f10;
        int i11;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        if (attributeValue != null) {
            i10 = Integer.parseInt(attributeValue);
        } else {
            i10 = 30;
        }
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            int i12 = y.f11361a;
            if (attributeValue2.split(" ", -1).length == 2) {
                f10 = Integer.parseInt(r2[0]) / Integer.parseInt(r2[1]);
            } else {
                throw new SubtitleDecoderException("frameRateMultiplier doesn't have 2 parts");
            }
        } else {
            f10 = 1.0f;
        }
        b bVar = u;
        int i13 = bVar.f266b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i13 = Integer.parseInt(attributeValue3);
        }
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i11 = Integer.parseInt(attributeValue4);
        } else {
            i11 = bVar.f267c;
        }
        return new b(i10 * f10, i13, i11);
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0229, code lost:
    
        if (nd.d.i(r20, "metadata") != false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x022b, code lost:
    
        r20.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0234, code lost:
    
        if (nd.d.i(r20, "image") == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0236, code lost:
    
        r6 = nd.d.d(r20, "id");
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x023a, code lost:
    
        if (r6 == null) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x023c, code lost:
    
        r25.put(r6, r20.nextText());
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x024c, code lost:
    
        if (nd.d.e(r20, "metadata") == false) goto L119;
     */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0219  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void o(XmlPullParser xmlPullParser, HashMap hashMap, a aVar, C0000c c0000c, HashMap hashMap2, HashMap hashMap3) {
        e eVar;
        e eVar2;
        float parseFloat;
        float parseFloat2;
        float parseFloat3;
        float parseFloat4;
        a aVar2;
        int i10;
        float f10;
        String d5;
        int i11;
        char c10;
        String[] split;
        do {
            xmlPullParser.next();
            if (nd.d.i(xmlPullParser, "style")) {
                String d10 = nd.d.d(xmlPullParser, "style");
                f q10 = q(xmlPullParser, new f());
                if (d10 != null) {
                    String trim = d10.trim();
                    if (trim.isEmpty()) {
                        split = new String[0];
                    } else {
                        int i12 = y.f11361a;
                        split = trim.split("\\s+", -1);
                    }
                    for (String str : split) {
                        q10.a((f) hashMap.get(str));
                    }
                }
                String str2 = q10.f301l;
                if (str2 != null) {
                    hashMap.put(str2, q10);
                }
            } else if (nd.d.i(xmlPullParser, "region")) {
                String d11 = nd.d.d(xmlPullParser, "id");
                if (d11 != null) {
                    String d12 = nd.d.d(xmlPullParser, "origin");
                    if (d12 != null) {
                        Pattern pattern = f259r;
                        Matcher matcher = pattern.matcher(d12);
                        Pattern pattern2 = f260s;
                        Matcher matcher2 = pattern2.matcher(d12);
                        if (matcher.matches()) {
                            try {
                                String group = matcher.group(1);
                                group.getClass();
                                parseFloat = Float.parseFloat(group) / 100.0f;
                                String group2 = matcher.group(2);
                                group2.getClass();
                                parseFloat2 = Float.parseFloat(group2) / 100.0f;
                            } catch (NumberFormatException unused) {
                                k.f("TtmlDecoder", "Ignoring region with malformed origin: ".concat(d12));
                            }
                        } else if (matcher2.matches()) {
                            if (c0000c == null) {
                                k.f("TtmlDecoder", "Ignoring region with missing tts:extent: ".concat(d12));
                            } else {
                                try {
                                    String group3 = matcher2.group(1);
                                    group3.getClass();
                                    int parseInt = Integer.parseInt(group3);
                                    String group4 = matcher2.group(2);
                                    group4.getClass();
                                    float f11 = parseInt / c0000c.f268a;
                                    float parseInt2 = Integer.parseInt(group4) / c0000c.f269b;
                                    parseFloat = f11;
                                    parseFloat2 = parseInt2;
                                } catch (NumberFormatException unused2) {
                                    k.f("TtmlDecoder", "Ignoring region with malformed origin: ".concat(d12));
                                }
                            }
                        } else {
                            k.f("TtmlDecoder", "Ignoring region with unsupported origin: ".concat(d12));
                        }
                        String d13 = nd.d.d(xmlPullParser, "extent");
                        if (d13 != null) {
                            Matcher matcher3 = pattern.matcher(d13);
                            Matcher matcher4 = pattern2.matcher(d13);
                            if (matcher3.matches()) {
                                try {
                                    String group5 = matcher3.group(1);
                                    group5.getClass();
                                    parseFloat3 = Float.parseFloat(group5) / 100.0f;
                                    String group6 = matcher3.group(2);
                                    group6.getClass();
                                    parseFloat4 = Float.parseFloat(group6) / 100.0f;
                                } catch (NumberFormatException unused3) {
                                    k.f("TtmlDecoder", "Ignoring region with malformed extent: ".concat(d12));
                                }
                            } else if (matcher4.matches()) {
                                if (c0000c == null) {
                                    k.f("TtmlDecoder", "Ignoring region with missing tts:extent: ".concat(d12));
                                } else {
                                    try {
                                        String group7 = matcher4.group(1);
                                        group7.getClass();
                                        int parseInt3 = Integer.parseInt(group7);
                                        String group8 = matcher4.group(2);
                                        group8.getClass();
                                        parseFloat3 = parseInt3 / c0000c.f268a;
                                        parseFloat4 = Integer.parseInt(group8) / c0000c.f269b;
                                    } catch (NumberFormatException unused4) {
                                        k.f("TtmlDecoder", "Ignoring region with malformed extent: ".concat(d12));
                                    }
                                }
                            } else {
                                k.f("TtmlDecoder", "Ignoring region with unsupported extent: ".concat(d12));
                            }
                            String d14 = nd.d.d(xmlPullParser, "displayAlign");
                            if (d14 != null) {
                                String p10 = fe.b.p(d14);
                                p10.getClass();
                                if (!p10.equals("center")) {
                                    if (p10.equals("after")) {
                                        aVar2 = aVar;
                                        f10 = parseFloat2 + parseFloat4;
                                        i10 = 2;
                                    }
                                } else {
                                    f10 = (parseFloat4 / 2.0f) + parseFloat2;
                                    i10 = 1;
                                    aVar2 = aVar;
                                }
                                float f12 = 1.0f / aVar2.f264a;
                                d5 = nd.d.d(xmlPullParser, "writingMode");
                                if (d5 != null) {
                                    String p11 = fe.b.p(d5);
                                    p11.getClass();
                                    switch (p11.hashCode()) {
                                        case 3694:
                                            if (p11.equals("tb")) {
                                                c10 = 0;
                                                break;
                                            }
                                            break;
                                        case 3553396:
                                            if (p11.equals("tblr")) {
                                                c10 = 1;
                                                break;
                                            }
                                            break;
                                        case 3553576:
                                            if (p11.equals("tbrl")) {
                                                c10 = 2;
                                                break;
                                            }
                                            break;
                                    }
                                    c10 = 65535;
                                    switch (c10) {
                                        case 0:
                                        case 1:
                                            i11 = 2;
                                            break;
                                        case 2:
                                            i11 = 1;
                                            break;
                                    }
                                    eVar = new e(d11, parseFloat, f10, 0, i10, parseFloat3, parseFloat4, 1, f12, i11);
                                    eVar2 = eVar;
                                    if (eVar2 != null) {
                                        hashMap2.put(eVar2.f282a, eVar2);
                                    }
                                }
                                i11 = Integer.MIN_VALUE;
                                eVar = new e(d11, parseFloat, f10, 0, i10, parseFloat3, parseFloat4, 1, f12, i11);
                                eVar2 = eVar;
                                if (eVar2 != null) {
                                }
                            }
                            aVar2 = aVar;
                            i10 = 0;
                            f10 = parseFloat2;
                            float f122 = 1.0f / aVar2.f264a;
                            d5 = nd.d.d(xmlPullParser, "writingMode");
                            if (d5 != null) {
                            }
                            i11 = Integer.MIN_VALUE;
                            eVar = new e(d11, parseFloat, f10, 0, i10, parseFloat3, parseFloat4, 1, f122, i11);
                            eVar2 = eVar;
                            if (eVar2 != null) {
                            }
                        } else {
                            k.f("TtmlDecoder", "Ignoring region without an extent");
                        }
                    } else {
                        k.f("TtmlDecoder", "Ignoring region without an origin");
                    }
                }
                eVar = null;
                eVar2 = eVar;
                if (eVar2 != null) {
                }
            }
        } while (!nd.d.e(xmlPullParser, "head"));
    }

    public static d p(XmlPullParser xmlPullParser, d dVar, HashMap hashMap, b bVar) {
        long j10;
        long j11;
        char c10;
        String[] split;
        int attributeCount = xmlPullParser.getAttributeCount();
        f q10 = q(xmlPullParser, null);
        String[] strArr = null;
        String str = null;
        String str2 = "";
        long j12 = -9223372036854775807L;
        long j13 = -9223372036854775807L;
        long j14 = -9223372036854775807L;
        for (int i10 = 0; i10 < attributeCount; i10++) {
            String attributeName = xmlPullParser.getAttributeName(i10);
            String attributeValue = xmlPullParser.getAttributeValue(i10);
            attributeName.getClass();
            switch (attributeName.hashCode()) {
                case -934795532:
                    if (attributeName.equals("region")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 99841:
                    if (attributeName.equals("dur")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 100571:
                    if (attributeName.equals("end")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 93616297:
                    if (attributeName.equals("begin")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 109780401:
                    if (attributeName.equals("style")) {
                        c10 = 4;
                        break;
                    }
                    break;
                case 1292595405:
                    if (attributeName.equals("backgroundImage")) {
                        c10 = 5;
                        break;
                    }
                    break;
            }
            c10 = 65535;
            if (c10 != 0) {
                if (c10 != 1) {
                    if (c10 != 2) {
                        if (c10 != 3) {
                            if (c10 != 4) {
                                if (c10 == 5 && attributeValue.startsWith("#")) {
                                    str = attributeValue.substring(1);
                                }
                            } else {
                                String trim = attributeValue.trim();
                                if (trim.isEmpty()) {
                                    split = new String[0];
                                } else {
                                    int i11 = y.f11361a;
                                    split = trim.split("\\s+", -1);
                                }
                                if (split.length > 0) {
                                    strArr = split;
                                }
                            }
                        } else {
                            j12 = r(attributeValue, bVar);
                        }
                    } else {
                        j13 = r(attributeValue, bVar);
                    }
                } else {
                    j14 = r(attributeValue, bVar);
                }
            } else if (hashMap.containsKey(attributeValue)) {
                str2 = attributeValue;
            }
        }
        if (dVar != null) {
            long j15 = dVar.f273d;
            j10 = -9223372036854775807L;
            if (j15 != -9223372036854775807L) {
                if (j12 != -9223372036854775807L) {
                    j12 += j15;
                }
                if (j13 != -9223372036854775807L) {
                    j13 += j15;
                }
            }
        } else {
            j10 = -9223372036854775807L;
        }
        if (j13 == j10) {
            if (j14 != j10) {
                j11 = j12 + j14;
            } else if (dVar != null) {
                long j16 = dVar.f274e;
                if (j16 != j10) {
                    j11 = j16;
                }
            }
            return new d(xmlPullParser.getName(), null, j12, j11, q10, strArr, str2, str, dVar);
        }
        j11 = j13;
        return new d(xmlPullParser.getName(), null, j12, j11, q10, strArr, str2, str, dVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x037f, code lost:
    
        switch(r4) {
            case 0: goto L232;
            case 1: goto L231;
            case 2: goto L230;
            case 3: goto L229;
            case 4: goto L232;
            case 5: goto L229;
            default: goto L306;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0384, code lost:
    
        r15 = i(r15);
        r15.f302m = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x038c, code lost:
    
        r15 = i(r15);
        r15.f302m = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0394, code lost:
    
        r15 = i(r15);
        r15.f302m = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x039c, code lost:
    
        r15 = i(r15);
        r15.f302m = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0405, code lost:
    
        switch(r4) {
            case 0: goto L261;
            case 1: goto L260;
            case 2: goto L259;
            case 3: goto L258;
            default: goto L307;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x0409, code lost:
    
        r15 = i(r15);
        r15.f296f = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0410, code lost:
    
        r15 = i(r15);
        r15.f296f = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x0417, code lost:
    
        r15 = i(r15);
        r15.f297g = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x041e, code lost:
    
        r15 = i(r15);
        r15.f297g = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01ea, code lost:
    
        if (r3.equals("auto") != false) goto L131;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0281  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static f q(XmlPullParser xmlPullParser, f fVar) {
        char c10;
        float min;
        a4.b bVar;
        x xVar;
        char c11;
        int i10;
        v0 d5;
        Object[] objArr;
        int i11;
        int hashCode;
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i12 = 0; i12 < attributeCount; i12++) {
            String attributeValue = xmlPullParser.getAttributeValue(i12);
            String attributeName = xmlPullParser.getAttributeName(i12);
            attributeName.getClass();
            int i13 = 3;
            int i14 = -1;
            boolean z10 = true;
            switch (attributeName.hashCode()) {
                case -1550943582:
                    if (attributeName.equals("fontStyle")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -1224696685:
                    if (attributeName.equals("fontFamily")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case -1065511464:
                    if (attributeName.equals("textAlign")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case -879295043:
                    if (attributeName.equals("textDecoration")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case -734428249:
                    if (attributeName.equals("fontWeight")) {
                        c10 = 4;
                        break;
                    }
                    break;
                case 3355:
                    if (attributeName.equals("id")) {
                        c10 = 5;
                        break;
                    }
                    break;
                case 3511770:
                    if (attributeName.equals("ruby")) {
                        c10 = 6;
                        break;
                    }
                    break;
                case 94842723:
                    if (attributeName.equals("color")) {
                        c10 = 7;
                        break;
                    }
                    break;
                case 109403361:
                    if (attributeName.equals("shear")) {
                        c10 = '\b';
                        break;
                    }
                    break;
                case 110138194:
                    if (attributeName.equals("textCombine")) {
                        c10 = '\t';
                        break;
                    }
                    break;
                case 365601008:
                    if (attributeName.equals("fontSize")) {
                        c10 = '\n';
                        break;
                    }
                    break;
                case 921125321:
                    if (attributeName.equals("textEmphasis")) {
                        c10 = 11;
                        break;
                    }
                    break;
                case 1115953443:
                    if (attributeName.equals("rubyPosition")) {
                        c10 = '\f';
                        break;
                    }
                    break;
                case 1287124693:
                    if (attributeName.equals("backgroundColor")) {
                        c10 = '\r';
                        break;
                    }
                    break;
                case 1754920356:
                    if (attributeName.equals("multiRowAlign")) {
                        c10 = 14;
                        break;
                    }
                    break;
            }
            c10 = 65535;
            switch (c10) {
                case 0:
                    fVar = i(fVar);
                    fVar.f298i = "italic".equalsIgnoreCase(attributeValue) ? 1 : 0;
                    break;
                case 1:
                    fVar = i(fVar);
                    fVar.f291a = attributeValue;
                    break;
                case 2:
                    fVar = i(fVar);
                    fVar.f304o = k(attributeValue);
                    break;
                case 3:
                    String p10 = fe.b.p(attributeValue);
                    p10.getClass();
                    p10.hashCode();
                    char c12 = 65535;
                    switch (p10.hashCode()) {
                        case -1461280213:
                            if (p10.equals("nounderline")) {
                                c12 = 0;
                                break;
                            }
                            break;
                        case -1026963764:
                            if (p10.equals("underline")) {
                                c12 = 1;
                                break;
                            }
                            break;
                        case 913457136:
                            if (p10.equals("nolinethrough")) {
                                c12 = 2;
                                break;
                            }
                            break;
                        case 1679736913:
                            if (p10.equals("linethrough")) {
                                c12 = 3;
                                break;
                            }
                            break;
                    }
                case 4:
                    fVar = i(fVar);
                    fVar.h = "bold".equalsIgnoreCase(attributeValue) ? 1 : 0;
                    break;
                case 5:
                    if ("style".equals(xmlPullParser.getName())) {
                        fVar = i(fVar);
                        fVar.f301l = attributeValue;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    String p11 = fe.b.p(attributeValue);
                    p11.getClass();
                    p11.hashCode();
                    char c13 = 65535;
                    switch (p11.hashCode()) {
                        case -618561360:
                            if (p11.equals("baseContainer")) {
                                c13 = 0;
                                break;
                            }
                            break;
                        case -410956671:
                            if (p11.equals("container")) {
                                c13 = 1;
                                break;
                            }
                            break;
                        case -250518009:
                            if (p11.equals("delimiter")) {
                                c13 = 2;
                                break;
                            }
                            break;
                        case -136074796:
                            if (p11.equals("textContainer")) {
                                c13 = 3;
                                break;
                            }
                            break;
                        case 3016401:
                            if (p11.equals("base")) {
                                c13 = 4;
                                break;
                            }
                            break;
                        case 3556653:
                            if (p11.equals("text")) {
                                c13 = 5;
                                break;
                            }
                            break;
                    }
                case 7:
                    fVar = i(fVar);
                    try {
                        fVar.f292b = d2.c.a(attributeValue, false);
                        fVar.f293c = true;
                        break;
                    } catch (IllegalArgumentException unused) {
                        p.p("Failed parsing color value: ", attributeValue, "TtmlDecoder");
                        break;
                    }
                case '\b':
                    fVar = i(fVar);
                    Matcher matcher = f258q.matcher(attributeValue);
                    if (!matcher.matches()) {
                        p.p("Invalid value for shear: ", attributeValue, "TtmlDecoder");
                    } else {
                        try {
                            String group = matcher.group(1);
                            group.getClass();
                            min = Math.min(100.0f, Math.max(-100.0f, Float.parseFloat(group)));
                        } catch (NumberFormatException e10) {
                            k.g("TtmlDecoder", "Failed to parse shear: " + attributeValue, e10);
                        }
                        fVar.f308s = min;
                        break;
                    }
                    min = Float.MAX_VALUE;
                    fVar.f308s = min;
                case '\t':
                    String p12 = fe.b.p(attributeValue);
                    p12.getClass();
                    if (!p12.equals("all")) {
                        if (p12.equals("none")) {
                            fVar = i(fVar);
                            fVar.f306q = 0;
                            break;
                        } else {
                            break;
                        }
                    } else {
                        fVar = i(fVar);
                        fVar.f306q = 1;
                        break;
                    }
                case '\n':
                    try {
                        fVar = i(fVar);
                        m(attributeValue, fVar);
                        break;
                    } catch (SubtitleDecoderException unused2) {
                        p.p("Failed parsing fontSize value: ", attributeValue, "TtmlDecoder");
                        break;
                    }
                case 11:
                    fVar = i(fVar);
                    Pattern pattern = a4.b.f248d;
                    if (attributeValue != null) {
                        String p13 = fe.b.p(attributeValue.trim());
                        if (!p13.isEmpty()) {
                            String[] split = TextUtils.split(p13, a4.b.f248d);
                            int length = split.length;
                            if (length != 0) {
                                if (length != 1) {
                                    xVar = x.q(split.length, (Object[]) split.clone());
                                } else {
                                    xVar = new x0(split[0]);
                                }
                            } else {
                                xVar = p0.f35487r;
                            }
                            String str = (String) b0.a(new u0(w0.d(a4.b.h, xVar)), "outside");
                            int hashCode2 = str.hashCode();
                            if (hashCode2 != -1392885889) {
                                if (hashCode2 != -1106037339) {
                                    if (hashCode2 == 92734940 && str.equals("after")) {
                                        c11 = 0;
                                        if (c11 == 0) {
                                            if (c11 != 1) {
                                                i10 = 1;
                                            } else {
                                                i10 = -2;
                                            }
                                        } else {
                                            i10 = 2;
                                        }
                                        d5 = w0.d(a4.b.f249e, xVar);
                                        if (d5.isEmpty()) {
                                            String str2 = (String) new u0(d5).next();
                                            int hashCode3 = str2.hashCode();
                                            if (hashCode3 == 3005871) {
                                                break;
                                            } else {
                                                if (hashCode3 == 3387192 && str2.equals("none")) {
                                                    z10 = false;
                                                    if (!z10) {
                                                        i14 = 0;
                                                    }
                                                    bVar = new a4.b(i14, 0, i10);
                                                }
                                                z10 = -1;
                                                if (!z10) {
                                                }
                                                bVar = new a4.b(i14, 0, i10);
                                            }
                                        } else {
                                            v0 d10 = w0.d(a4.b.f251g, xVar);
                                            v0 d11 = w0.d(a4.b.f250f, xVar);
                                            if (d10.isEmpty() && d11.isEmpty()) {
                                                bVar = new a4.b(-1, 0, i10);
                                            } else {
                                                String str3 = (String) b0.a(new u0(d10), "filled");
                                                int hashCode4 = str3.hashCode();
                                                if (hashCode4 != -1274499742) {
                                                    if (hashCode4 == 3417674 && str3.equals("open")) {
                                                        objArr = false;
                                                        if (objArr == false) {
                                                            i11 = 1;
                                                        } else {
                                                            i11 = 2;
                                                        }
                                                        String str4 = (String) b0.a(new u0(d11), "circle");
                                                        hashCode = str4.hashCode();
                                                        if (hashCode == -1360216880) {
                                                            if (hashCode != -905816648) {
                                                                if (hashCode == 99657 && str4.equals("dot")) {
                                                                    i14 = 0;
                                                                }
                                                            } else if (str4.equals("sesame")) {
                                                                i14 = 1;
                                                            }
                                                        } else if (str4.equals("circle")) {
                                                            i14 = 2;
                                                        }
                                                        if (i14 == 0) {
                                                            if (i14 != 1) {
                                                                i13 = 1;
                                                            }
                                                        } else {
                                                            i13 = 2;
                                                        }
                                                        bVar = new a4.b(i13, i11, i10);
                                                    }
                                                    objArr = -1;
                                                    if (objArr == false) {
                                                    }
                                                    String str42 = (String) b0.a(new u0(d11), "circle");
                                                    hashCode = str42.hashCode();
                                                    if (hashCode == -1360216880) {
                                                    }
                                                    if (i14 == 0) {
                                                    }
                                                    bVar = new a4.b(i13, i11, i10);
                                                } else {
                                                    if (str3.equals("filled")) {
                                                        objArr = true;
                                                        if (objArr == false) {
                                                        }
                                                        String str422 = (String) b0.a(new u0(d11), "circle");
                                                        hashCode = str422.hashCode();
                                                        if (hashCode == -1360216880) {
                                                        }
                                                        if (i14 == 0) {
                                                        }
                                                        bVar = new a4.b(i13, i11, i10);
                                                    }
                                                    objArr = -1;
                                                    if (objArr == false) {
                                                    }
                                                    String str4222 = (String) b0.a(new u0(d11), "circle");
                                                    hashCode = str4222.hashCode();
                                                    if (hashCode == -1360216880) {
                                                    }
                                                    if (i14 == 0) {
                                                    }
                                                    bVar = new a4.b(i13, i11, i10);
                                                }
                                            }
                                        }
                                        fVar.f307r = bVar;
                                        break;
                                    }
                                    c11 = 65535;
                                    if (c11 == 0) {
                                    }
                                    d5 = w0.d(a4.b.f249e, xVar);
                                    if (d5.isEmpty()) {
                                    }
                                    fVar.f307r = bVar;
                                } else {
                                    if (str.equals("outside")) {
                                        c11 = 1;
                                        if (c11 == 0) {
                                        }
                                        d5 = w0.d(a4.b.f249e, xVar);
                                        if (d5.isEmpty()) {
                                        }
                                        fVar.f307r = bVar;
                                    }
                                    c11 = 65535;
                                    if (c11 == 0) {
                                    }
                                    d5 = w0.d(a4.b.f249e, xVar);
                                    if (d5.isEmpty()) {
                                    }
                                    fVar.f307r = bVar;
                                }
                            } else {
                                if (str.equals("before")) {
                                    c11 = 2;
                                    if (c11 == 0) {
                                    }
                                    d5 = w0.d(a4.b.f249e, xVar);
                                    if (d5.isEmpty()) {
                                    }
                                    fVar.f307r = bVar;
                                }
                                c11 = 65535;
                                if (c11 == 0) {
                                }
                                d5 = w0.d(a4.b.f249e, xVar);
                                if (d5.isEmpty()) {
                                }
                                fVar.f307r = bVar;
                            }
                        }
                    }
                    bVar = null;
                    fVar.f307r = bVar;
                    break;
                case '\f':
                    String p14 = fe.b.p(attributeValue);
                    p14.getClass();
                    if (!p14.equals("before")) {
                        if (p14.equals("after")) {
                            fVar = i(fVar);
                            fVar.f303n = 2;
                            break;
                        } else {
                            break;
                        }
                    } else {
                        fVar = i(fVar);
                        fVar.f303n = 1;
                        break;
                    }
                case '\r':
                    fVar = i(fVar);
                    try {
                        fVar.f294d = d2.c.a(attributeValue, false);
                        fVar.f295e = true;
                        break;
                    } catch (IllegalArgumentException unused3) {
                        p.p("Failed parsing background value: ", attributeValue, "TtmlDecoder");
                        break;
                    }
                case 14:
                    fVar = i(fVar);
                    fVar.f305p = k(attributeValue);
                    break;
            }
        }
        return fVar;
    }

    public static long r(String str, b bVar) {
        double d5;
        double d10;
        double d11;
        double d12;
        Matcher matcher = f255n.matcher(str);
        if (matcher.matches()) {
            String group = matcher.group(1);
            group.getClass();
            double parseLong = Long.parseLong(group) * 3600;
            matcher.group(2).getClass();
            double parseLong2 = parseLong + (Long.parseLong(r13) * 60);
            matcher.group(3).getClass();
            double parseLong3 = parseLong2 + Long.parseLong(r13);
            String group2 = matcher.group(4);
            double d13 = 0.0d;
            if (group2 != null) {
                d11 = Double.parseDouble(group2);
            } else {
                d11 = 0.0d;
            }
            double d14 = parseLong3 + d11;
            String group3 = matcher.group(5);
            if (group3 != null) {
                d12 = ((float) Long.parseLong(group3)) / bVar.f265a;
            } else {
                d12 = 0.0d;
            }
            double d15 = d14 + d12;
            if (matcher.group(6) != null) {
                d13 = (Long.parseLong(r13) / bVar.f266b) / bVar.f265a;
            }
            return (long) ((d15 + d13) * 1000000.0d);
        }
        Matcher matcher2 = f256o.matcher(str);
        if (matcher2.matches()) {
            String group4 = matcher2.group(1);
            group4.getClass();
            double parseDouble = Double.parseDouble(group4);
            String group5 = matcher2.group(2);
            group5.getClass();
            group5.hashCode();
            char c10 = 65535;
            switch (group5.hashCode()) {
                case 102:
                    if (group5.equals("f")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 104:
                    if (group5.equals("h")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 109:
                    if (group5.equals("m")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 116:
                    if (group5.equals("t")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 3494:
                    if (group5.equals("ms")) {
                        c10 = 4;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    d5 = bVar.f265a;
                    parseDouble /= d5;
                    break;
                case 1:
                    d10 = 3600.0d;
                    break;
                case 2:
                    d10 = 60.0d;
                    break;
                case 3:
                    d5 = bVar.f267c;
                    parseDouble /= d5;
                    break;
                case 4:
                    d5 = 1000.0d;
                    parseDouble /= d5;
                    break;
            }
            parseDouble *= d10;
            return (long) (parseDouble * 1000000.0d);
        }
        throw new SubtitleDecoderException(a0.a.k("Malformed time expression: ", str));
    }

    public static C0000c s(XmlPullParser xmlPullParser) {
        String d5 = nd.d.d(xmlPullParser, "extent");
        if (d5 == null) {
            return null;
        }
        Matcher matcher = f260s.matcher(d5);
        if (!matcher.matches()) {
            k.f("TtmlDecoder", "Ignoring non-pixel tts extent: ".concat(d5));
            return null;
        }
        try {
            String group = matcher.group(1);
            group.getClass();
            int parseInt = Integer.parseInt(group);
            String group2 = matcher.group(2);
            group2.getClass();
            return new C0000c(parseInt, Integer.parseInt(group2));
        } catch (NumberFormatException unused) {
            k.f("TtmlDecoder", "Ignoring malformed tts extent: ".concat(d5));
            return null;
        }
    }

    @Override // u3.c
    public final u3.d h(byte[] bArr, int i10, boolean z10) {
        a aVar;
        b bVar;
        try {
            XmlPullParser newPullParser = this.f263m.newPullParser();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            HashMap hashMap3 = new HashMap();
            hashMap2.put("", new e("", -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
            C0000c c0000c = null;
            newPullParser.setInput(new ByteArrayInputStream(bArr, 0, i10), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            b bVar2 = u;
            a aVar2 = f262v;
            int i11 = 0;
            g gVar = null;
            a aVar3 = aVar2;
            for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.getEventType()) {
                d dVar = (d) arrayDeque.peek();
                if (i11 == 0) {
                    String name = newPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            bVar2 = n(newPullParser);
                            aVar3 = l(newPullParser, aVar2);
                            c0000c = s(newPullParser);
                        }
                        a aVar4 = aVar3;
                        C0000c c0000c2 = c0000c;
                        b bVar3 = bVar2;
                        if (!j(name)) {
                            k.e("TtmlDecoder", "Ignoring unsupported tag: " + newPullParser.getName());
                            i11++;
                            aVar = aVar4;
                            bVar = bVar3;
                        } else if ("head".equals(name)) {
                            aVar = aVar4;
                            bVar = bVar3;
                            o(newPullParser, hashMap, aVar4, c0000c2, hashMap2, hashMap3);
                        } else {
                            aVar = aVar4;
                            bVar = bVar3;
                            try {
                                d p10 = p(newPullParser, dVar, hashMap2, bVar);
                                arrayDeque.push(p10);
                                if (dVar != null) {
                                    if (dVar.f281m == null) {
                                        dVar.f281m = new ArrayList();
                                    }
                                    dVar.f281m.add(p10);
                                }
                            } catch (SubtitleDecoderException e10) {
                                k.g("TtmlDecoder", "Suppressing parser error", e10);
                                i11++;
                            }
                        }
                        aVar3 = aVar;
                        bVar2 = bVar;
                        c0000c = c0000c2;
                    } else if (eventType == 4) {
                        dVar.getClass();
                        d a10 = d.a(newPullParser.getText());
                        if (dVar.f281m == null) {
                            dVar.f281m = new ArrayList();
                        }
                        dVar.f281m.add(a10);
                    } else if (eventType == 3) {
                        if (newPullParser.getName().equals("tt")) {
                            d dVar2 = (d) arrayDeque.peek();
                            dVar2.getClass();
                            gVar = new g(dVar2, hashMap, hashMap2, hashMap3);
                        }
                        arrayDeque.pop();
                    }
                } else if (eventType == 2) {
                    i11++;
                } else if (eventType == 3) {
                    i11--;
                }
                newPullParser.next();
            }
            if (gVar != null) {
                return gVar;
            }
            throw new SubtitleDecoderException("No TTML subtitles found");
        } catch (IOException e11) {
            throw new IllegalStateException("Unexpected error when reading input.", e11);
        } catch (XmlPullParserException e12) {
            throw new SubtitleDecoderException("Unable to decode source", e12);
        }
    }
}
