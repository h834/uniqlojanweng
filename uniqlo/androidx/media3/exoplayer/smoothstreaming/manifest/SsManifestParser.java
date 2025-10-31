package androidx.media3.exoplayer.smoothstreaming.manifest;

import ac.g;
import aj.t;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import androidx.media3.common.ParserException;
import androidx.media3.common.g;
import androidx.media3.common.i;
import androidx.media3.exoplayer.smoothstreaming.manifest.a;
import androidx.media3.exoplayer.upstream.c;
import d2.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.UUID;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import s3.h;
import s3.k;

/* loaded from: classes.dex */
public final class SsManifestParser implements c.a<androidx.media3.exoplayer.smoothstreaming.manifest.a> {

    /* renamed from: a, reason: collision with root package name */
    public final XmlPullParserFactory f4922a;

    /* loaded from: classes.dex */
    public static class MissingFieldException extends ParserException {
        public MissingFieldException(String str) {
            super("Missing required field: ".concat(str), null, true, 4);
        }
    }

    /* loaded from: classes.dex */
    public static class b extends a {

        /* renamed from: e, reason: collision with root package name */
        public boolean f4927e;

        /* renamed from: f, reason: collision with root package name */
        public UUID f4928f;

        /* renamed from: g, reason: collision with root package name */
        public byte[] f4929g;

