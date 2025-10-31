package l2;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import android.util.Xml;
import androidx.media3.common.ParserException;
import androidx.media3.common.g;
import androidx.media3.common.i;
import androidx.media3.exoplayer.upstream.c;
import d2.w;
import d2.y;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import l2.j;
import l2.k;
import org.xml.sax.helpers.DefaultHandler;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;
import s3.h;
import xd.c0;
import xd.n0;
import xd.t;

/* compiled from: DashManifestParser.java */
/* loaded from: classes.dex */
public final class d extends DefaultHandler implements c.a<c> {

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f22070b = Pattern.compile("(\\d+)(?:/(\\d+))?");

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f22071c = Pattern.compile("CC([1-4])=.*");

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f22072d = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f22073e = {-1, 1, 2, 3, 4, 5, 6, 8, 2, 3, 4, 7, 8, 24, 8, 12, 10, 12, 14, 12, 14};

    /* renamed from: a, reason: collision with root package name */
    public final XmlPullParserFactory f22074a;

    /* compiled from: DashManifestParser.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final androidx.media3.common.i f22075a;

        /* renamed from: b, reason: collision with root package name */
        public final t<b> f22076b;

        /* renamed from: c, reason: collision with root package name */
        public final k f22077c;

        /* renamed from: d, reason: collision with root package name */
        public final String f22078d;

        /* renamed from: e, reason: collision with root package name */
        public final ArrayList<g.b> f22079e;

        /* renamed from: f, reason: collision with root package name */
        public final ArrayList<e> f22080f;

        /* renamed from: g, reason: collision with root package name */
        public final long f22081g = -1;
        public final List<e> h;

        /* renamed from: i, reason: collision with root package name */
        public final List<e> f22082i;