        public b(a aVar, String str) {
            super(aVar, str, "Protection");
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.manifest.SsManifestParser.a
        public final Object b() {
            UUID uuid = this.f4928f;
            byte[] a10 = h.a(uuid, null, this.f4929g);
            byte[] bArr = this.f4929g;
            k[] kVarArr = new k[1];
            StringBuilder sb2 = new StringBuilder();
            for (int i10 = 0; i10 < bArr.length; i10 += 2) {
                sb2.append((char) bArr[i10]);
            }
            String sb3 = sb2.toString();
            byte[] decode = Base64.decode(sb3.substring(sb3.indexOf("<KID>") + 5, sb3.indexOf("</KID>")), 0);
            byte b9 = decode[0];
            decode[0] = decode[3];
            decode[3] = b9;
            byte b10 = decode[1];
            decode[1] = decode[2];
            decode[2] = b10;
            byte b11 = decode[4];
            decode[4] = decode[5];
            decode[5] = b11;
            byte b12 = decode[6];
            decode[6] = decode[7];
            decode[7] = b12;
            kVarArr[0] = new k(true, null, 8, decode, 0, 0, null);
            return new a.C0050a(uuid, a10, kVarArr);
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.manifest.SsManifestParser.a
        public final boolean d(String str) {
            return "ProtectionHeader".equals(str);
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.manifest.SsManifestParser.a
        public final void f(XmlPullParser xmlPullParser) {
            if ("ProtectionHeader".equals(xmlPullParser.getName())) {
                this.f4927e = false;
            }
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.manifest.SsManifestParser.a
        public final void j(XmlPullParser xmlPullParser) {
            if ("ProtectionHeader".equals(xmlPullParser.getName())) {
                this.f4927e = true;
                String attributeValue = xmlPullParser.getAttributeValue(null, "SystemID");
                if (attributeValue.charAt(0) == '{' && attributeValue.charAt(attributeValue.length() - 1) == '}') {
                    attributeValue = attributeValue.substring(1, attributeValue.length() - 1);
                }
                this.f4928f = UUID.fromString(attributeValue);
            }
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.manifest.SsManifestParser.a
        public final void k(XmlPullParser xmlPullParser) {
            if (this.f4927e) {
                this.f4929g = Base64.decode(xmlPullParser.getText(), 0);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class c extends a {

        /* renamed from: e, reason: collision with root package name */
        public i f4930e;

        public c(a aVar, String str) {
            super(aVar, str, "QualityLevel");
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0053  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x00c2  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x00c6  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0082 A[LOOP:2: B:18:0x0066->B:24:0x0082, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0086 A[EDGE_INSN: B:25:0x0086->B:26:0x0086 BREAK  A[LOOP:2: B:18:0x0066->B:24:0x0082], SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static ArrayList m(String str) {
            boolean z10;
            byte[][] bArr;
            int i10;
            boolean z11;
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                int i11 = y.f11361a;
                int length = str.length() / 2;
                byte[] bArr2 = new byte[length];
                for (int i12 = 0; i12 < length; i12++) {
                    int i13 = i12 * 2;
                    bArr2[i12] = (byte) (Character.digit(str.charAt(i13 + 1), 16) + (Character.digit(str.charAt(i13), 16) << 4));
                }
                int i14 = length + 0;
                byte[] bArr3 = t.f1117c;
                if (i14 > 4) {
                    for (int i15 = 0; i15 < 4; i15++) {
                        if (bArr2[0 + i15] == bArr3[i15]) {
                        }
                    }
                    z10 = true;
                    if (z10) {
                        bArr = null;
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        int i16 = 0;
                        do {
                            arrayList2.add(Integer.valueOf(i16));
                            i16 += 4;
                            int i17 = length - 4;
                            while (true) {
                                if (i16 <= i17) {
                                    if (length - i16 > 4) {
                                        for (int i18 = 0; i18 < 4; i18++) {
                                            if (bArr2[i16 + i18] == bArr3[i18]) {
                                            }
                                        }
                                        z11 = true;
                                        if (!z11) {
                                            break;
                                        }
                                        i16++;
                                    }
                                    z11 = false;
                                    if (!z11) {
                                    }
                                } else {
                                    i16 = -1;
                                    break;
                                }
                            }
                        } while (i16 != -1);
                        byte[][] bArr4 = new byte[arrayList2.size()];
                        for (int i19 = 0; i19 < arrayList2.size(); i19++) {
                            int intValue = ((Integer) arrayList2.get(i19)).intValue();
                            if (i19 < arrayList2.size() - 1) {
                                i10 = ((Integer) arrayList2.get(i19 + 1)).intValue();
                            } else {
                                i10 = length;
                            }
                            int i20 = i10 - intValue;
                            byte[] bArr5 = new byte[i20];
                            System.arraycopy(bArr2, intValue, bArr5, 0, i20);
                            bArr4[i19] = bArr5;
                        }
                        bArr = bArr4;
                    }
                    if (bArr != null) {
                        arrayList.add(bArr2);
                    } else {
                        Collections.addAll(arrayList, bArr);
                    }
                }
                z10 = false;
                if (z10) {
                }
                if (bArr != null) {
                }
            }
            return arrayList;
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.manifest.SsManifestParser.a
        public final Object b() {
            return this.f4930e;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v9, types: [java.util.List] */
        @Override // androidx.media3.exoplayer.smoothstreaming.manifest.SsManifestParser.a
        public final void j(XmlPullParser xmlPullParser) {
            String str;
            i.a aVar = new i.a();
            String attributeValue = xmlPullParser.getAttributeValue(null, "FourCC");
            if (attributeValue != null) {
                if (!attributeValue.equalsIgnoreCase("H264") && !attributeValue.equalsIgnoreCase("X264") && !attributeValue.equalsIgnoreCase("AVC1") && !attributeValue.equalsIgnoreCase("DAVC")) {
                    if (attributeValue.equalsIgnoreCase("AAC") || attributeValue.equalsIgnoreCase("AACL") || attributeValue.equalsIgnoreCase("AACH") || attributeValue.equalsIgnoreCase("AACP")) {
                        str = "audio/mp4a-latm";
                    } else if (!attributeValue.equalsIgnoreCase("TTML") && !attributeValue.equalsIgnoreCase("DFXP")) {
                        if (!attributeValue.equalsIgnoreCase("ac-3") && !attributeValue.equalsIgnoreCase("dac3")) {
                            if (!attributeValue.equalsIgnoreCase("ec-3") && !attributeValue.equalsIgnoreCase("dec3")) {
                                if (attributeValue.equalsIgnoreCase("dtsc")) {
                                    str = "audio/vnd.dts";
                                } else if (!attributeValue.equalsIgnoreCase("dtsh") && !attributeValue.equalsIgnoreCase("dtsl")) {
                                    if (attributeValue.equalsIgnoreCase("dtse")) {
                                        str = "audio/vnd.dts.hd;profile=lbr";
                                    } else if (attributeValue.equalsIgnoreCase("opus")) {
                                        str = "audio/opus";
                                    } else {
                                        str = null;
                                    }
                                } else {
                                    str = "audio/vnd.dts.hd";
                                }
                            } else {
                                str = "audio/eac3";
                            }
                        } else {
                            str = "audio/ac3";
                        }
                    } else {
                        str = "application/ttml+xml";
                    }
                } else {
                    str = "video/avc";
                }
                int intValue = ((Integer) c("Type")).intValue();
                if (intValue == 2) {
                    ArrayList m4 = m(xmlPullParser.getAttributeValue(null, "CodecPrivateData"));
                    aVar.f3987j = "video/mp4";
                    aVar.f3993p = a.i(xmlPullParser, "MaxWidth");
                    aVar.f3994q = a.i(xmlPullParser, "MaxHeight");
                    aVar.f3990m = m4;
                } else {
                    int i10 = 0;
                    if (intValue == 1) {
                        if (str == null) {
                            str = "audio/mp4a-latm";
                        }
                        int i11 = a.i(xmlPullParser, "Channels");
                        int i12 = a.i(xmlPullParser, "SamplingRate");
                        ArrayList m7 = m(xmlPullParser.getAttributeValue(null, "CodecPrivateData"));
                        boolean isEmpty = m7.isEmpty();
                        ArrayList arrayList = m7;
                        if (isEmpty) {
                            arrayList = m7;
                            if ("audio/mp4a-latm".equals(str)) {
                                int i13 = -1;
                                for (int i14 = 0; i14 < 13; i14++) {
                                    if (i12 == b3.a.f6385a[i14]) {
                                        i13 = i14;
                                    }
                                }
                                int i15 = -1;
                                while (i10 < 16) {
                                    if (i11 == b3.a.f6386b[i10]) {
                                        i15 = i10;
                                    }
                                    i10++;
                                }
                                if (i12 != -1 && i15 != -1) {
                                    arrayList = Collections.singletonList(b3.a.a(2, i13, i15));
                                } else {
                                    throw new IllegalArgumentException(a0.a.j("Invalid sample rate or number of channels: ", i12, ", ", i11));
                                }
                            }
                        }
                        aVar.f3987j = "audio/mp4";
                        aVar.f4000x = i11;
                        aVar.f4001y = i12;
                        aVar.f3990m = arrayList;
                    } else if (intValue == 3) {
                        String str2 = (String) c("Subtype");
                        if (str2 != null) {
                            if (!str2.equals("CAPT")) {
                                if (str2.equals("DESC")) {
                                    i10 = 1024;
                                }
                            } else {
                                i10 = 64;
                            }
                        }
                        aVar.f3987j = "application/mp4";
                        aVar.f3983e = i10;
                    } else {
                        aVar.f3987j = "application/mp4";
                    }
                }
                aVar.f3979a = xmlPullParser.getAttributeValue(null, "Index");
                aVar.f3980b = (String) c("Name");
                aVar.f3988k = str;
                aVar.f3984f = a.i(xmlPullParser, "Bitrate");
                aVar.f3981c = (String) c("Language");
                this.f4930e = new i(aVar);
                return;
            }
            throw new MissingFieldException("FourCC");
        }
    }

    /* loaded from: classes.dex */
    public static class d extends a {

        /* renamed from: e, reason: collision with root package name */
        public final LinkedList f4931e;

        /* renamed from: f, reason: collision with root package name */
        public int f4932f;

        /* renamed from: g, reason: collision with root package name */
        public int f4933g;
        public long h;

        /* renamed from: i, reason: collision with root package name */
        public long f4934i;

        /* renamed from: j, reason: collision with root package name */
        public long f4935j;

        /* renamed from: k, reason: collision with root package name */
        public int f4936k;

        /* renamed from: l, reason: collision with root package name */
        public boolean f4937l;

        /* renamed from: m, reason: collision with root package name */
        public a.C0050a f4938m;

        public d(String str) {
            super(null, str, "SmoothStreamingMedia");
            this.f4936k = -1;
            this.f4938m = null;
            this.f4931e = new LinkedList();
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.manifest.SsManifestParser.a
        public final void a(Object obj) {
            boolean z10;
            if (obj instanceof a.b) {
                this.f4931e.add((a.b) obj);
                return;
            }
            if (obj instanceof a.C0050a) {
                if (this.f4938m == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                g.i(z10);
                this.f4938m = (a.C0050a) obj;
            }
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.manifest.SsManifestParser.a
        public final Object b() {
            boolean z10;
            a.C0050a c0050a;
            long Q;
            long Q2;
            LinkedList linkedList = this.f4931e;
            int size = linkedList.size();
            a.b[] bVarArr = new a.b[size];
            linkedList.toArray(bVarArr);
            a.C0050a c0050a2 = this.f4938m;
            if (c0050a2 != null) {
                androidx.media3.common.g gVar = new androidx.media3.common.g(new g.b(c0050a2.f4959a, null, "video/mp4", c0050a2.f4960b));
                for (int i10 = 0; i10 < size; i10++) {
                    a.b bVar = bVarArr[i10];
                    int i11 = bVar.f4962a;
                    if (i11 == 2 || i11 == 1) {
                        int i12 = 0;
                        while (true) {
                            i[] iVarArr = bVar.f4970j;
                            if (i12 < iVarArr.length) {
                                i iVar = iVarArr[i12];
                                iVar.getClass();
                                i.a aVar = new i.a(iVar);
                                aVar.f3991n = gVar;
                                iVarArr[i12] = new i(aVar);
                                i12++;
                            }
                        }
                    }
                }
            }
            int i13 = this.f4932f;
            int i14 = this.f4933g;
            long j10 = this.h;
            long j11 = this.f4934i;
            long j12 = this.f4935j;
            int i15 = this.f4936k;
            boolean z11 = this.f4937l;
            a.C0050a c0050a3 = this.f4938m;
            if (j11 == 0) {
                z10 = z11;
                c0050a = c0050a3;
                Q = -9223372036854775807L;
            } else {
                z10 = z11;
                c0050a = c0050a3;
                Q = y.Q(j11, 1000000L, j10);
            }
            if (j12 == 0) {
                Q2 = -9223372036854775807L;
            } else {
                Q2 = y.Q(j12, 1000000L, j10);
            }
            return new androidx.media3.exoplayer.smoothstreaming.manifest.a(i13, i14, Q, Q2, i15, z10, c0050a, bVarArr);
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.manifest.SsManifestParser.a
        public final void j(XmlPullParser xmlPullParser) {
            boolean z10;
            this.f4932f = a.i(xmlPullParser, "MajorVersion");
            this.f4933g = a.i(xmlPullParser, "MinorVersion");
            this.h = a.h(xmlPullParser, "TimeScale", 10000000L);
            String attributeValue = xmlPullParser.getAttributeValue(null, "Duration");
            if (attributeValue != null) {
                try {
                    this.f4934i = Long.parseLong(attributeValue);
                    this.f4935j = a.h(xmlPullParser, "DVRWindowLength", 0L);
                    this.f4936k = a.g(xmlPullParser, "LookaheadCount");
                    String attributeValue2 = xmlPullParser.getAttributeValue(null, "IsLive");
                    if (attributeValue2 != null) {
                        z10 = Boolean.parseBoolean(attributeValue2);
                    } else {
                        z10 = false;
                    }
                    this.f4937l = z10;
                    l(Long.valueOf(this.h), "TimeScale");
                    return;
                } catch (NumberFormatException e10) {
                    throw ParserException.b(null, e10);
                }
            }
            throw new MissingFieldException("Duration");
        }
    }

    /* loaded from: classes.dex */
    public static class e extends a {

        /* renamed from: e, reason: collision with root package name */
        public final String f4939e;

        /* renamed from: f, reason: collision with root package name */
        public final LinkedList f4940f;

        /* renamed from: g, reason: collision with root package name */
        public int f4941g;
        public String h;

        /* renamed from: i, reason: collision with root package name */
        public long f4942i;

        /* renamed from: j, reason: collision with root package name */
        public String f4943j;

        /* renamed from: k, reason: collision with root package name */
        public String f4944k;

        /* renamed from: l, reason: collision with root package name */
        public int f4945l;

        /* renamed from: m, reason: collision with root package name */
        public int f4946m;

        /* renamed from: n, reason: collision with root package name */
        public int f4947n;

        /* renamed from: o, reason: collision with root package name */
        public int f4948o;

        /* renamed from: p, reason: collision with root package name */
        public String f4949p;

        /* renamed from: q, reason: collision with root package name */
        public ArrayList<Long> f4950q;

        /* renamed from: r, reason: collision with root package name */
        public long f4951r;

        public e(a aVar, String str) {
            super(aVar, str, "StreamIndex");
            this.f4939e = str;
            this.f4940f = new LinkedList();
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.manifest.SsManifestParser.a
        public final void a(Object obj) {
            if (obj instanceof i) {
                this.f4940f.add((i) obj);
            }
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.manifest.SsManifestParser.a
        public final Object b() {
            String str;
            String str2;
            String str3;
            LinkedList linkedList = this.f4940f;
            i[] iVarArr = new i[linkedList.size()];
            linkedList.toArray(iVarArr);
            String str4 = this.f4939e;
            String str5 = this.f4944k;
            int i10 = this.f4941g;
            String str6 = this.h;
            long j10 = this.f4942i;
            String str7 = this.f4943j;
            int i11 = this.f4945l;
            int i12 = this.f4946m;
            int i13 = this.f4947n;
            int i14 = this.f4948o;
            String str8 = this.f4949p;
            ArrayList<Long> arrayList = this.f4950q;
            long j11 = this.f4951r;
            int i15 = y.f11361a;
            int size = arrayList.size();
            long[] jArr = new long[size];
            if (j10 >= 1000000 && j10 % 1000000 == 0) {
                long j12 = j10 / 1000000;
                str = str7;
                for (int i16 = 0; i16 < size; i16++) {
                    jArr[i16] = arrayList.get(i16).longValue() / j12;
                }
            } else {
                str = str7;
                if (j10 < 1000000 && 1000000 % j10 == 0) {
                    long j13 = 1000000 / j10;
                    for (int i17 = 0; i17 < size; i17++) {
                        jArr[i17] = arrayList.get(i17).longValue() * j13;
                    }
                } else {
                    str2 = str6;
                    str3 = str8;
                    double d5 = 1000000 / j10;
                    int i18 = 0;
                    while (i18 < size) {
                        jArr[i18] = (long) (arrayList.get(i18).longValue() * d5);
                        i18++;
                        arrayList = arrayList;
                    }
                    return new a.b(str4, str5, i10, str2, j10, str, i11, i12, i13, i14, str3, iVarArr, arrayList, jArr, y.Q(j11, 1000000L, j10));
                }
            }
            str2 = str6;
            str3 = str8;
            return new a.b(str4, str5, i10, str2, j10, str, i11, i12, i13, i14, str3, iVarArr, arrayList, jArr, y.Q(j11, 1000000L, j10));
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.manifest.SsManifestParser.a
        public final boolean d(String str) {
            return "c".equals(str);
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.manifest.SsManifestParser.a
        public final void j(XmlPullParser xmlPullParser) {
            int i10 = 1;
            if ("c".equals(xmlPullParser.getName())) {
                int size = this.f4950q.size();
                long h = a.h(xmlPullParser, "t", -9223372036854775807L);
                if (h == -9223372036854775807L) {
                    if (size == 0) {
                        h = 0;
                    } else if (this.f4951r != -1) {
                        h = this.f4951r + this.f4950q.get(size - 1).longValue();
                    } else {
                        throw ParserException.b("Unable to infer start time", null);
                    }
                }
                this.f4950q.add(Long.valueOf(h));
                this.f4951r = a.h(xmlPullParser, "d", -9223372036854775807L);
                long h10 = a.h(xmlPullParser, "r", 1L);
                if (h10 > 1 && this.f4951r == -9223372036854775807L) {
                    throw ParserException.b("Repeated chunk with unspecified duration", null);
                }
                while (true) {
                    long j10 = i10;
                    if (j10 < h10) {
                        this.f4950q.add(Long.valueOf((this.f4951r * j10) + h));
                        i10++;
                    } else {
                        return;
                    }
                }
            } else {
                String attributeValue = xmlPullParser.getAttributeValue(null, "Type");
                if (attributeValue != null) {
                    if (!"audio".equalsIgnoreCase(attributeValue)) {
                        if ("video".equalsIgnoreCase(attributeValue)) {
                            i10 = 2;
                        } else if ("text".equalsIgnoreCase(attributeValue)) {
                            i10 = 3;
                        } else {
                            throw ParserException.b("Invalid key value[" + attributeValue + "]", null);
                        }
                    }
                    this.f4941g = i10;
                    l(Integer.valueOf(i10), "Type");
                    if (this.f4941g == 3) {
                        String attributeValue2 = xmlPullParser.getAttributeValue(null, "Subtype");
                        if (attributeValue2 != null) {
                            this.h = attributeValue2;
                        } else {
                            throw new MissingFieldException("Subtype");
                        }
                    } else {
                        this.h = xmlPullParser.getAttributeValue(null, "Subtype");
                    }
                    l(this.h, "Subtype");
                    String attributeValue3 = xmlPullParser.getAttributeValue(null, "Name");
                    this.f4943j = attributeValue3;
                    l(attributeValue3, "Name");
                    String attributeValue4 = xmlPullParser.getAttributeValue(null, "Url");
                    if (attributeValue4 != null) {
                        this.f4944k = attributeValue4;
                        this.f4945l = a.g(xmlPullParser, "MaxWidth");
                        this.f4946m = a.g(xmlPullParser, "MaxHeight");
                        this.f4947n = a.g(xmlPullParser, "DisplayWidth");
                        this.f4948o = a.g(xmlPullParser, "DisplayHeight");
                        String attributeValue5 = xmlPullParser.getAttributeValue(null, "Language");
                        this.f4949p = attributeValue5;
                        l(attributeValue5, "Language");
                        long g4 = a.g(xmlPullParser, "TimeScale");
                        this.f4942i = g4;
                        if (g4 == -1) {
                            this.f4942i = ((Long) c("TimeScale")).longValue();
                        }
                        this.f4950q = new ArrayList<>();
                        return;
                    }
                    throw new MissingFieldException("Url");
                }
                throw new MissingFieldException("Type");
            }
        }
    }

    public SsManifestParser() {
        try {
            this.f4922a = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e10) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e10);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.c.a
    public final Object a(Uri uri, e2.c cVar) {
        try {
            XmlPullParser newPullParser = this.f4922a.newPullParser();
            newPullParser.setInput(cVar, null);
            return (androidx.media3.exoplayer.smoothstreaming.manifest.a) new d(uri.toString()).e(newPullParser);
        } catch (XmlPullParserException e10) {
            throw ParserException.b(null, e10);
        }
    }

    /* loaded from: classes.dex */
    public static abstract class a {

        /* renamed from: a, reason: collision with root package name */
        public final String f4923a;

        /* renamed from: b, reason: collision with root package name */
        public final String f4924b;

        /* renamed from: c, reason: collision with root package name */
        public final a f4925c;

        /* renamed from: d, reason: collision with root package name */
        public final LinkedList f4926d = new LinkedList();

        public a(a aVar, String str, String str2) {
            this.f4925c = aVar;
            this.f4923a = str;
            this.f4924b = str2;
        }

        public static int g(XmlPullParser xmlPullParser, String str) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                try {
                    return Integer.parseInt(attributeValue);
                } catch (NumberFormatException e10) {
                    throw ParserException.b(null, e10);
                }
            }
            return -1;
        }

        public static long h(XmlPullParser xmlPullParser, String str, long j10) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                try {
                    return Long.parseLong(attributeValue);
                } catch (NumberFormatException e10) {
                    throw ParserException.b(null, e10);
                }
            }
            return j10;
        }

        public static int i(XmlPullParser xmlPullParser, String str) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                try {
                    return Integer.parseInt(attributeValue);
                } catch (NumberFormatException e10) {
                    throw ParserException.b(null, e10);
                }
            }
            throw new MissingFieldException(str);
        }

        public abstract Object b();

        public final Object c(String str) {
            int i10 = 0;
            while (true) {
                LinkedList linkedList = this.f4926d;
                if (i10 < linkedList.size()) {
                    Pair pair = (Pair) linkedList.get(i10);
                    if (((String) pair.first).equals(str)) {
                        return pair.second;
                    }
                    i10++;
                } else {
                    a aVar = this.f4925c;
                    if (aVar == null) {
                        return null;
                    }
                    return aVar.c(str);
                }
            }
        }

        public boolean d(String str) {
            return false;
        }

        public final Object e(XmlPullParser xmlPullParser) {
            boolean z10 = false;
            int i10 = 0;
            while (true) {
                int eventType = xmlPullParser.getEventType();
                a aVar = null;
                if (eventType == 1) {
                    return null;
                }
                if (eventType != 2) {
                    if (eventType != 3) {
                        if (eventType == 4 && z10 && i10 == 0) {
                            k(xmlPullParser);
                        }
                    } else if (!z10) {
                        continue;
                    } else if (i10 > 0) {
                        i10--;
                    } else {
                        String name = xmlPullParser.getName();
                        f(xmlPullParser);
                        if (!d(name)) {
                            return b();
                        }
                    }
                } else {
                    String name2 = xmlPullParser.getName();
                    if (this.f4924b.equals(name2)) {
                        j(xmlPullParser);
                        z10 = true;
                    } else if (z10) {
                        if (i10 > 0) {
                            i10++;
                        } else if (d(name2)) {
                            j(xmlPullParser);
                        } else {
                            boolean equals = "QualityLevel".equals(name2);
                            String str = this.f4923a;
                            if (equals) {
                                aVar = new c(this, str);
                            } else if ("Protection".equals(name2)) {
                                aVar = new b(this, str);
                            } else if ("StreamIndex".equals(name2)) {
                                aVar = new e(this, str);
                            }
                            if (aVar == null) {
                                i10 = 1;
                            } else {
                                a(aVar.e(xmlPullParser));
                            }
                        }
                    }
                }
                xmlPullParser.next();
            }
        }

        public abstract void j(XmlPullParser xmlPullParser);

        public final void l(Object obj, String str) {
            this.f4926d.add(Pair.create(str, obj));
        }

        public void a(Object obj) {
        }

        public void f(XmlPullParser xmlPullParser) {
        }

        public void k(XmlPullParser xmlPullParser) {
        }
    }
}