        public a(androidx.media3.common.i iVar, List list, k kVar, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
            this.f22075a = iVar;
            this.f22076b = t.q(list);
            this.f22077c = kVar;
            this.f22078d = str;
            this.f22079e = arrayList;
            this.f22080f = arrayList2;
            this.h = arrayList3;
            this.f22082i = arrayList4;
        }
    }

    public d() {
        try {
            this.f22074a = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e10) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e10);
        }
    }

    public static long b(ArrayList arrayList, long j10, long j11, int i10, long j12) {
        int i11;
        if (i10 >= 0) {
            i11 = i10 + 1;
        } else {
            int i12 = y.f11361a;
            i11 = (int) ((((j12 - j10) + j11) - 1) / j11);
        }
        for (int i13 = 0; i13 < i11; i13++) {
            arrayList.add(new k.d(j10, j11));
            j10 += j11;
        }
        return j10;
    }

    public static void c(XmlPullParser xmlPullParser) {
        boolean z10;
        if (!nd.d.h(xmlPullParser)) {
            return;
        }
        int i10 = 1;
        while (i10 != 0) {
            xmlPullParser.next();
            if (nd.d.h(xmlPullParser)) {
                i10++;
            } else {
                if (xmlPullParser.getEventType() == 3) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    i10--;
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0082, code lost:
    
        if (r0 == 0) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d4, code lost:
    
        if (r0.equals("4000") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00f2, code lost:
    
        if (r0 < 33) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int d(XmlPullParser xmlPullParser) {
        char c10;
        int l10;
        String attributeValue = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue == null) {
            attributeValue = null;
        }
        attributeValue.getClass();
        int i10 = -1;
        boolean z10 = false;
        switch (attributeValue.hashCode()) {
            case -2128649360:
                if (attributeValue.equals("urn:dts:dash:audio_channel_configuration:2012")) {
                    c10 = 0;
                    break;
                }
                c10 = 65535;
                break;
            case -1352850286:
                if (attributeValue.equals("urn:mpeg:dash:23003:3:audio_channel_configuration:2011")) {
                    c10 = 1;
                    break;
                }
                c10 = 65535;
                break;
            case -1138141449:
                if (attributeValue.equals("tag:dolby.com,2014:dash:audio_channel_configuration:2011")) {
                    c10 = 2;
                    break;
                }
                c10 = 65535;
                break;
            case -986633423:
                if (attributeValue.equals("urn:mpeg:mpegB:cicp:ChannelConfiguration")) {
                    c10 = 3;
                    break;
                }
                c10 = 65535;
                break;
            case -79006963:
                if (attributeValue.equals("tag:dts.com,2014:dash:audio_channel_configuration:2012")) {
                    c10 = 4;
                    break;
                }
                c10 = 65535;
                break;
            case 312179081:
                if (attributeValue.equals("tag:dts.com,2018:uhd:audio_channel_configuration")) {
                    c10 = 5;
                    break;
                }
                c10 = 65535;
                break;
            case 2036691300:
                if (attributeValue.equals("urn:dolby:dash:audio_channel_configuration:2011")) {
                    c10 = 6;
                    break;
                }
                c10 = 65535;
                break;
            default:
                c10 = 65535;
                break;
        }
        switch (c10) {
            case 0:
            case 4:
                l10 = l(xmlPullParser, "value", -1);
                if (l10 > 0) {
                    break;
                }
                break;
            case 1:
                i10 = l(xmlPullParser, "value", -1);
                break;
            case 2:
            case 6:
                String attributeValue2 = xmlPullParser.getAttributeValue(null, "value");
                if (attributeValue2 != null) {
                    String p10 = fe.b.p(attributeValue2);
                    p10.getClass();
                    switch (p10.hashCode()) {
                        case 1596796:
                            break;
                        case 2937391:
                            if (p10.equals("a000")) {
                                z10 = true;
                                break;
                            }
                            z10 = -1;
                            break;
                        case 3094035:
                            if (p10.equals("f801")) {
                                z10 = 2;
                                break;
                            }
                            z10 = -1;
                            break;
                        case 3133436:
                            if (p10.equals("fa01")) {
                                z10 = 3;
                                break;
                            }
                            z10 = -1;
                            break;
                        default:
                            z10 = -1;
                            break;
                    }
                    switch (z10) {
                        case false:
                            i10 = 1;
                            break;
                        case true:
                            i10 = 2;
                            break;
                        case true:
                            i10 = 6;
                            break;
                        case true:
                            l10 = 8;
                            i10 = l10;
                            break;
                    }
                }
                break;
            case 3:
                int l11 = l(xmlPullParser, "value", -1);
                if (l11 >= 0) {
                    int[] iArr = f22073e;
                    if (l11 < iArr.length) {
                        i10 = iArr[l11];
                        break;
                    }
                }
                break;
            case 5:
                String attributeValue3 = xmlPullParser.getAttributeValue(null, "value");
                if (attributeValue3 != null) {
                    l10 = Integer.bitCount(Integer.parseInt(attributeValue3, 16));
                    break;
                }
                break;
        }
        do {
            xmlPullParser.next();
        } while (!nd.d.e(xmlPullParser, "AudioChannelConfiguration"));
        return i10;
    }

    public static long e(XmlPullParser xmlPullParser, long j10) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "availabilityTimeOffset");
        if (attributeValue == null) {
            return j10;
        }
        if ("INF".equals(attributeValue)) {
            return Long.MAX_VALUE;
        }
        return Float.parseFloat(attributeValue) * 1000000.0f;
    }

    public static ArrayList f(XmlPullParser xmlPullParser, List list, boolean z10) {
        int i10;
        int i11;
        boolean z11;
        String str;
        String attributeValue = xmlPullParser.getAttributeValue(null, "dvb:priority");
        if (attributeValue != null) {
            i10 = Integer.parseInt(attributeValue);
        } else if (z10) {
            i10 = 1;
        } else {
            i10 = Integer.MIN_VALUE;
        }
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "dvb:weight");
        if (attributeValue2 != null) {
            i11 = Integer.parseInt(attributeValue2);
        } else {
            i11 = 1;
        }
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "serviceLocation");
        String str2 = "";
        do {
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == 4) {
                str2 = xmlPullParser.getText();
            } else {
                c(xmlPullParser);
            }
        } while (!nd.d.e(xmlPullParser, "BaseURL"));
        if (str2 != null && w.a(str2)[0] != -1) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            if (attributeValue3 == null) {
                attributeValue3 = str2;
            }
            return c0.c(new b(str2, attributeValue3, i10, i11));
        }
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < list.size(); i12++) {
            b bVar = (b) list.get(i12);
            String c10 = w.c(bVar.f22054a, str2);
            if (attributeValue3 == null) {
                str = c10;
            } else {
                str = attributeValue3;
            }
            if (z10) {
                i10 = bVar.f22056c;
                i11 = bVar.f22057d;
                str = bVar.f22055b;
            }
            arrayList.add(new b(c10, str, i10, i11));
        }
        return arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Pair g(XmlPullParser xmlPullParser) {
        String str;
        UUID uuid;
        byte[] bArr;
        String str2;
        boolean z10;
        h.a b9;
        UUID uuid2;
        char c10;
        UUID uuid3;
        String str3;
        g.b bVar = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue != null) {
            String p10 = fe.b.p(attributeValue);
            p10.getClass();
            switch (p10.hashCode()) {
                case -1980789791:
                    if (p10.equals("urn:uuid:e2719d58-a985-b3c9-781a-b030af78d30e")) {
                        c10 = 0;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 489446379:
                    if (p10.equals("urn:uuid:9a04f079-9840-4286-ab92-e65be0885f95")) {
                        c10 = 1;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 755418770:
                    if (p10.equals("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed")) {
                        c10 = 2;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 1812765994:
                    if (p10.equals("urn:mpeg:dash:mp4protection:2011")) {
                        c10 = 3;
                        break;
                    }
                    c10 = 65535;
                    break;
                default:
                    c10 = 65535;
                    break;
            }
            switch (c10) {
                case 0:
                    uuid3 = a2.g.f149c;
                    uuid = uuid3;
                    str = null;
                    bArr = null;
                    str2 = null;
                    break;
                case 1:
                    uuid3 = a2.g.f151e;
                    uuid = uuid3;
                    str = null;
                    bArr = null;
                    str2 = null;
                    break;
                case 2:
                    uuid3 = a2.g.f150d;
                    uuid = uuid3;
                    str = null;
                    bArr = null;
                    str2 = null;
                    break;
                case 3:
                    str = xmlPullParser.getAttributeValue(null, "value");
                    int attributeCount = xmlPullParser.getAttributeCount();
                    int i10 = 0;
                    while (true) {
                        if (i10 < attributeCount) {
                            String attributeName = xmlPullParser.getAttributeName(i10);
                            int indexOf = attributeName.indexOf(58);
                            if (indexOf != -1) {
                                attributeName = attributeName.substring(indexOf + 1);
                            }
                            if (attributeName.equals("default_KID")) {
                                str3 = xmlPullParser.getAttributeValue(i10);
                            } else {
                                i10++;
                            }
                        } else {
                            str3 = null;
                        }
                    }
                    if (!TextUtils.isEmpty(str3) && !"00000000-0000-0000-0000-000000000000".equals(str3)) {
                        String[] split = str3.split("\\s+");
                        UUID[] uuidArr = new UUID[split.length];
                        for (int i11 = 0; i11 < split.length; i11++) {
                            uuidArr[i11] = UUID.fromString(split[i11]);
                        }
                        uuid = a2.g.f148b;
                        bArr = s3.h.a(uuid, uuidArr, null);
                        str2 = null;
                        break;
                    }
                    uuid = null;
                    bArr = null;
                    str2 = null;
                    break;
            }
            do {
                xmlPullParser.next();
                if (!nd.d.i(xmlPullParser, "clearkey:Laurl") && xmlPullParser.next() == 4) {
                    str2 = xmlPullParser.getText();
                } else if (!nd.d.i(xmlPullParser, "ms:laurl")) {
                    str2 = xmlPullParser.getAttributeValue(null, "licenseUrl");
                } else {
                    if (bArr == null) {
                        if (nd.d.h(xmlPullParser)) {
                            String name = xmlPullParser.getName();
                            int indexOf2 = name.indexOf(58);
                            if (indexOf2 != -1) {
                                name = name.substring(indexOf2 + 1);
                            }
                            if (name.equals("pssh")) {
                                z10 = true;
                                if (z10 && xmlPullParser.next() == 4) {
                                    byte[] decode = Base64.decode(xmlPullParser.getText(), 0);
                                    b9 = s3.h.b(decode);
                                    if (b9 != null) {
                                        uuid2 = null;
                                    } else {
                                        uuid2 = b9.f30386a;
                                    }
                                    if (uuid2 != null) {
                                        d2.k.f("MpdParser", "Skipping malformed cenc:pssh data");
                                        uuid = uuid2;
                                        bArr = null;
                                    } else {
                                        UUID uuid4 = uuid2;
                                        bArr = decode;
                                        uuid = uuid4;
                                    }
                                }
                            }
                        }
                        z10 = false;
                        if (z10) {
                            byte[] decode2 = Base64.decode(xmlPullParser.getText(), 0);
                            b9 = s3.h.b(decode2);
                            if (b9 != null) {
                            }
                            if (uuid2 != null) {
                            }
                        }
                    }
                    if (bArr == null) {
                        UUID uuid5 = a2.g.f151e;
                        if (uuid5.equals(uuid) && nd.d.i(xmlPullParser, "mspr:pro") && xmlPullParser.next() == 4) {
                            bArr = s3.h.a(uuid5, null, Base64.decode(xmlPullParser.getText(), 0));
                        }
                    }
                    c(xmlPullParser);
                }
            } while (!nd.d.e(xmlPullParser, "ContentProtection"));
            if (uuid != null) {
                bVar = new g.b(uuid, str2, "video/mp4", bArr);
            }
            return Pair.create(str, bVar);
        }
        str = null;
        uuid = null;
        bArr = null;
        str2 = null;
        do {
            xmlPullParser.next();
            if (!nd.d.i(xmlPullParser, "clearkey:Laurl")) {
            }
            if (!nd.d.i(xmlPullParser, "ms:laurl")) {
            }
        } while (!nd.d.e(xmlPullParser, "ContentProtection"));
        if (uuid != null) {
        }
        return Pair.create(str, bVar);
    }

    public static int h(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "contentType");
        if (!TextUtils.isEmpty(attributeValue)) {
            if ("audio".equals(attributeValue)) {
                return 1;
            }
            if ("video".equals(attributeValue)) {
                return 2;
            }
            if ("text".equals(attributeValue)) {
                return 3;
            }
            if ("image".equals(attributeValue)) {
                return 4;
            }
        }
        return -1;
    }

    public static e i(XmlPullParser xmlPullParser, String str) {
        String str2 = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue == null) {
            attributeValue = "";
        }
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue2 == null) {
            attributeValue2 = null;
        }
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "id");
        if (attributeValue3 != null) {
            str2 = attributeValue3;
        }
        do {
            xmlPullParser.next();
        } while (!nd.d.e(xmlPullParser, str));
        return new e(attributeValue, attributeValue2, str2);
    }

    public static long j(XmlPullParser xmlPullParser, String str, long j10) {
        double d5;
        double d10;
        double d11;
        double d12;
        double d13;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return j10;
        }
        Matcher matcher = y.h.matcher(attributeValue);
        if (matcher.matches()) {
            boolean isEmpty = true ^ TextUtils.isEmpty(matcher.group(1));
            String group = matcher.group(3);
            double d14 = 0.0d;
            if (group != null) {
                d5 = Double.parseDouble(group) * 3.1556908E7d;
            } else {
                d5 = 0.0d;
            }
            String group2 = matcher.group(5);
            if (group2 != null) {
                d10 = Double.parseDouble(group2) * 2629739.0d;
            } else {
                d10 = 0.0d;
            }
            double d15 = d5 + d10;
            String group3 = matcher.group(7);
            if (group3 != null) {
                d11 = Double.parseDouble(group3) * 86400.0d;
            } else {
                d11 = 0.0d;
            }
            double d16 = d15 + d11;
            String group4 = matcher.group(10);
            if (group4 != null) {
                d12 = Double.parseDouble(group4) * 3600.0d;
            } else {
                d12 = 0.0d;
            }
            double d17 = d16 + d12;
            String group5 = matcher.group(12);
            if (group5 != null) {
                d13 = Double.parseDouble(group5) * 60.0d;
            } else {
                d13 = 0.0d;
            }
            double d18 = d17 + d13;
            String group6 = matcher.group(14);
            if (group6 != null) {
                d14 = Double.parseDouble(group6);
            }
            long j11 = (long) ((d18 + d14) * 1000.0d);
            if (isEmpty) {
                return -j11;
            }
            return j11;
        }
        return (long) (Double.parseDouble(attributeValue) * 3600.0d * 1000.0d);
    }

    public static float k(XmlPullParser xmlPullParser, float f10) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "frameRate");
        if (attributeValue != null) {
            Matcher matcher = f22070b.matcher(attributeValue);
            if (matcher.matches()) {
                int parseInt = Integer.parseInt(matcher.group(1));
                if (!TextUtils.isEmpty(matcher.group(2))) {
                    return parseInt / Integer.parseInt(r2);
                }
                return parseInt;
            }
            return f10;
        }
        return f10;
    }

    public static int l(XmlPullParser xmlPullParser, String str, int i10) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue != null) {
            return Integer.parseInt(attributeValue);
        }
        return i10;
    }

    public static long m(XmlPullParser xmlPullParser, String str, long j10) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue != null) {
            return Long.parseLong(attributeValue);
        }
        return j10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x0847, code lost:
    
        r0 = "audio/eac3-joc";
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x0851, code lost:
    
        if ("audio/eac3-joc".equals(r0) != false) goto L274;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:621:0x0f06. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0e01 A[LOOP:5: B:153:0x039b->B:162:0x0e01, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0c91 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0d70 A[LOOP:9: B:193:0x0d3e->B:207:0x0d70, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0d6c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0b28 A[LOOP:11: B:310:0x05b8->B:318:0x0b28, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:319:0x07c3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0814  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0860  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x088e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x11b3 A[LOOP:1: B:34:0x00d3->B:43:0x11b3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0acb  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0add  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x0afd  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x117d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:456:0x0ae0  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x0ace  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static c n(XmlPullParser xmlPullParser, Uri uri) {
        boolean z10;
        boolean z11;
        long N;
        long j10;
        long j11;
        long j12;
        long N2;
        long j13;
        int i10;
        long j14;
        long j15;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z12;
        ArrayList arrayList3;
        XmlPullParser xmlPullParser2;
        long j16;
        boolean z13;
        ArrayList arrayList4;
        long j17;
        long j18;
        long j19;
        String str;
        ArrayList arrayList5;
        String str2;
        ArrayList arrayList6;
        String str3;
        ArrayList arrayList7;
        XmlPullParser xmlPullParser3;
        ArrayList arrayList8;
        ArrayList arrayList9;
        String str4;
        String str5;
        String str6;
        k t7;
        String str7;
        String str8;
        long j20;
        long j21;
        String str9;
        String str10;
        ArrayList arrayList10;
        long j22;
        long j23;
        ArrayList arrayList11;
        long j24;
        ArrayList arrayList12;
        ArrayList arrayList13;
        ArrayList arrayList14;
        ArrayList arrayList15;
        String str11;
        String str12;
        String str13;
        String str14;
        int i11;
        float f10;
        int i12;
        ArrayList arrayList16;
        String str15;
        String str16;
        int i13;
        ArrayList arrayList17;
        String str17;
        ArrayList arrayList18;
        int i14;
        String str18;
        ArrayList arrayList19;
        String str19;
        ArrayList arrayList20;
        String str20;
        XmlPullParser xmlPullParser4;
        long j25;
        String str21;
        String str22;
        ArrayList arrayList21;
        k s10;
        String str23;
        String str24;
        ArrayList arrayList22;
        ArrayList arrayList23;
        String str25;
        String str26;
        int i15;
        ArrayList arrayList24;
        String str27;
        ArrayList arrayList25;
        ArrayList arrayList26;
        ArrayList arrayList27;
        ArrayList arrayList28;
        String str28;
        String str29;
        XmlPullParser xmlPullParser5;
        long j26;
        String str30;
        ArrayList arrayList29;
        String str31;
        String str32;
        String str33;
        ArrayList arrayList30;
        String str34;
        ArrayList arrayList31;
        ArrayList arrayList32;
        long e10;
        String str35;
        String str36;
        int i16;
        String str37;
        String str38;
        String str39;
        int i17;
        int i18;
        Pair pair;
        int i19;
        int i20;
        boolean z14;
        String str40;
        int parseInt;
        String str41;
        k eVar;
        ArrayList arrayList33;
        int i21;
        String str42;
        String str43;
        boolean z15;
        String str44;
        int i22;
        char c10;
        int i23;
        ArrayList arrayList34;
        boolean z16;
        String str45;
        j aVar;
        String str46;
        String str47;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        long j27;
        boolean z21;
        String str48;
        String str49;
        XmlPullParser xmlPullParser6 = xmlPullParser;
        String[] strArr = new String[0];
        String str50 = null;
        String attributeValue = xmlPullParser6.getAttributeValue(null, "profiles");
        if (attributeValue != null) {
            strArr = attributeValue.split(",");
        }
        int length = strArr.length;
        int i24 = 0;
        while (true) {
            z10 = true;
            if (i24 < length) {
                if (strArr[i24].startsWith("urn:dvb:dash:profile:dvb-dash:")) {
                    z11 = true;
                    break;
                }
                i24++;
            } else {
                z11 = false;
                break;
            }
        }
        String attributeValue2 = xmlPullParser6.getAttributeValue(null, "availabilityStartTime");
        if (attributeValue2 == null) {
            N = -9223372036854775807L;
        } else {
            N = y.N(attributeValue2);
        }
        long j28 = j(xmlPullParser6, "mediaPresentationDuration", -9223372036854775807L);
        long j29 = j(xmlPullParser6, "minBufferTime", -9223372036854775807L);
        boolean equals = "dynamic".equals(xmlPullParser6.getAttributeValue(null, "type"));
        if (equals) {
            j10 = j(xmlPullParser6, "minimumUpdatePeriod", -9223372036854775807L);
        } else {
            j10 = -9223372036854775807L;
        }
        if (equals) {
            j11 = j(xmlPullParser6, "timeShiftBufferDepth", -9223372036854775807L);
        } else {
            j11 = -9223372036854775807L;
        }
        if (equals) {
            j12 = j(xmlPullParser6, "suggestedPresentationDelay", -9223372036854775807L);
        } else {
            j12 = -9223372036854775807L;
        }
        String attributeValue3 = xmlPullParser6.getAttributeValue(null, "publishTime");
        if (attributeValue3 == null) {
            N2 = -9223372036854775807L;
        } else {
            N2 = y.N(attributeValue3);
        }
        if (equals) {
            j13 = 0;
        } else {
            j13 = -9223372036854775807L;
        }
        String uri2 = uri.toString();
        String uri3 = uri.toString();
        if (z11) {
            i10 = 1;
        } else {
            i10 = Integer.MIN_VALUE;
        }
        ArrayList c11 = c0.c(new b(uri2, uri3, i10, 1));
        ArrayList arrayList35 = new ArrayList();
        ArrayList arrayList36 = new ArrayList();
        if (equals) {
            j14 = -9223372036854775807L;
        } else {
            j14 = 0;
        }
        XmlPullParser xmlPullParser7 = xmlPullParser6;
        boolean z22 = false;
        boolean z23 = false;
        h hVar = null;
        o oVar = null;
        Uri uri4 = null;
        l lVar = null;
        long j30 = j13;
        long j31 = j14;
        long j32 = j30;
        while (true) {
            xmlPullParser.next();
            String str51 = "BaseURL";
            if (nd.d.i(xmlPullParser7, "BaseURL")) {
                if (!z22) {
                    j32 = e(xmlPullParser7, j32);
                    z22 = z10;
                }
                arrayList36.addAll(f(xmlPullParser7, c11, z11));
            } else {
                String str52 = "lang";
                if (nd.d.i(xmlPullParser7, "ProgramInformation")) {
                    String attributeValue4 = xmlPullParser7.getAttributeValue(str50, "moreInformationURL");
                    if (attributeValue4 == null) {
                        str48 = str50;
                    } else {
                        str48 = attributeValue4;
                    }
                    String attributeValue5 = xmlPullParser7.getAttributeValue(str50, "lang");
                    if (attributeValue5 == null) {
                        str49 = str50;
                    } else {
                        str49 = attributeValue5;
                    }
                    String str53 = str50;
                    String str54 = str53;
                    String str55 = str54;
                    do {
                        xmlPullParser.next();
                        if (nd.d.i(xmlPullParser7, "Title")) {
                            str53 = xmlPullParser.nextText();
                        } else if (nd.d.i(xmlPullParser7, "Source")) {
                            str54 = xmlPullParser.nextText();
                        } else if (nd.d.i(xmlPullParser7, "Copyright")) {
                            str55 = xmlPullParser.nextText();
                        } else {
                            c(xmlPullParser);
                        }
                    } while (!nd.d.e(xmlPullParser7, "ProgramInformation"));
                    hVar = new h(str53, str54, str55, str48, str49);
                } else {
                    String str56 = "schemeIdUri";
                    if (nd.d.i(xmlPullParser7, "UTCTiming")) {
                        oVar = new o(xmlPullParser7.getAttributeValue(str50, "schemeIdUri"), xmlPullParser7.getAttributeValue(str50, "value"));
                    } else if (nd.d.i(xmlPullParser7, "Location")) {
                        uri4 = w.d(uri.toString(), xmlPullParser.nextText());
                    } else if (nd.d.i(xmlPullParser7, "ServiceDescription")) {
                        float f11 = -3.4028235E38f;
                        float f12 = -3.4028235E38f;
                        long j33 = -9223372036854775807L;
                        long j34 = -9223372036854775807L;
                        long j35 = -9223372036854775807L;
                        while (true) {
                            xmlPullParser.next();
                            if (nd.d.i(xmlPullParser7, "Latency")) {
                                j15 = j32;
                                j33 = m(xmlPullParser7, "target", -9223372036854775807L);
                                j34 = m(xmlPullParser7, "min", -9223372036854775807L);
                                j35 = m(xmlPullParser7, "max", -9223372036854775807L);
                            } else {
                                j15 = j32;
                                if (nd.d.i(xmlPullParser7, "PlaybackRate")) {
                                    String attributeValue6 = xmlPullParser7.getAttributeValue(null, "min");
                                    if (attributeValue6 == null) {
                                        f11 = -3.4028235E38f;
                                    } else {
                                        f11 = Float.parseFloat(attributeValue6);
                                    }
                                    String attributeValue7 = xmlPullParser7.getAttributeValue(null, "max");
                                    if (attributeValue7 == null) {
                                        f12 = -3.4028235E38f;
                                    } else {
                                        f12 = Float.parseFloat(attributeValue7);
                                    }
                                }
                            }
                            float f13 = f11;
                            float f14 = f12;
                            long j36 = j33;
                            long j37 = j34;
                            long j38 = j35;
                            if (nd.d.e(xmlPullParser7, "ServiceDescription")) {
                                lVar = new l(j36, j37, j38, f13, f14);
                                arrayList = arrayList35;
                                arrayList2 = arrayList36;
                                z12 = z11;
                                arrayList3 = c11;
                                xmlPullParser2 = xmlPullParser6;
                                j16 = -9223372036854775807L;
                                z13 = true;
                                if (nd.d.e(xmlPullParser7, "MPD")) {
                                    if (j28 == j16) {
                                        if (j31 != j16) {
                                            j28 = j31;
                                        } else if (!equals) {
                                            throw ParserException.b("Unable to determine duration of static manifest.", null);
                                        }
                                    }
                                    if (!arrayList.isEmpty()) {
                                        return new c(N, j28, j29, equals, j10, j11, j12, N2, hVar, oVar, lVar, uri4, arrayList);
                                    }
                                    throw ParserException.b("No periods found.", null);
                                }
                                arrayList35 = arrayList;
                                xmlPullParser6 = xmlPullParser2;
                                z11 = z12;
                                j32 = j15;
                                c11 = arrayList3;
                                arrayList36 = arrayList2;
                                z10 = z13;
                                str50 = null;
                            } else {
                                j32 = j15;
                                j33 = j36;
                                j34 = j37;
                                j35 = j38;
                                f11 = f13;
                                f12 = f14;
                            }
                        }
                    } else {
                        j15 = j32;
                        if (nd.d.i(xmlPullParser7, "Period") && !z23) {
                            if (!arrayList36.isEmpty()) {
                                arrayList4 = arrayList36;
                            } else {
                                arrayList4 = c11;
                            }
                            String str57 = "id";
                            String attributeValue8 = xmlPullParser7.getAttributeValue(null, "id");
                            long j39 = j(xmlPullParser7, "start", j31);
                            ArrayList arrayList37 = c11;
                            String str58 = "value";
                            if (N != -9223372036854775807L) {
                                j17 = N + j39;
                            } else {
                                j17 = -9223372036854775807L;
                            }
                            String str59 = "duration";
                            long j40 = j(xmlPullParser7, "duration", -9223372036854775807L);
                            ArrayList arrayList38 = new ArrayList();
                            String str60 = "Period";
                            ArrayList arrayList39 = new ArrayList();
                            ArrayList arrayList40 = new ArrayList();
                            long j41 = -9223372036854775807L;
                            XmlPullParser xmlPullParser8 = xmlPullParser6;
                            long j42 = j15;
                            k kVar = null;
                            boolean z24 = false;
                            while (true) {
                                xmlPullParser.next();
                                if (nd.d.i(xmlPullParser8, str51)) {
                                    if (!z24) {
                                        j42 = e(xmlPullParser8, j42);
                                        j18 = j31;
                                        z24 = true;
                                    } else {
                                        j18 = j31;
                                    }
                                    arrayList40.addAll(f(xmlPullParser8, arrayList4, z11));
                                    str = str57;
                                    str6 = str59;
                                    arrayList5 = arrayList35;
                                    arrayList2 = arrayList36;
                                    arrayList8 = arrayList38;
                                    str2 = str51;
                                    arrayList6 = arrayList4;
                                    str5 = str56;
                                    j19 = j42;
                                    str3 = str52;
                                    arrayList7 = arrayList40;
                                    arrayList3 = arrayList37;
                                    str4 = str58;
                                    str7 = str60;
                                    arrayList9 = arrayList39;
                                    j16 = -9223372036854775807L;
                                    z13 = true;
                                    xmlPullParser2 = xmlPullParser;
                                    z12 = z11;
                                } else {
                                    j18 = j31;
                                    j19 = j42;
                                    String str61 = "SegmentTemplate";
                                    if (nd.d.i(xmlPullParser8, "AdaptationSet")) {
                                        if (!arrayList40.isEmpty()) {
                                            arrayList11 = arrayList40;
                                            arrayList7 = arrayList11;
                                        } else {
                                            arrayList11 = arrayList4;
                                            arrayList7 = arrayList40;
                                        }
                                        int l10 = l(xmlPullParser8, str57, -1);
                                        int h = h(xmlPullParser);
                                        String str62 = "mimeType";
                                        String str63 = "AdaptationSet";
                                        String attributeValue9 = xmlPullParser8.getAttributeValue(null, "mimeType");
                                        ArrayList arrayList41 = arrayList4;
                                        String str64 = "codecs";
                                        String attributeValue10 = xmlPullParser8.getAttributeValue(null, "codecs");
                                        String str65 = str59;
                                        String str66 = str56;
                                        int l11 = l(xmlPullParser8, "width", -1);
                                        ArrayList arrayList42 = arrayList38;
                                        ArrayList arrayList43 = arrayList35;
                                        int l12 = l(xmlPullParser8, "height", -1);
                                        float k10 = k(xmlPullParser8, -1.0f);
                                        ArrayList arrayList44 = arrayList36;
                                        String str67 = "SegmentBase";
                                        String str68 = "SegmentList";
                                        int l13 = l(xmlPullParser8, "audioSamplingRate", -1);
                                        String attributeValue11 = xmlPullParser8.getAttributeValue(null, str52);
                                        String str69 = "audioSamplingRate";
                                        String attributeValue12 = xmlPullParser8.getAttributeValue(null, "label");
                                        ArrayList arrayList45 = new ArrayList();
                                        ArrayList arrayList46 = new ArrayList();
                                        ArrayList arrayList47 = new ArrayList();
                                        String str70 = attributeValue12;
                                        ArrayList arrayList48 = new ArrayList();
                                        int i25 = l13;
                                        ArrayList arrayList49 = new ArrayList();
                                        float f15 = k10;
                                        ArrayList arrayList50 = new ArrayList();
                                        int i26 = l12;
                                        ArrayList arrayList51 = new ArrayList();
                                        ArrayList arrayList52 = new ArrayList();
                                        String str71 = "width";
                                        String str72 = str57;
                                        ArrayList arrayList53 = arrayList50;
                                        String str73 = "height";
                                        int i27 = l11;
                                        long j43 = j41;
                                        k kVar2 = kVar;
                                        long j44 = j19;
                                        int i28 = h;
                                        String str74 = attributeValue11;
                                        int i29 = -1;
                                        String str75 = null;
                                        boolean z25 = false;
                                        XmlPullParser xmlPullParser9 = xmlPullParser;
                                        while (true) {
                                            xmlPullParser.next();
                                            if (nd.d.i(xmlPullParser9, str51)) {
                                                if (!z25) {
                                                    j24 = e(xmlPullParser9, j44);
                                                    z25 = true;
                                                } else {
                                                    j24 = j44;
                                                }
                                                arrayList52.addAll(f(xmlPullParser9, arrayList11, z11));
                                            } else {
                                                j24 = j44;
                                                if (nd.d.i(xmlPullParser9, "ContentProtection")) {
                                                    Pair g4 = g(xmlPullParser);
                                                    Object obj = g4.first;
                                                    if (obj != null) {
                                                        str75 = (String) obj;
                                                    }
                                                    Object obj2 = g4.second;
                                                    if (obj2 != null) {
                                                        arrayList45.add((g.b) obj2);
                                                    }
                                                } else if (nd.d.i(xmlPullParser9, "ContentComponent")) {
                                                    String attributeValue13 = xmlPullParser9.getAttributeValue(null, str52);
                                                    if (str74 == null) {
                                                        str74 = attributeValue13;
                                                    } else if (attributeValue13 != null) {
                                                        ac.g.i(str74.equals(attributeValue13));
                                                    }
                                                    int h10 = h(xmlPullParser);
                                                    if (i28 == -1) {
                                                        i28 = h10;
                                                    } else if (h10 != -1) {
                                                        if (i28 == h10) {
                                                            z16 = true;
                                                        } else {
                                                            z16 = false;
                                                        }
                                                        ac.g.i(z16);
                                                    }
                                                } else {
                                                    if (nd.d.i(xmlPullParser9, "Role")) {
                                                        arrayList48.add(i(xmlPullParser9, "Role"));
                                                        arrayList12 = arrayList11;
                                                    } else {
                                                        String str76 = "AudioChannelConfiguration";
                                                        if (nd.d.i(xmlPullParser9, "AudioChannelConfiguration")) {
                                                            i29 = d(xmlPullParser);
                                                        } else {
                                                            arrayList12 = arrayList11;
                                                            if (nd.d.i(xmlPullParser9, "Accessibility")) {
                                                                arrayList47.add(i(xmlPullParser9, "Accessibility"));
                                                            } else if (nd.d.i(xmlPullParser9, "EssentialProperty")) {
                                                                arrayList49.add(i(xmlPullParser9, "EssentialProperty"));
                                                            } else {
                                                                str3 = str52;
                                                                if (nd.d.i(xmlPullParser9, "SupplementalProperty")) {
                                                                    arrayList34 = arrayList53;
                                                                    arrayList34.add(i(xmlPullParser9, "SupplementalProperty"));
                                                                    arrayList14 = arrayList52;
                                                                    str2 = str51;
                                                                    xmlPullParser4 = xmlPullParser9;
                                                                    arrayList15 = arrayList47;
                                                                    arrayList13 = arrayList45;
                                                                    str11 = str58;
                                                                    str21 = str61;
                                                                    str12 = str63;
                                                                    arrayList6 = arrayList41;
                                                                    str13 = str65;
                                                                    str9 = str66;
                                                                    arrayList8 = arrayList42;
                                                                    arrayList5 = arrayList43;
                                                                    arrayList2 = arrayList44;
                                                                    str20 = str68;
                                                                    str14 = str69;
                                                                    arrayList21 = arrayList46;
                                                                    i11 = i25;
                                                                    f10 = f15;
                                                                    i12 = i26;
                                                                    arrayList16 = arrayList51;
                                                                    str15 = str73;
                                                                    str16 = str71;
                                                                    i13 = i27;
                                                                    str = str72;
                                                                    arrayList17 = arrayList12;
                                                                    z13 = true;
                                                                    str17 = str74;
                                                                    arrayList18 = arrayList48;
                                                                    i14 = i28;
                                                                    str18 = str64;
                                                                    arrayList19 = arrayList49;
                                                                    str19 = str62;
                                                                    arrayList3 = arrayList37;
                                                                    str22 = str67;
                                                                    j25 = j43;
                                                                    arrayList20 = arrayList34;
                                                                    z12 = z11;
                                                                    j43 = j25;
                                                                    xmlPullParser9 = xmlPullParser4;
                                                                    str74 = str17;
                                                                    i28 = i14;
                                                                    str42 = str70;
                                                                    str43 = str12;
                                                                    if (!nd.d.e(xmlPullParser9, str43)) {
                                                                        ArrayList arrayList54 = new ArrayList(arrayList16.size());
                                                                        int i30 = 0;
                                                                        while (i30 < arrayList16.size()) {
                                                                            ArrayList arrayList55 = arrayList16;
                                                                            a aVar2 = (a) arrayList55.get(i30);
                                                                            androidx.media3.common.i iVar = aVar2.f22075a;
                                                                            iVar.getClass();
                                                                            i.a aVar3 = new i.a(iVar);
                                                                            if (str42 != null) {
                                                                                aVar3.f3980b = str42;
                                                                            }
                                                                            String str77 = aVar2.f22078d;
                                                                            if (str77 == null) {
                                                                                str77 = str75;
                                                                            }
                                                                            ArrayList<g.b> arrayList56 = aVar2.f22079e;
                                                                            ArrayList arrayList57 = arrayList13;
                                                                            arrayList56.addAll(arrayList57);
                                                                            if (!arrayList56.isEmpty()) {
                                                                                int i31 = 0;
                                                                                while (true) {
                                                                                    if (i31 < arrayList56.size()) {
                                                                                        g.b bVar = arrayList56.get(i31);
                                                                                        if (a2.g.f149c.equals(bVar.f3933b) && (str46 = bVar.f3934c) != null) {
                                                                                            arrayList56.remove(i31);
                                                                                        } else {
                                                                                            i31++;
                                                                                        }
                                                                                    } else {
                                                                                        str46 = null;
                                                                                    }
                                                                                }
                                                                                if (str46 != null) {
                                                                                    int i32 = 0;
                                                                                    while (i32 < arrayList56.size()) {
                                                                                        g.b bVar2 = arrayList56.get(i32);
                                                                                        if (a2.g.f148b.equals(bVar2.f3933b) && bVar2.f3934c == null) {
                                                                                            str47 = str42;
                                                                                            arrayList56.set(i32, new g.b(a2.g.f149c, str46, bVar2.f3935d, bVar2.f3936e));
                                                                                        } else {
                                                                                            str47 = str42;
                                                                                        }
                                                                                        i32++;
                                                                                        str42 = str47;
                                                                                    }
                                                                                }
                                                                                str45 = str42;
                                                                                for (int size = arrayList56.size() - 1; size >= 0; size--) {
                                                                                    g.b bVar3 = arrayList56.get(size);
                                                                                    if (bVar3.f3936e != null) {
                                                                                        z17 = z13;
                                                                                    } else {
                                                                                        z17 = false;
                                                                                    }
                                                                                    if (!z17) {
                                                                                        int i33 = 0;
                                                                                        while (true) {
                                                                                            if (i33 < arrayList56.size()) {
                                                                                                g.b bVar4 = arrayList56.get(i33);
                                                                                                if (bVar4.f3936e != null) {
                                                                                                    z18 = z13;
                                                                                                } else {
                                                                                                    z18 = false;
                                                                                                }
                                                                                                if (z18) {
                                                                                                    if (bVar3.f3936e != null) {
                                                                                                        z20 = z13;
                                                                                                    } else {
                                                                                                        z20 = false;
                                                                                                    }
                                                                                                    if (!z20 && bVar4.a(bVar3.f3933b)) {
                                                                                                        z19 = z13;
                                                                                                        if (!z19) {
                                                                                                            arrayList56.remove(size);
                                                                                                        } else {
                                                                                                            i33++;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                z19 = false;
                                                                                                if (!z19) {
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                aVar3.f3991n = new androidx.media3.common.g(str77, arrayList56);
                                                                            } else {
                                                                                str45 = str42;
                                                                            }
                                                                            ArrayList<e> arrayList58 = aVar2.f22080f;
                                                                            arrayList58.addAll(arrayList21);
                                                                            long j45 = aVar2.f22081g;
                                                                            androidx.media3.common.i iVar2 = new androidx.media3.common.i(aVar3);
                                                                            t<b> tVar = aVar2.f22076b;
                                                                            List<e> list = aVar2.h;
                                                                            List<e> list2 = aVar2.f22082i;
                                                                            k kVar3 = aVar2.f22077c;
                                                                            if (kVar3 instanceof k.e) {
                                                                                aVar = new j.b(j45, iVar2, tVar, (k.e) kVar3, arrayList58, list, list2);
                                                                            } else if (kVar3 instanceof k.a) {
                                                                                aVar = new j.a(j45, iVar2, tVar, (k.a) kVar3, arrayList58, list, list2);
                                                                            } else {
                                                                                throw new IllegalArgumentException("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
                                                                            }
                                                                            arrayList54.add(aVar);
                                                                            i30++;
                                                                            arrayList16 = arrayList55;
                                                                            arrayList13 = arrayList57;
                                                                            str42 = str45;
                                                                        }
                                                                        arrayList8.add(new l2.a(l10, i28, arrayList54, arrayList15, arrayList19, arrayList20));
                                                                        xmlPullParser3 = xmlPullParser;
                                                                        arrayList10 = arrayList39;
                                                                        str10 = str13;
                                                                        str8 = str11;
                                                                    } else {
                                                                        arrayList46 = arrayList21;
                                                                        str68 = str20;
                                                                        str51 = str2;
                                                                        str73 = str15;
                                                                        i25 = i11;
                                                                        z11 = z12;
                                                                        arrayList47 = arrayList15;
                                                                        arrayList49 = arrayList19;
                                                                        arrayList48 = arrayList18;
                                                                        str71 = str16;
                                                                        str70 = str42;
                                                                        f15 = f10;
                                                                        str64 = str18;
                                                                        arrayList37 = arrayList3;
                                                                        i26 = i12;
                                                                        arrayList53 = arrayList20;
                                                                        arrayList11 = arrayList17;
                                                                        str52 = str3;
                                                                        arrayList45 = arrayList13;
                                                                        arrayList52 = arrayList14;
                                                                        str69 = str14;
                                                                        str72 = str;
                                                                        str65 = str13;
                                                                        arrayList51 = arrayList16;
                                                                        arrayList42 = arrayList8;
                                                                        str66 = str9;
                                                                        str58 = str11;
                                                                        str61 = str21;
                                                                        str63 = str43;
                                                                        str67 = str22;
                                                                        arrayList41 = arrayList6;
                                                                        arrayList44 = arrayList2;
                                                                        str62 = str19;
                                                                        j44 = j24;
                                                                        arrayList43 = arrayList5;
                                                                        i27 = i13;
                                                                    }
                                                                } else {
                                                                    arrayList13 = arrayList45;
                                                                    ArrayList arrayList59 = arrayList53;
                                                                    String str78 = "ContentProtection";
                                                                    ArrayList arrayList60 = arrayList59;
                                                                    String str79 = "Representation";
                                                                    if (nd.d.i(xmlPullParser9, "Representation")) {
                                                                        arrayList14 = arrayList52;
                                                                        String str80 = "InbandEventStream";
                                                                        if (!arrayList52.isEmpty()) {
                                                                            str23 = "SupplementalProperty";
                                                                            arrayList22 = arrayList14;
                                                                            str24 = str72;
                                                                        } else {
                                                                            str23 = "SupplementalProperty";
                                                                            str24 = str72;
                                                                            arrayList22 = arrayList12;
                                                                        }
                                                                        String str81 = "EssentialProperty";
                                                                        String attributeValue14 = xmlPullParser9.getAttributeValue(null, str24);
                                                                        String str82 = str74;
                                                                        String str83 = str24;
                                                                        int l14 = l(xmlPullParser9, "bandwidth", -1);
                                                                        String attributeValue15 = xmlPullParser9.getAttributeValue(null, str62);
                                                                        if (attributeValue15 == null) {
                                                                            attributeValue15 = attributeValue9;
                                                                        }
                                                                        String attributeValue16 = xmlPullParser9.getAttributeValue(null, str64);
                                                                        if (attributeValue16 == null) {
                                                                            attributeValue16 = attributeValue10;
                                                                        }
                                                                        int i34 = i27;
                                                                        str19 = str62;
                                                                        String str84 = str71;
                                                                        int l15 = l(xmlPullParser9, str84, i34);
                                                                        String str85 = attributeValue15;
                                                                        int i35 = i26;
                                                                        int i36 = i28;
                                                                        String str86 = str73;
                                                                        int l16 = l(xmlPullParser9, str86, i35);
                                                                        int i37 = i35;
                                                                        float f16 = f15;
                                                                        float k11 = k(xmlPullParser9, f16);
                                                                        int i38 = i25;
                                                                        String str87 = str69;
                                                                        float f17 = f16;
                                                                        String str88 = str87;
                                                                        int l17 = l(xmlPullParser9, str88, i38);
                                                                        int i39 = i38;
                                                                        ArrayList arrayList61 = new ArrayList();
                                                                        ArrayList arrayList62 = new ArrayList();
                                                                        ArrayList arrayList63 = new ArrayList(arrayList49);
                                                                        ArrayList arrayList64 = new ArrayList(arrayList60);
                                                                        ArrayList arrayList65 = new ArrayList();
                                                                        int i40 = i34;
                                                                        String str89 = str84;
                                                                        ArrayList arrayList66 = arrayList47;
                                                                        ArrayList arrayList67 = arrayList49;
                                                                        int i41 = i29;
                                                                        long j46 = j43;
                                                                        k kVar4 = kVar2;
                                                                        long j47 = j24;
                                                                        String str90 = null;
                                                                        boolean z26 = false;
                                                                        while (true) {
                                                                            xmlPullParser.next();
                                                                            if (nd.d.i(xmlPullParser9, str51)) {
                                                                                if (!z26) {
                                                                                    j47 = e(xmlPullParser9, j47);
                                                                                    arrayList23 = arrayList60;
                                                                                    z26 = true;
                                                                                } else {
                                                                                    arrayList23 = arrayList60;
                                                                                }
                                                                                arrayList65.addAll(f(xmlPullParser9, arrayList22, z11));
                                                                            } else {
                                                                                arrayList23 = arrayList60;
                                                                                if (nd.d.i(xmlPullParser9, str76)) {
                                                                                    i41 = d(xmlPullParser);
                                                                                } else {
                                                                                    String str91 = str67;
                                                                                    if (nd.d.i(xmlPullParser9, str91)) {
                                                                                        str67 = str91;
                                                                                        kVar4 = r(xmlPullParser9, (k.e) kVar4);
                                                                                    } else {
                                                                                        String str92 = str68;
                                                                                        if (nd.d.i(xmlPullParser9, str92)) {
                                                                                            e10 = e(xmlPullParser9, j46);
                                                                                            int i42 = i40;
                                                                                            ArrayList arrayList68 = arrayList12;
                                                                                            arrayList28 = arrayList22;
                                                                                            String str93 = str81;
                                                                                            arrayList17 = arrayList68;
                                                                                            arrayList27 = arrayList65;
                                                                                            str26 = str63;
                                                                                            str16 = str89;
                                                                                            str25 = str92;
                                                                                            str13 = str65;
                                                                                            f10 = f17;
                                                                                            str28 = str78;
                                                                                            str = str83;
                                                                                            str29 = str76;
                                                                                            arrayList20 = arrayList23;
                                                                                            arrayList5 = arrayList43;
                                                                                            arrayList2 = arrayList44;
                                                                                            arrayList24 = arrayList51;
                                                                                            i12 = i37;
                                                                                            str14 = str88;
                                                                                            arrayList26 = arrayList48;
                                                                                            str15 = str86;
                                                                                            str2 = str51;
                                                                                            arrayList8 = arrayList42;
                                                                                            i15 = i36;
                                                                                            arrayList6 = arrayList41;
                                                                                            str9 = str66;
                                                                                            i13 = i42;
                                                                                            str18 = str64;
                                                                                            str27 = str93;
                                                                                            xmlPullParser5 = xmlPullParser9;
                                                                                            j26 = j47;
                                                                                            arrayList3 = arrayList37;
                                                                                            arrayList25 = arrayList66;
                                                                                            z12 = z11;
                                                                                            kVar4 = s(xmlPullParser, (k.b) kVar4, j17, j40, j47, e10, j11);
                                                                                            arrayList29 = arrayList46;
                                                                                            str11 = str58;
                                                                                            str30 = str61;
                                                                                            str31 = str91;
                                                                                            i11 = i39;
                                                                                            arrayList19 = arrayList67;
                                                                                        } else {
                                                                                            str25 = str92;
                                                                                            str15 = str86;
                                                                                            str2 = str51;
                                                                                            str26 = str63;
                                                                                            arrayList6 = arrayList41;
                                                                                            str13 = str65;
                                                                                            str9 = str66;
                                                                                            arrayList8 = arrayList42;
                                                                                            f10 = f17;
                                                                                            i15 = i36;
                                                                                            arrayList24 = arrayList51;
                                                                                            str27 = str81;
                                                                                            arrayList17 = arrayList12;
                                                                                            str = str83;
                                                                                            arrayList25 = arrayList66;
                                                                                            i13 = i40;
                                                                                            str16 = str89;
                                                                                            arrayList26 = arrayList48;
                                                                                            str18 = str64;
                                                                                            arrayList27 = arrayList65;
                                                                                            arrayList28 = arrayList22;
                                                                                            arrayList3 = arrayList37;
                                                                                            arrayList5 = arrayList43;
                                                                                            arrayList2 = arrayList44;
                                                                                            str28 = str78;
                                                                                            i12 = i37;
                                                                                            arrayList20 = arrayList23;
                                                                                            str29 = str76;
                                                                                            str14 = str88;
                                                                                            xmlPullParser5 = xmlPullParser9;
                                                                                            z12 = z11;
                                                                                            j26 = j47;
                                                                                            String str94 = str61;
                                                                                            ArrayList arrayList69 = arrayList46;
                                                                                            if (nd.d.i(xmlPullParser5, str94)) {
                                                                                                e10 = e(xmlPullParser5, j46);
                                                                                                str30 = str94;
                                                                                                arrayList29 = arrayList69;
                                                                                                str11 = str58;
                                                                                                str31 = str91;
                                                                                                i11 = i39;
                                                                                                arrayList19 = arrayList67;
                                                                                                kVar4 = t(xmlPullParser, (k.c) kVar4, arrayList20, j17, j40, j26, e10, j11);
                                                                                            } else {
                                                                                                str30 = str94;
                                                                                                arrayList29 = arrayList69;
                                                                                                str11 = str58;
                                                                                                str31 = str91;
                                                                                                i11 = i39;
                                                                                                arrayList19 = arrayList67;
                                                                                                if (nd.d.i(xmlPullParser5, str28)) {
                                                                                                    Pair g10 = g(xmlPullParser);
                                                                                                    Object obj3 = g10.first;
                                                                                                    if (obj3 != null) {
                                                                                                        str90 = (String) obj3;
                                                                                                    }
                                                                                                    Object obj4 = g10.second;
                                                                                                    if (obj4 != null) {
                                                                                                        arrayList61.add((g.b) obj4);
                                                                                                    }
                                                                                                    str32 = str80;
                                                                                                    arrayList30 = arrayList62;
                                                                                                    str33 = str27;
                                                                                                    arrayList31 = arrayList63;
                                                                                                    str34 = str23;
                                                                                                    arrayList32 = arrayList64;
                                                                                                    str35 = str79;
                                                                                                    str36 = str90;
                                                                                                    i16 = i41;
                                                                                                    j47 = j26;
                                                                                                    if (!nd.d.e(xmlPullParser5, str35)) {
                                                                                                        if (a2.n.k(str85)) {
                                                                                                            str37 = a2.n.b(attributeValue16);
                                                                                                        } else if (a2.n.m(str85)) {
                                                                                                            str37 = a2.n.j(attributeValue16);
                                                                                                        } else {
                                                                                                            if (a2.n.l(str85) || "image".equals(a2.n.h(str85))) {
                                                                                                                str37 = str85;
                                                                                                                str38 = str37;
                                                                                                            } else {
                                                                                                                str38 = str85;
                                                                                                                if ("application/mp4".equals(str38)) {
                                                                                                                    str37 = a2.n.e(attributeValue16);
                                                                                                                    if ("text/vtt".equals(str37)) {
                                                                                                                        str37 = "application/x-mp4-vtt";
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    str37 = null;
                                                                                                                }
                                                                                                            }
                                                                                                            if ("audio/eac3".equals(str37)) {
                                                                                                                int i43 = 0;
                                                                                                                while (true) {
                                                                                                                    str39 = "ec+3";
                                                                                                                    if (i43 >= arrayList32.size()) {
                                                                                                                        str37 = "audio/eac3";
                                                                                                                    } else {
                                                                                                                        e eVar2 = (e) arrayList32.get(i43);
                                                                                                                        String str95 = eVar2.f22083a;
                                                                                                                        boolean equals2 = "tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(str95);
                                                                                                                        String str96 = eVar2.f22084b;
                                                                                                                        if ((!equals2 || !"JOC".equals(str96)) && (!"tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014".equals(str95) || !"ec+3".equals(str96))) {
                                                                                                                            i43++;
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                            str39 = attributeValue16;
                                                                                                            i17 = 0;
                                                                                                            int i44 = 0;
                                                                                                            while (true) {
                                                                                                                String str97 = "urn:mpeg:dash:role:2011";
                                                                                                                if (i17 >= arrayList26.size()) {
                                                                                                                    ArrayList arrayList70 = arrayList26;
                                                                                                                    e eVar3 = (e) arrayList70.get(i17);
                                                                                                                    if (fe.b.k("urn:mpeg:dash:role:2011", eVar3.f22083a)) {
                                                                                                                        String str98 = eVar3.f22084b;
                                                                                                                        if (str98 == null || (!str98.equals("forced_subtitle") && !str98.equals("forced-subtitle"))) {
                                                                                                                            i23 = 0;
                                                                                                                        } else {
                                                                                                                            i23 = 2;
                                                                                                                        }
                                                                                                                        i44 |= i23;
                                                                                                                    }
                                                                                                                    i17++;
                                                                                                                    arrayList26 = arrayList70;
                                                                                                                } else {
                                                                                                                    ArrayList arrayList71 = arrayList26;
                                                                                                                    int i45 = 0;
                                                                                                                    int i46 = 0;
                                                                                                                    while (i45 < arrayList71.size()) {
                                                                                                                        e eVar4 = (e) arrayList71.get(i45);
                                                                                                                        ArrayList arrayList72 = arrayList71;
                                                                                                                        if (fe.b.k("urn:mpeg:dash:role:2011", eVar4.f22083a)) {
                                                                                                                            i46 |= p(eVar4.f22084b);
                                                                                                                        }
                                                                                                                        i45++;
                                                                                                                        arrayList71 = arrayList72;
                                                                                                                    }
                                                                                                                    ArrayList arrayList73 = arrayList71;
                                                                                                                    int i47 = 0;
                                                                                                                    int i48 = 0;
                                                                                                                    while (i47 < arrayList25.size()) {
                                                                                                                        ArrayList arrayList74 = arrayList25;
                                                                                                                        ArrayList arrayList75 = arrayList30;
                                                                                                                        e eVar5 = (e) arrayList74.get(i47);
                                                                                                                        ArrayList arrayList76 = arrayList61;
                                                                                                                        boolean k12 = fe.b.k(str97, eVar5.f22083a);
                                                                                                                        String str99 = str97;
                                                                                                                        String str100 = eVar5.f22084b;
                                                                                                                        if (k12) {
                                                                                                                            i22 = p(str100);
                                                                                                                        } else if (fe.b.k("urn:tva:metadata:cs:AudioPurposeCS:2007", eVar5.f22083a)) {
                                                                                                                            if (str100 != null) {
                                                                                                                                switch (str100.hashCode()) {
                                                                                                                                    case 49:
                                                                                                                                        if (str100.equals("1")) {
                                                                                                                                            c10 = 0;
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        break;
                                                                                                                                    case 50:
                                                                                                                                        if (str100.equals("2")) {
                                                                                                                                            c10 = 1;
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        break;
                                                                                                                                    case 51:
                                                                                                                                        if (str100.equals("3")) {
                                                                                                                                            c10 = 2;
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        break;
                                                                                                                                    case 52:
                                                                                                                                        if (str100.equals("4")) {
                                                                                                                                            c10 = 3;
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        break;
                                                                                                                                    case 54:
                                                                                                                                        if (str100.equals("6")) {
                                                                                                                                            c10 = 4;
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        break;
                                                                                                                                }
                                                                                                                                c10 = 65535;
                                                                                                                                if (c10 != 0) {
                                                                                                                                    if (c10 != 1) {
                                                                                                                                        if (c10 != 2) {
                                                                                                                                            if (c10 != 3) {
                                                                                                                                                if (c10 == 4) {
                                                                                                                                                    i22 = 1;
                                                                                                                                                }
                                                                                                                                            } else {
                                                                                                                                                i22 = 8;
                                                                                                                                            }
                                                                                                                                        } else {
                                                                                                                                            i22 = 4;
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        i22 = 2048;
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    i22 = 512;
                                                                                                                                }
                                                                                                                            }
                                                                                                                            i22 = 0;
                                                                                                                        } else {
                                                                                                                            i47++;
                                                                                                                            arrayList61 = arrayList76;
                                                                                                                            str97 = str99;
                                                                                                                            arrayList30 = arrayList75;
                                                                                                                            arrayList25 = arrayList74;
                                                                                                                        }
                                                                                                                        i48 |= i22;
                                                                                                                        i47++;
                                                                                                                        arrayList61 = arrayList76;
                                                                                                                        str97 = str99;
                                                                                                                        arrayList30 = arrayList75;
                                                                                                                        arrayList25 = arrayList74;
                                                                                                                    }
                                                                                                                    ArrayList arrayList77 = arrayList30;
                                                                                                                    ArrayList arrayList78 = arrayList61;
                                                                                                                    ArrayList arrayList79 = arrayList25;
                                                                                                                    int q10 = i48 | i46 | q(arrayList31) | q(arrayList32);
                                                                                                                    int i49 = 0;
                                                                                                                    while (true) {
                                                                                                                        if (i49 < arrayList31.size()) {
                                                                                                                            e eVar6 = (e) arrayList31.get(i49);
                                                                                                                            if ((fe.b.k("http://dashif.org/thumbnail_tile", eVar6.f22083a) || fe.b.k("http://dashif.org/guidelines/thumbnail_tile", eVar6.f22083a)) && (str44 = eVar6.f22084b) != null) {
                                                                                                                                int i50 = y.f11361a;
                                                                                                                                String[] split = str44.split("x", -1);
                                                                                                                                if (split.length == 2) {
                                                                                                                                    i18 = 0;
                                                                                                                                    try {
                                                                                                                                        pair = Pair.create(Integer.valueOf(Integer.parseInt(split[0])), Integer.valueOf(Integer.parseInt(split[1])));
                                                                                                                                    } catch (NumberFormatException unused) {
                                                                                                                                        continue;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                            i49++;
                                                                                                                        } else {
                                                                                                                            i18 = 0;
                                                                                                                            pair = null;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    i.a aVar4 = new i.a();
                                                                                                                    aVar4.f3979a = attributeValue14;
                                                                                                                    aVar4.f3987j = str38;
                                                                                                                    aVar4.f3988k = str37;
                                                                                                                    aVar4.h = str39;
                                                                                                                    aVar4.f3985g = l14;
                                                                                                                    aVar4.f3982d = i44;
                                                                                                                    aVar4.f3983e = q10;
                                                                                                                    aVar4.f3981c = str82;
                                                                                                                    if (pair != null) {
                                                                                                                        i19 = ((Integer) pair.first).intValue();
                                                                                                                    } else {
                                                                                                                        i19 = -1;
                                                                                                                    }
                                                                                                                    aVar4.D = i19;
                                                                                                                    if (pair != null) {
                                                                                                                        i20 = ((Integer) pair.second).intValue();
                                                                                                                    } else {
                                                                                                                        i20 = -1;
                                                                                                                    }
                                                                                                                    aVar4.E = i20;
                                                                                                                    if (a2.n.m(str37)) {
                                                                                                                        aVar4.f3993p = l15;
                                                                                                                        aVar4.f3994q = l16;
                                                                                                                        aVar4.f3995r = k11;
                                                                                                                    } else if (a2.n.k(str37)) {
                                                                                                                        aVar4.f4000x = i16;
                                                                                                                        aVar4.f4001y = l17;
                                                                                                                    } else {
                                                                                                                        if (a2.n.l(str37)) {
                                                                                                                            if ("application/cea-608".equals(str37)) {
                                                                                                                                for (int i51 = i18; i51 < arrayList79.size(); i51++) {
                                                                                                                                    e eVar7 = (e) arrayList79.get(i51);
                                                                                                                                    if ("urn:scte:dash:cc:cea-608:2015".equals(eVar7.f22083a) && (str41 = eVar7.f22084b) != null) {
                                                                                                                                        Matcher matcher = f22071c.matcher(str41);
                                                                                                                                        if (matcher.matches()) {
                                                                                                                                            parseInt = Integer.parseInt(matcher.group(1));
                                                                                                                                            z14 = true;
                                                                                                                                            aVar4.C = parseInt;
                                                                                                                                        } else {
                                                                                                                                            d2.k.f("MpdParser", "Unable to parse CEA-608 channel number from: ".concat(str41));
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                z14 = true;
                                                                                                                                parseInt = -1;
                                                                                                                                aVar4.C = parseInt;
                                                                                                                            } else {
                                                                                                                                if ("application/cea-708".equals(str37)) {
                                                                                                                                    for (int i52 = i18; i52 < arrayList79.size(); i52++) {
                                                                                                                                        e eVar8 = (e) arrayList79.get(i52);
                                                                                                                                        if ("urn:scte:dash:cc:cea-708:2015".equals(eVar8.f22083a) && (str40 = eVar8.f22084b) != null) {
                                                                                                                                            Matcher matcher2 = f22072d.matcher(str40);
                                                                                                                                            if (matcher2.matches()) {
                                                                                                                                                z14 = true;
                                                                                                                                                parseInt = Integer.parseInt(matcher2.group(1));
                                                                                                                                                aVar4.C = parseInt;
                                                                                                                                            } else {
                                                                                                                                                d2.k.f("MpdParser", "Unable to parse CEA-708 service block number from: ".concat(str40));
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                z14 = true;
                                                                                                                                parseInt = -1;
                                                                                                                                aVar4.C = parseInt;
                                                                                                                            }
                                                                                                                            xmlPullParser8 = xmlPullParser2;
                                                                                                                            str7 = str60;
                                                                                                                        } else {
                                                                                                                            z14 = true;
                                                                                                                            if ("image".equals(a2.n.h(str37))) {
                                                                                                                                aVar4.f3993p = l15;
                                                                                                                                aVar4.f3994q = l16;
                                                                                                                            }
                                                                                                                        }
                                                                                                                        androidx.media3.common.i iVar3 = new androidx.media3.common.i(aVar4);
                                                                                                                        if (kVar4 == null) {
                                                                                                                            eVar = kVar4;
                                                                                                                        } else {
                                                                                                                            eVar = new k.e();
                                                                                                                        }
                                                                                                                        if (arrayList27.isEmpty()) {
                                                                                                                            arrayList33 = arrayList27;
                                                                                                                        } else {
                                                                                                                            arrayList33 = arrayList28;
                                                                                                                        }
                                                                                                                        a aVar5 = new a(iVar3, arrayList33, eVar, str36, arrayList78, arrayList77, arrayList31, arrayList32);
                                                                                                                        i28 = a2.n.i(iVar3.f3973t);
                                                                                                                        i21 = i15;
                                                                                                                        if (i21 != -1) {
                                                                                                                            if (i28 != -1) {
                                                                                                                                if (i21 == i28) {
                                                                                                                                    z15 = z14;
                                                                                                                                } else {
                                                                                                                                    z15 = i18;
                                                                                                                                }
                                                                                                                                ac.g.i(z15);
                                                                                                                            }
                                                                                                                            i28 = i21;
                                                                                                                        }
                                                                                                                        ArrayList arrayList80 = arrayList24;
                                                                                                                        arrayList80.add(aVar5);
                                                                                                                        arrayList16 = arrayList80;
                                                                                                                        str74 = str82;
                                                                                                                        z13 = z14;
                                                                                                                        arrayList15 = arrayList79;
                                                                                                                        str42 = str70;
                                                                                                                        arrayList18 = arrayList73;
                                                                                                                        str43 = str26;
                                                                                                                        str20 = str25;
                                                                                                                        arrayList21 = arrayList29;
                                                                                                                        str22 = str31;
                                                                                                                        str21 = str30;
                                                                                                                        xmlPullParser9 = xmlPullParser;
                                                                                                                        if (!nd.d.e(xmlPullParser9, str43)) {
                                                                                                                        }
                                                                                                                    }
                                                                                                                    z14 = true;
                                                                                                                    androidx.media3.common.i iVar32 = new androidx.media3.common.i(aVar4);
                                                                                                                    if (kVar4 == null) {
                                                                                                                    }
                                                                                                                    if (arrayList27.isEmpty()) {
                                                                                                                    }
                                                                                                                    a aVar52 = new a(iVar32, arrayList33, eVar, str36, arrayList78, arrayList77, arrayList31, arrayList32);
                                                                                                                    i28 = a2.n.i(iVar32.f3973t);
                                                                                                                    i21 = i15;
                                                                                                                    if (i21 != -1) {
                                                                                                                    }
                                                                                                                    ArrayList arrayList802 = arrayList24;
                                                                                                                    arrayList802.add(aVar52);
                                                                                                                    arrayList16 = arrayList802;
                                                                                                                    str74 = str82;
                                                                                                                    z13 = z14;
                                                                                                                    arrayList15 = arrayList79;
                                                                                                                    str42 = str70;
                                                                                                                    arrayList18 = arrayList73;
                                                                                                                    str43 = str26;
                                                                                                                    str20 = str25;
                                                                                                                    arrayList21 = arrayList29;
                                                                                                                    str22 = str31;
                                                                                                                    str21 = str30;
                                                                                                                    xmlPullParser9 = xmlPullParser;
                                                                                                                    if (!nd.d.e(xmlPullParser9, str43)) {
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                        str38 = str85;
                                                                                                        if ("audio/eac3".equals(str37)) {
                                                                                                        }
                                                                                                        str39 = attributeValue16;
                                                                                                        i17 = 0;
                                                                                                        int i442 = 0;
                                                                                                        while (true) {
                                                                                                            String str972 = "urn:mpeg:dash:role:2011";
                                                                                                            if (i17 >= arrayList26.size()) {
                                                                                                            }
                                                                                                            i17++;
                                                                                                            arrayList26 = arrayList70;
                                                                                                        }
                                                                                                    } else {
                                                                                                        arrayList62 = arrayList30;
                                                                                                        str80 = str32;
                                                                                                        str23 = str34;
                                                                                                        arrayList63 = arrayList31;
                                                                                                        str90 = str36;
                                                                                                        arrayList64 = arrayList32;
                                                                                                        i41 = i16;
                                                                                                        str79 = str35;
                                                                                                        str51 = str2;
                                                                                                        str86 = str15;
                                                                                                        i39 = i11;
                                                                                                        z11 = z12;
                                                                                                        arrayList66 = arrayList25;
                                                                                                        arrayList67 = arrayList19;
                                                                                                        str89 = str16;
                                                                                                        arrayList61 = arrayList61;
                                                                                                        f17 = f10;
                                                                                                        str64 = str18;
                                                                                                        arrayList37 = arrayList3;
                                                                                                        arrayList60 = arrayList20;
                                                                                                        arrayList48 = arrayList26;
                                                                                                        arrayList22 = arrayList28;
                                                                                                        str88 = str14;
                                                                                                        str63 = str26;
                                                                                                        str65 = str13;
                                                                                                        str68 = str25;
                                                                                                        arrayList51 = arrayList24;
                                                                                                        i36 = i15;
                                                                                                        arrayList42 = arrayList8;
                                                                                                        str66 = str9;
                                                                                                        arrayList46 = arrayList29;
                                                                                                        str58 = str11;
                                                                                                        str67 = str31;
                                                                                                        str61 = str30;
                                                                                                        xmlPullParser9 = xmlPullParser;
                                                                                                        arrayList41 = arrayList6;
                                                                                                        i37 = i12;
                                                                                                        arrayList12 = arrayList17;
                                                                                                        str81 = str33;
                                                                                                        arrayList44 = arrayList2;
                                                                                                        str76 = str29;
                                                                                                        arrayList43 = arrayList5;
                                                                                                        str83 = str;
                                                                                                        str78 = str28;
                                                                                                        arrayList65 = arrayList27;
                                                                                                        i40 = i13;
                                                                                                    }
                                                                                                } else {
                                                                                                    str32 = str80;
                                                                                                    if (nd.d.i(xmlPullParser5, str32)) {
                                                                                                        arrayList30 = arrayList62;
                                                                                                        arrayList30.add(i(xmlPullParser5, str32));
                                                                                                        str33 = str27;
                                                                                                        arrayList31 = arrayList63;
                                                                                                        str34 = str23;
                                                                                                        arrayList32 = arrayList64;
                                                                                                        str35 = str79;
                                                                                                        str36 = str90;
                                                                                                        i16 = i41;
                                                                                                        j47 = j26;
                                                                                                        if (!nd.d.e(xmlPullParser5, str35)) {
                                                                                                        }
                                                                                                    } else {
                                                                                                        str33 = str27;
                                                                                                        arrayList30 = arrayList62;
                                                                                                        if (nd.d.i(xmlPullParser5, str33)) {
                                                                                                            arrayList31 = arrayList63;
                                                                                                            arrayList31.add(i(xmlPullParser5, str33));
                                                                                                            str34 = str23;
                                                                                                            arrayList32 = arrayList64;
                                                                                                            str35 = str79;
                                                                                                            str36 = str90;
                                                                                                            i16 = i41;
                                                                                                            j47 = j26;
                                                                                                            if (!nd.d.e(xmlPullParser5, str35)) {
                                                                                                            }
                                                                                                        } else {
                                                                                                            str34 = str23;
                                                                                                            arrayList31 = arrayList63;
                                                                                                            if (nd.d.i(xmlPullParser5, str34)) {
                                                                                                                arrayList32 = arrayList64;
                                                                                                                arrayList32.add(i(xmlPullParser5, str34));
                                                                                                            } else {
                                                                                                                arrayList32 = arrayList64;
                                                                                                                c(xmlPullParser);
                                                                                                            }
                                                                                                            str35 = str79;
                                                                                                            str36 = str90;
                                                                                                            i16 = i41;
                                                                                                            j47 = j26;
                                                                                                            if (!nd.d.e(xmlPullParser5, str35)) {
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        j46 = e10;
                                                                                        str32 = str80;
                                                                                        arrayList30 = arrayList62;
                                                                                        str33 = str27;
                                                                                        arrayList31 = arrayList63;
                                                                                        str34 = str23;
                                                                                        arrayList32 = arrayList64;
                                                                                        str35 = str79;
                                                                                        str36 = str90;
                                                                                        i16 = i41;
                                                                                        j47 = j26;
                                                                                        if (!nd.d.e(xmlPullParser5, str35)) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            str15 = str86;
                                                                            str2 = str51;
                                                                            str11 = str58;
                                                                            str30 = str61;
                                                                            str26 = str63;
                                                                            arrayList6 = arrayList41;
                                                                            str13 = str65;
                                                                            str9 = str66;
                                                                            arrayList8 = arrayList42;
                                                                            str25 = str68;
                                                                            str31 = str67;
                                                                            f10 = f17;
                                                                            arrayList29 = arrayList46;
                                                                            i15 = i36;
                                                                            arrayList24 = arrayList51;
                                                                            str32 = str80;
                                                                            str = str83;
                                                                            i11 = i39;
                                                                            str36 = str90;
                                                                            arrayList25 = arrayList66;
                                                                            arrayList19 = arrayList67;
                                                                            arrayList31 = arrayList63;
                                                                            i13 = i40;
                                                                            str16 = str89;
                                                                            arrayList20 = arrayList23;
                                                                            arrayList26 = arrayList48;
                                                                            str18 = str64;
                                                                            arrayList27 = arrayList65;
                                                                            arrayList3 = arrayList37;
                                                                            arrayList5 = arrayList43;
                                                                            arrayList2 = arrayList44;
                                                                            str28 = str78;
                                                                            str34 = str23;
                                                                            i12 = i37;
                                                                            arrayList32 = arrayList64;
                                                                            str29 = str76;
                                                                            str14 = str88;
                                                                            z12 = z11;
                                                                            str33 = str81;
                                                                            arrayList17 = arrayList12;
                                                                            str35 = str79;
                                                                            arrayList30 = arrayList62;
                                                                            arrayList28 = arrayList22;
                                                                            xmlPullParser5 = xmlPullParser9;
                                                                            i16 = i41;
                                                                            if (!nd.d.e(xmlPullParser5, str35)) {
                                                                            }
                                                                        }
                                                                    } else {
                                                                        arrayList14 = arrayList52;
                                                                        str2 = str51;
                                                                        arrayList15 = arrayList47;
                                                                        str11 = str58;
                                                                        String str101 = str61;
                                                                        str12 = str63;
                                                                        arrayList6 = arrayList41;
                                                                        str13 = str65;
                                                                        str9 = str66;
                                                                        arrayList8 = arrayList42;
                                                                        arrayList5 = arrayList43;
                                                                        arrayList2 = arrayList44;
                                                                        String str102 = str68;
                                                                        str14 = str69;
                                                                        ArrayList arrayList81 = arrayList46;
                                                                        i11 = i25;
                                                                        f10 = f15;
                                                                        i12 = i26;
                                                                        arrayList16 = arrayList51;
                                                                        str15 = str73;
                                                                        str16 = str71;
                                                                        i13 = i27;
                                                                        str = str72;
                                                                        arrayList17 = arrayList12;
                                                                        z13 = true;
                                                                        str17 = str74;
                                                                        arrayList18 = arrayList48;
                                                                        i14 = i28;
                                                                        str18 = str64;
                                                                        arrayList19 = arrayList49;
                                                                        str19 = str62;
                                                                        arrayList3 = arrayList37;
                                                                        String str103 = str67;
                                                                        arrayList20 = arrayList60;
                                                                        z12 = z11;
                                                                        if (nd.d.i(xmlPullParser9, str103)) {
                                                                            s10 = r(xmlPullParser9, (k.e) kVar2);
                                                                            xmlPullParser4 = xmlPullParser9;
                                                                            str20 = str102;
                                                                        } else {
                                                                            str20 = str102;
                                                                            if (nd.d.i(xmlPullParser9, str20)) {
                                                                                j43 = e(xmlPullParser9, j43);
                                                                                xmlPullParser4 = xmlPullParser9;
                                                                                s10 = s(xmlPullParser, (k.b) kVar2, j17, j40, j24, j43, j11);
                                                                            } else {
                                                                                xmlPullParser4 = xmlPullParser9;
                                                                                j25 = j43;
                                                                                if (nd.d.i(xmlPullParser4, str101)) {
                                                                                    long e11 = e(xmlPullParser4, j25);
                                                                                    str21 = str101;
                                                                                    str22 = str103;
                                                                                    kVar2 = t(xmlPullParser, (k.c) kVar2, arrayList20, j17, j40, j24, e11, j11);
                                                                                    j43 = e11;
                                                                                    arrayList21 = arrayList81;
                                                                                    xmlPullParser9 = xmlPullParser4;
                                                                                    str74 = str17;
                                                                                    i28 = i14;
                                                                                    str42 = str70;
                                                                                    str43 = str12;
                                                                                    if (!nd.d.e(xmlPullParser9, str43)) {
                                                                                    }
                                                                                } else {
                                                                                    str21 = str101;
                                                                                    str22 = str103;
                                                                                    if (nd.d.i(xmlPullParser4, "InbandEventStream")) {
                                                                                        arrayList21 = arrayList81;
                                                                                        arrayList21.add(i(xmlPullParser4, "InbandEventStream"));
                                                                                    } else {
                                                                                        arrayList21 = arrayList81;
                                                                                        if (nd.d.i(xmlPullParser4, "Label")) {
                                                                                            String str104 = "";
                                                                                            do {
                                                                                                xmlPullParser4.next();
                                                                                                if (xmlPullParser4.getEventType() == 4) {
                                                                                                    str104 = xmlPullParser4.getText();
                                                                                                } else {
                                                                                                    c(xmlPullParser4);
                                                                                                }
                                                                                            } while (!nd.d.e(xmlPullParser4, "Label"));
                                                                                            str70 = str104;
                                                                                        } else if (nd.d.h(xmlPullParser)) {
                                                                                            c(xmlPullParser);
                                                                                        }
                                                                                    }
                                                                                    j43 = j25;
                                                                                    xmlPullParser9 = xmlPullParser4;
                                                                                    str74 = str17;
                                                                                    i28 = i14;
                                                                                    str42 = str70;
                                                                                    str43 = str12;
                                                                                    if (!nd.d.e(xmlPullParser9, str43)) {
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        kVar2 = s10;
                                                                        str22 = str103;
                                                                        str21 = str101;
                                                                        arrayList21 = arrayList81;
                                                                        xmlPullParser9 = xmlPullParser4;
                                                                        str74 = str17;
                                                                        i28 = i14;
                                                                        str42 = str70;
                                                                        str43 = str12;
                                                                        if (!nd.d.e(xmlPullParser9, str43)) {
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    str3 = str52;
                                                    arrayList34 = arrayList53;
                                                    arrayList14 = arrayList52;
                                                    str2 = str51;
                                                    xmlPullParser4 = xmlPullParser9;
                                                    arrayList15 = arrayList47;
                                                    arrayList13 = arrayList45;
                                                    str11 = str58;
                                                    str21 = str61;
                                                    str12 = str63;
                                                    arrayList6 = arrayList41;
                                                    str13 = str65;
                                                    str9 = str66;
                                                    arrayList8 = arrayList42;
                                                    arrayList5 = arrayList43;
                                                    arrayList2 = arrayList44;
                                                    str20 = str68;
                                                    str14 = str69;
                                                    arrayList21 = arrayList46;
                                                    i11 = i25;
                                                    f10 = f15;
                                                    i12 = i26;
                                                    arrayList16 = arrayList51;
                                                    str15 = str73;
                                                    str16 = str71;
                                                    i13 = i27;
                                                    str = str72;
                                                    arrayList17 = arrayList12;
                                                    z13 = true;
                                                    str17 = str74;
                                                    arrayList18 = arrayList48;
                                                    i14 = i28;
                                                    str18 = str64;
                                                    arrayList19 = arrayList49;
                                                    str19 = str62;
                                                    arrayList3 = arrayList37;
                                                    str22 = str67;
                                                    j25 = j43;
                                                    arrayList20 = arrayList34;
                                                    z12 = z11;
                                                    j43 = j25;
                                                    xmlPullParser9 = xmlPullParser4;
                                                    str74 = str17;
                                                    i28 = i14;
                                                    str42 = str70;
                                                    str43 = str12;
                                                    if (!nd.d.e(xmlPullParser9, str43)) {
                                                    }
                                                }
                                            }
                                            j24 = j24;
                                            arrayList14 = arrayList52;
                                            str2 = str51;
                                            arrayList15 = arrayList47;
                                            arrayList13 = arrayList45;
                                            str3 = str52;
                                            str11 = str58;
                                            str21 = str61;
                                            str43 = str63;
                                            arrayList6 = arrayList41;
                                            str13 = str65;
                                            str9 = str66;
                                            arrayList8 = arrayList42;
                                            arrayList5 = arrayList43;
                                            arrayList2 = arrayList44;
                                            str20 = str68;
                                            str14 = str69;
                                            arrayList21 = arrayList46;
                                            i11 = i25;
                                            f10 = f15;
                                            i12 = i26;
                                            arrayList16 = arrayList51;
                                            str15 = str73;
                                            str16 = str71;
                                            i13 = i27;
                                            str = str72;
                                            z13 = true;
                                            arrayList17 = arrayList11;
                                            arrayList18 = arrayList48;
                                            str18 = str64;
                                            arrayList19 = arrayList49;
                                            str19 = str62;
                                            arrayList3 = arrayList37;
                                            str22 = str67;
                                            str42 = str70;
                                            arrayList20 = arrayList53;
                                            z12 = z11;
                                            if (!nd.d.e(xmlPullParser9, str43)) {
                                            }
                                        }
                                    } else {
                                        str = str57;
                                        String str105 = str59;
                                        arrayList5 = arrayList35;
                                        arrayList2 = arrayList36;
                                        str2 = str51;
                                        arrayList6 = arrayList4;
                                        String str106 = str56;
                                        str3 = str52;
                                        arrayList7 = arrayList40;
                                        arrayList3 = arrayList37;
                                        String str107 = str58;
                                        z13 = true;
                                        ArrayList arrayList82 = arrayList38;
                                        z12 = z11;
                                        xmlPullParser3 = xmlPullParser;
                                        if (nd.d.i(xmlPullParser3, "EventStream")) {
                                            String str108 = str106;
                                            String attributeValue17 = xmlPullParser3.getAttributeValue(null, str108);
                                            if (attributeValue17 == null) {
                                                attributeValue17 = "";
                                            }
                                            str8 = str107;
                                            String attributeValue18 = xmlPullParser3.getAttributeValue(null, str8);
                                            if (attributeValue18 == null) {
                                                attributeValue18 = "";
                                            }
                                            long m4 = m(xmlPullParser3, "timescale", 1L);
                                            long j48 = 0;
                                            long m7 = m(xmlPullParser3, "presentationTimeOffset", 0L);
                                            ArrayList arrayList83 = new ArrayList();
                                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                                            while (true) {
                                                xmlPullParser.next();
                                                if (nd.d.i(xmlPullParser3, "Event")) {
                                                    arrayList8 = arrayList82;
                                                    long m10 = m(xmlPullParser3, str, j48);
                                                    str10 = str105;
                                                    long m11 = m(xmlPullParser3, str10, -9223372036854775807L);
                                                    str9 = str108;
                                                    long m12 = m(xmlPullParser3, "presentationTime", 0L);
                                                    long j49 = m4;
                                                    long Q = y.Q(m11, 1000L, j49);
                                                    long Q2 = y.Q(m12 - m7, 1000000L, j49);
                                                    String attributeValue19 = xmlPullParser3.getAttributeValue(null, "messageData");
                                                    if (attributeValue19 == null) {
                                                        attributeValue19 = null;
                                                    }
                                                    byteArrayOutputStream.reset();
                                                    XmlSerializer newSerializer = Xml.newSerializer();
                                                    newSerializer.setOutput(byteArrayOutputStream, wd.d.f34170c.name());
                                                    xmlPullParser.nextToken();
                                                    while (!nd.d.e(xmlPullParser3, "Event")) {
                                                        switch (xmlPullParser.getEventType()) {
                                                            case 0:
                                                                j22 = m4;
                                                                j23 = m7;
                                                                newSerializer.startDocument(null, Boolean.FALSE);
                                                                break;
                                                            case 1:
                                                                j22 = m4;
                                                                j23 = m7;
                                                                newSerializer.endDocument();
                                                                break;
                                                            case 2:
                                                                j22 = m4;
                                                                newSerializer.startTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                                                                int i53 = 0;
                                                                while (i53 < xmlPullParser.getAttributeCount()) {
                                                                    newSerializer.attribute(xmlPullParser3.getAttributeNamespace(i53), xmlPullParser3.getAttributeName(i53), xmlPullParser3.getAttributeValue(i53));
                                                                    i53++;
                                                                    m7 = m7;
                                                                }
                                                                j23 = m7;
                                                                break;
                                                            case 3:
                                                                j22 = m4;
                                                                newSerializer.endTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                                                                j23 = m7;
                                                                break;
                                                            case 4:
                                                                newSerializer.text(xmlPullParser.getText());
                                                                j22 = m4;
                                                                j23 = m7;
                                                                break;
                                                            case 5:
                                                                newSerializer.cdsect(xmlPullParser.getText());
                                                                j22 = m4;
                                                                j23 = m7;
                                                                break;
                                                            case 6:
                                                                newSerializer.entityRef(xmlPullParser.getText());
                                                                j22 = m4;
                                                                j23 = m7;
                                                                break;
                                                            case 7:
                                                                newSerializer.ignorableWhitespace(xmlPullParser.getText());
                                                                j22 = m4;
                                                                j23 = m7;
                                                                break;
                                                            case 8:
                                                                newSerializer.processingInstruction(xmlPullParser.getText());
                                                                j22 = m4;
                                                                j23 = m7;
                                                                break;
                                                            case 9:
                                                                newSerializer.comment(xmlPullParser.getText());
                                                                j22 = m4;
                                                                j23 = m7;
                                                                break;
                                                            case 10:
                                                                newSerializer.docdecl(xmlPullParser.getText());
                                                                j22 = m4;
                                                                j23 = m7;
                                                                break;
                                                            default:
                                                                j22 = m4;
                                                                j23 = m7;
                                                                break;
                                                        }
                                                        xmlPullParser.nextToken();
                                                        m4 = j22;
                                                        m7 = j23;
                                                    }
                                                    j20 = m4;
                                                    j21 = m7;
                                                    newSerializer.flush();
                                                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                                                    Long valueOf = Long.valueOf(Q2);
                                                    if (attributeValue19 != null) {
                                                        byteArray = y.C(attributeValue19);
                                                    }
                                                    arrayList83.add(Pair.create(valueOf, new j3.a(attributeValue17, attributeValue18, Q, m10, byteArray)));
                                                } else {
                                                    j20 = m4;
                                                    j21 = m7;
                                                    str9 = str108;
                                                    arrayList8 = arrayList82;
                                                    str10 = str105;
                                                    c(xmlPullParser);
                                                }
                                                if (nd.d.e(xmlPullParser3, "EventStream")) {
                                                    long[] jArr = new long[arrayList83.size()];
                                                    j3.a[] aVarArr = new j3.a[arrayList83.size()];
                                                    for (int i54 = 0; i54 < arrayList83.size(); i54++) {
                                                        Pair pair2 = (Pair) arrayList83.get(i54);
                                                        jArr[i54] = ((Long) pair2.first).longValue();
                                                        aVarArr[i54] = (j3.a) pair2.second;
                                                    }
                                                    arrayList10 = arrayList39;
                                                    arrayList10.add(new f(attributeValue17, attributeValue18, jArr, aVarArr));
                                                } else {
                                                    str105 = str10;
                                                    m4 = j20;
                                                    m7 = j21;
                                                    arrayList82 = arrayList8;
                                                    str108 = str9;
                                                    j48 = 0;
                                                }
                                            }
                                        } else {
                                            arrayList8 = arrayList82;
                                            ArrayList arrayList84 = arrayList39;
                                            if (nd.d.i(xmlPullParser3, "SegmentBase")) {
                                                kVar = r(xmlPullParser3, null);
                                                arrayList9 = arrayList84;
                                                str4 = str107;
                                                xmlPullParser8 = xmlPullParser3;
                                                str6 = str105;
                                                str7 = str60;
                                                str5 = str106;
                                                j16 = -9223372036854775807L;
                                                xmlPullParser2 = xmlPullParser8;
                                            } else {
                                                if (nd.d.i(xmlPullParser3, "SegmentList")) {
                                                    long e12 = e(xmlPullParser3, -9223372036854775807L);
                                                    arrayList9 = arrayList84;
                                                    str4 = str107;
                                                    str5 = str106;
                                                    t7 = s(xmlPullParser, null, j17, j40, j19, e12, j11);
                                                    str6 = str105;
                                                    j41 = e12;
                                                    j16 = -9223372036854775807L;
                                                    xmlPullParser2 = xmlPullParser3;
                                                } else {
                                                    arrayList9 = arrayList84;
                                                    str4 = str107;
                                                    str5 = str106;
                                                    if (nd.d.i(xmlPullParser3, str61)) {
                                                        long e13 = e(xmlPullParser3, -9223372036854775807L);
                                                        t.b bVar5 = t.f35504b;
                                                        j16 = -9223372036854775807L;
                                                        str6 = str105;
                                                        xmlPullParser2 = xmlPullParser3;
                                                        t7 = t(xmlPullParser, null, n0.f35468e, j17, j40, j19, e13, j11);
                                                        j41 = e13;
                                                    } else {
                                                        str6 = str105;
                                                        j16 = -9223372036854775807L;
                                                        xmlPullParser2 = xmlPullParser3;
                                                        if (nd.d.i(xmlPullParser2, "AssetIdentifier")) {
                                                            i(xmlPullParser2, "AssetIdentifier");
                                                        } else {
                                                            c(xmlPullParser);
                                                        }
                                                        xmlPullParser8 = xmlPullParser2;
                                                        str7 = str60;
                                                    }
                                                }
                                                kVar = t7;
                                                xmlPullParser8 = xmlPullParser2;
                                                str7 = str60;
                                            }
                                        }
                                    }
                                    arrayList9 = arrayList10;
                                    str4 = str8;
                                    str6 = str10;
                                    str5 = str9;
                                    j16 = -9223372036854775807L;
                                    xmlPullParser2 = xmlPullParser3;
                                    xmlPullParser8 = xmlPullParser2;
                                    str7 = str60;
                                }
                                if (nd.d.e(xmlPullParser8, str7)) {
                                    Pair create = Pair.create(new g(attributeValue8, j39, arrayList8, arrayList9), Long.valueOf(j40));
                                    g gVar = (g) create.first;
                                    if (gVar.f22091b == j16) {
                                        if (equals) {
                                            j31 = j18;
                                            z21 = z13;
                                            arrayList = arrayList5;
                                        } else {
                                            throw ParserException.b("Unable to determine start of period " + arrayList5.size(), null);
                                        }
                                    } else {
                                        long longValue = ((Long) create.second).longValue();
                                        if (longValue == j16) {
                                            j27 = j16;
                                        } else {
                                            j27 = gVar.f22091b + longValue;
                                        }
                                        arrayList = arrayList5;
                                        arrayList.add(gVar);
                                        j31 = j27;
                                        z21 = z23;
                                    }
                                    z23 = z21;
                                    xmlPullParser7 = xmlPullParser2;
                                } else {
                                    str60 = str7;
                                    arrayList39 = arrayList9;
                                    str58 = str4;
                                    str51 = str2;
                                    str56 = str5;
                                    z11 = z12;
                                    arrayList4 = arrayList6;
                                    j31 = j18;
                                    j42 = j19;
                                    arrayList40 = arrayList7;
                                    arrayList37 = arrayList3;
                                    arrayList36 = arrayList2;
                                    str52 = str3;
                                    arrayList35 = arrayList5;
                                    str57 = str;
                                    str59 = str6;
                                    arrayList38 = arrayList8;
                                }
                            }
                        } else {
                            arrayList = arrayList35;
                            arrayList2 = arrayList36;
                            z12 = z11;
                            arrayList3 = c11;
                            xmlPullParser2 = xmlPullParser6;
                            j16 = -9223372036854775807L;
                            z13 = true;
                            c(xmlPullParser);
                            j31 = j31;
                        }
                        if (nd.d.e(xmlPullParser7, "MPD")) {
                        }
                    }
                }
            }
            j15 = j32;
            arrayList = arrayList35;
            arrayList2 = arrayList36;
            z12 = z11;
            arrayList3 = c11;
            xmlPullParser2 = xmlPullParser6;
            j16 = -9223372036854775807L;
            z13 = true;
            if (nd.d.e(xmlPullParser7, "MPD")) {
            }
        }
    }

    public static i o(XmlPullParser xmlPullParser, String str, String str2) {
        long j10;
        long j11;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, str2);
        if (attributeValue2 != null) {
            String[] split = attributeValue2.split("-");
            j10 = Long.parseLong(split[0]);
            if (split.length == 2) {
                j11 = (Long.parseLong(split[1]) - j10) + 1;
                return new i(j10, j11, attributeValue);
            }
        } else {
            j10 = 0;
        }
        j11 = -1;
        return new i(j10, j11, attributeValue);
    }

    public static int p(String str) {
        if (str == null) {
            return 0;
        }
        char c10 = 65535;
        switch (str.hashCode()) {
            case -2060497896:
                if (str.equals("subtitle")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1724546052:
                if (str.equals("description")) {
                    c10 = 1;
                    break;
                }
                break;
            case -1580883024:
                if (str.equals("enhanced-audio-intelligibility")) {
                    c10 = 2;
                    break;
                }
                break;
            case -1574842690:
                if (str.equals("forced_subtitle")) {
                    c10 = 3;
                    break;
                }
                break;
            case -1408024454:
                if (str.equals("alternate")) {
                    c10 = 4;
                    break;
                }
                break;
            case -1396432756:
                if (str.equals("forced-subtitle")) {
                    c10 = 5;
                    break;
                }
                break;
            case 99825:
                if (str.equals("dub")) {
                    c10 = 6;
                    break;
                }
                break;
            case 3343801:
                if (str.equals("main")) {
                    c10 = 7;
                    break;
                }
                break;
            case 3530173:
                if (str.equals("sign")) {
                    c10 = '\b';
                    break;
                }
                break;
            case 552573414:
                if (str.equals("caption")) {
                    c10 = '\t';
                    break;
                }
                break;
            case 899152809:
                if (str.equals("commentary")) {
                    c10 = '\n';
                    break;
                }
                break;
            case 1629013393:
                if (str.equals("emergency")) {
                    c10 = 11;
                    break;
                }
                break;
            case 1855372047:
                if (str.equals("supplementary")) {
                    c10 = '\f';
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
            case 3:
            case 5:
                return 128;
            case 1:
                return 512;
            case 2:
                return 2048;
            case 4:
                return 2;
            case 6:
                return 16;
            case 7:
                return 1;
            case '\b':
                return 256;
            case '\t':
                return 64;
            case '\n':
                return 8;
            case 11:
                return 32;
            case '\f':
                return 4;
            default:
                return 0;
        }
    }

    public static int q(ArrayList arrayList) {
        int i10 = 0;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            if (fe.b.k("http://dashif.org/guidelines/trickmode", ((e) arrayList.get(i11)).f22083a)) {
                i10 |= 16384;
            }
        }
        return i10;
    }

    public static k.e r(XmlPullParser xmlPullParser, k.e eVar) {
        long j10;
        long j11;
        long j12;
        long j13;
        long j14;
        if (eVar != null) {
            j10 = eVar.f22115b;
        } else {
            j10 = 1;
        }
        long m4 = m(xmlPullParser, "timescale", j10);
        long j15 = 0;
        if (eVar != null) {
            j11 = eVar.f22116c;
        } else {
            j11 = 0;
        }
        long m7 = m(xmlPullParser, "presentationTimeOffset", j11);
        if (eVar != null) {
            j12 = eVar.f22128d;
        } else {
            j12 = 0;
        }
        if (eVar != null) {
            j15 = eVar.f22129e;
        }
        i iVar = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "indexRange");
        if (attributeValue != null) {
            String[] split = attributeValue.split("-");
            long parseLong = Long.parseLong(split[0]);
            j13 = (Long.parseLong(split[1]) - parseLong) + 1;
            j14 = parseLong;
        } else {
            j13 = j15;
            j14 = j12;
        }
        if (eVar != null) {
            iVar = eVar.f22114a;
        }
        do {
            xmlPullParser.next();
            if (nd.d.i(xmlPullParser, "Initialization")) {
                iVar = o(xmlPullParser, "sourceURL", "range");
            } else {
                c(xmlPullParser);
            }
        } while (!nd.d.e(xmlPullParser, "SegmentBase"));
        return new k.e(iVar, m4, m7, j14, j13);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static k.b s(XmlPullParser xmlPullParser, k.b bVar, long j10, long j11, long j12, long j13, long j14) {
        long j15;
        long j16;
        long j17;
        long j18;
        long j19;
        List list;
        long j20 = 1;
        if (bVar != null) {
            j15 = bVar.f22115b;
        } else {
            j15 = 1;
        }
        long m4 = m(xmlPullParser, "timescale", j15);
        if (bVar != null) {
            j16 = bVar.f22116c;
        } else {
            j16 = 0;
        }
        long m7 = m(xmlPullParser, "presentationTimeOffset", j16);
        if (bVar != null) {
            j17 = bVar.f22118e;
        } else {
            j17 = -9223372036854775807L;
        }
        long m10 = m(xmlPullParser, "duration", j17);
        if (bVar != null) {
            j20 = bVar.f22117d;
        }
        long m11 = m(xmlPullParser, "startNumber", j20);
        if (j13 == -9223372036854775807L) {
            j18 = j12;
        } else {
            j18 = j13;
        }
        if (j18 == Long.MAX_VALUE) {
            j19 = -9223372036854775807L;
        } else {
            j19 = j18;
        }
        List list2 = null;
        i iVar = null;
        List list3 = null;
        do {
            xmlPullParser.next();
            if (nd.d.i(xmlPullParser, "Initialization")) {
                iVar = o(xmlPullParser, "sourceURL", "range");
            } else if (nd.d.i(xmlPullParser, "SegmentTimeline")) {
                list3 = u(xmlPullParser, m4, j11);
            } else if (nd.d.i(xmlPullParser, "SegmentURL")) {
                if (list2 == null) {
                    list2 = new ArrayList();
                }
                list2.add(o(xmlPullParser, "media", "mediaRange"));
            } else {
                c(xmlPullParser);
            }
        } while (!nd.d.e(xmlPullParser, "SegmentList"));
        if (bVar != null) {
            if (iVar == null) {
                iVar = bVar.f22114a;
            }
            if (list3 == null) {
                list3 = bVar.f22119f;
            }
            if (list2 == null) {
                list = bVar.f22122j;
                return new k.b(iVar, m4, m7, m11, m10, list3, j19, list, y.K(j14), y.K(j10));
            }
        }
        list = list2;
        return new k.b(iVar, m4, m7, m11, m10, list3, j19, list, y.K(j14), y.K(j10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static k.c t(XmlPullParser xmlPullParser, k.c cVar, List list, long j10, long j11, long j12, long j13, long j14) {
        long j15;
        long j16;
        long j17;
        long j18;
        long j19;
        long j20;
        n nVar;
        n nVar2;
        i iVar;
        List list2;
        long j21 = 1;
        if (cVar != null) {
            j15 = cVar.f22115b;
        } else {
            j15 = 1;
        }
        long m4 = m(xmlPullParser, "timescale", j15);
        if (cVar != null) {
            j16 = cVar.f22116c;
        } else {
            j16 = 0;
        }
        long m7 = m(xmlPullParser, "presentationTimeOffset", j16);
        if (cVar != null) {
            j17 = cVar.f22118e;
        } else {
            j17 = -9223372036854775807L;
        }
        long m10 = m(xmlPullParser, "duration", j17);
        if (cVar != null) {
            j21 = cVar.f22117d;
        }
        long m11 = m(xmlPullParser, "startNumber", j21);
        int i10 = 0;
        while (true) {
            if (i10 < list.size()) {
                e eVar = (e) list.get(i10);
                if (fe.b.k("http://dashif.org/guidelines/last-segment-number", eVar.f22083a)) {
                    j18 = Long.parseLong(eVar.f22084b);
                    break;
                }
                i10++;
            } else {
                j18 = -1;
                break;
            }
        }
        long j22 = j18;
        if (j13 == -9223372036854775807L) {
            j19 = j12;
        } else {
            j19 = j13;
        }
        if (j19 == Long.MAX_VALUE) {
            j20 = -9223372036854775807L;
        } else {
            j20 = j19;
        }
        i iVar2 = null;
        if (cVar != null) {
            nVar = cVar.f22124k;
        } else {
            nVar = null;
        }
        n v4 = v(xmlPullParser, "media", nVar);
        if (cVar != null) {
            nVar2 = cVar.f22123j;
        } else {
            nVar2 = null;
        }
        n v10 = v(xmlPullParser, "initialization", nVar2);
        List list3 = null;
        do {
            xmlPullParser.next();
            if (nd.d.i(xmlPullParser, "Initialization")) {
                iVar2 = o(xmlPullParser, "sourceURL", "range");
            } else if (nd.d.i(xmlPullParser, "SegmentTimeline")) {
                list3 = u(xmlPullParser, m4, j11);
            } else {
                c(xmlPullParser);
            }
        } while (!nd.d.e(xmlPullParser, "SegmentTemplate"));
        if (cVar != null) {
            if (iVar2 == null) {
                iVar2 = cVar.f22114a;
            }
            if (list3 == null) {
                list2 = cVar.f22119f;
                iVar = iVar2;
                return new k.c(iVar, m4, m7, m11, j22, m10, list2, j20, v10, v4, y.K(j14), y.K(j10));
            }
        }
        iVar = iVar2;
        list2 = list3;
        return new k.c(iVar, m4, m7, m11, j22, m10, list2, j20, v10, v4, y.K(j14), y.K(j10));
    }

    public static ArrayList u(XmlPullParser xmlPullParser, long j10, long j11) {
        ArrayList arrayList = new ArrayList();
        long j12 = 0;
        long j13 = -9223372036854775807L;
        boolean z10 = false;
        int i10 = 0;
        do {
            xmlPullParser.next();
            if (nd.d.i(xmlPullParser, "S")) {
                long m4 = m(xmlPullParser, "t", -9223372036854775807L);
                if (z10) {
                    j12 = b(arrayList, j12, j13, i10, m4);
                }
                if (m4 == -9223372036854775807L) {
                    m4 = j12;
                }
                long m7 = m(xmlPullParser, "d", -9223372036854775807L);
                i10 = l(xmlPullParser, "r", 0);
                z10 = true;
                j13 = m7;
                j12 = m4;
            } else {
                c(xmlPullParser);
            }
        } while (!nd.d.e(xmlPullParser, "SegmentTimeline"));
        if (z10) {
            b(arrayList, j12, j13, i10, y.Q(j11, j10, 1000L));
        }
        return arrayList;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x00c6. Please report as an issue. */
    public static n v(XmlPullParser xmlPullParser, String str, n nVar) {
        String str2;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue != null) {
            String[] strArr = new String[5];
            int[] iArr = new int[4];
            String[] strArr2 = new String[4];
            strArr[0] = "";
            int i10 = 0;
            int i11 = 0;
            while (i10 < attributeValue.length()) {
                int indexOf = attributeValue.indexOf("$", i10);
                if (indexOf == -1) {
                    strArr[i11] = strArr[i11] + attributeValue.substring(i10);
                    i10 = attributeValue.length();
                } else if (indexOf != i10) {
                    strArr[i11] = strArr[i11] + attributeValue.substring(i10, indexOf);
                    i10 = indexOf;
                } else if (attributeValue.startsWith("$$", i10)) {
                    strArr[i11] = a0.a.n(new StringBuilder(), strArr[i11], "$");
                    i10 += 2;
                } else {
                    int i12 = i10 + 1;
                    int indexOf2 = attributeValue.indexOf("$", i12);
                    String substring = attributeValue.substring(i12, indexOf2);
                    if (substring.equals("RepresentationID")) {
                        iArr[i11] = 1;
                    } else {
                        int indexOf3 = substring.indexOf("%0");
                        if (indexOf3 != -1) {
                            str2 = substring.substring(indexOf3);
                            if (!str2.endsWith("d") && !str2.endsWith("x") && !str2.endsWith("X")) {
                                str2 = str2.concat("d");
                            }
                            substring = substring.substring(0, indexOf3);
                        } else {
                            str2 = "%01d";
                        }
                        substring.getClass();
                        substring.hashCode();
                        char c10 = 65535;
                        switch (substring.hashCode()) {
                            case -1950496919:
                                if (substring.equals("Number")) {
                                    c10 = 0;
                                    break;
                                }
                                break;
                            case 2606829:
                                if (substring.equals("Time")) {
                                    c10 = 1;
                                    break;
                                }
                                break;
                            case 38199441:
                                if (substring.equals("Bandwidth")) {
                                    c10 = 2;
                                    break;
                                }
                                break;
                        }
                        switch (c10) {
                            case 0:
                                iArr[i11] = 2;
                                break;
                            case 1:
                                iArr[i11] = 4;
                                break;
                            case 2:
                                iArr[i11] = 3;
                                break;
                            default:
                                throw new IllegalArgumentException("Invalid template: ".concat(attributeValue));
                        }
                        strArr2[i11] = str2;
                    }
                    i11++;
                    strArr[i11] = "";
                    i10 = indexOf2 + 1;
                }
            }
            return new n(strArr, iArr, strArr2, i11);
        }
        return nVar;
    }

    @Override // androidx.media3.exoplayer.upstream.c.a
    public final Object a(Uri uri, e2.c cVar) {
        try {
            XmlPullParser newPullParser = this.f22074a.newPullParser();
            newPullParser.setInput(cVar, null);
            if (newPullParser.next() == 2 && "MPD".equals(newPullParser.getName())) {
                return n(newPullParser, uri);
            }
            throw ParserException.b("inputStream does not contain a valid media presentation description", null);
        } catch (XmlPullParserException e10) {
            throw ParserException.b(null, e10);
        }
    }
}
