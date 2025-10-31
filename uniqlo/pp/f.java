package pp;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import mt.k;
import mt.s;
import mt.x;
import pp.g;
import pp.h;

/* compiled from: Hpack.java */
/* loaded from: classes2.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final k f27905a;

    /* renamed from: b, reason: collision with root package name */
    public static final d[] f27906b;

    /* renamed from: c, reason: collision with root package name */
    public static final Map<k, Integer> f27907c;

    /* compiled from: Hpack.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: b, reason: collision with root package name */
        public final x f27909b;

        /* renamed from: a, reason: collision with root package name */
        public final ArrayList f27908a = new ArrayList();

        /* renamed from: e, reason: collision with root package name */
        public d[] f27912e = new d[8];

        /* renamed from: f, reason: collision with root package name */
        public int f27913f = 7;

        /* renamed from: g, reason: collision with root package name */
        public int f27914g = 0;
        public int h = 0;

        /* renamed from: c, reason: collision with root package name */
        public int f27910c = 4096;

        /* renamed from: d, reason: collision with root package name */
        public int f27911d = 4096;

        public a(g.a aVar) {
            this.f27909b = s.b(aVar);
        }

        public final int a(int i10) {
            int i11;
            int i12 = 0;
            if (i10 > 0) {
                int length = this.f27912e.length;
                while (true) {
                    length--;
                    i11 = this.f27913f;
                    if (length < i11 || i10 <= 0) {
                        break;
                    }
                    int i13 = this.f27912e[length].f27904c;
                    i10 -= i13;
                    this.h -= i13;
                    this.f27914g--;
                    i12++;
                }
                d[] dVarArr = this.f27912e;
                System.arraycopy(dVarArr, i11 + 1, dVarArr, i11 + 1 + i12, this.f27914g);
                this.f27913f += i12;
            }
            return i12;
        }

        public final k b(int i10) {
            boolean z10;
            if (i10 >= 0 && i10 <= f.f27906b.length - 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return f.f27906b[i10].f27902a;
            }
            int length = this.f27913f + 1 + (i10 - f.f27906b.length);
            if (length >= 0) {
                d[] dVarArr = this.f27912e;
                if (length < dVarArr.length) {
                    return dVarArr[length].f27902a;
                }
            }
            throw new IOException("Header index too large " + (i10 + 1));
        }

        public final void c(d dVar) {
            this.f27908a.add(dVar);
            int i10 = this.f27911d;
            int i11 = dVar.f27904c;
            if (i11 > i10) {
                Arrays.fill(this.f27912e, (Object) null);
                this.f27913f = this.f27912e.length - 1;
                this.f27914g = 0;
                this.h = 0;
                return;
            }
            a((this.h + i11) - i10);
            int i12 = this.f27914g + 1;
            d[] dVarArr = this.f27912e;
            if (i12 > dVarArr.length) {
                d[] dVarArr2 = new d[dVarArr.length * 2];
                System.arraycopy(dVarArr, 0, dVarArr2, dVarArr.length, dVarArr.length);
                this.f27913f = this.f27912e.length - 1;
                this.f27912e = dVarArr2;
            }
            int i13 = this.f27913f;
            this.f27913f = i13 - 1;
            this.f27912e[i13] = dVar;
            this.f27914g++;
            this.h += i11;
        }

        public final k d() {
            boolean z10;
            int i10;
            x xVar = this.f27909b;
            int readByte = xVar.readByte() & 255;
            if ((readByte & 128) == 128) {
                z10 = true;
            } else {
                z10 = false;
            }
            int e10 = e(readByte, ModuleDescriptor.MODULE_VERSION);
            if (z10) {
                h hVar = h.f27942d;
                long j10 = e10;
                xVar.x0(j10);
                byte[] t02 = xVar.f23773b.t0(j10);
                hVar.getClass();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                h.a aVar = hVar.f27943a;
                h.a aVar2 = aVar;
                int i11 = 0;
                int i12 = 0;
                for (byte b9 : t02) {
                    i11 = (i11 << 8) | (b9 & 255);
                    i12 += 8;
                    while (i12 >= 8) {
                        int i13 = i12 - 8;
                        aVar2 = aVar2.f27944a[(i11 >>> i13) & 255];
                        if (aVar2.f27944a == null) {
                            byteArrayOutputStream.write(aVar2.f27945b);
                            i12 -= aVar2.f27946c;
                            aVar2 = aVar;
                        } else {
                            i12 = i13;
                        }
                    }
                }
                while (i12 > 0) {
                    h.a aVar3 = aVar2.f27944a[(i11 << (8 - i12)) & 255];
                    if (aVar3.f27944a != null || (i10 = aVar3.f27946c) > i12) {
                        break;
                    }
                    byteArrayOutputStream.write(aVar3.f27945b);
                    i12 -= i10;
                    aVar2 = aVar;
                }
                return k.n(byteArrayOutputStream.toByteArray());
            }
            return xVar.m(e10);
        }

        public final int e(int i10, int i11) {
            int i12 = i10 & i11;
            if (i12 < i11) {
                return i12;
            }
            int i13 = 0;
            while (true) {
                int readByte = this.f27909b.readByte() & 255;
                if ((readByte & 128) != 0) {
                    i11 += (readByte & ModuleDescriptor.MODULE_VERSION) << i13;
                    i13 += 7;
                } else {
                    return i11 + (readByte << i13);
                }
            }
        }
    }

    /* compiled from: Hpack.java */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final mt.g f27915a;

        /* renamed from: c, reason: collision with root package name */
        public int f27917c;

        /* renamed from: e, reason: collision with root package name */
        public int f27919e;

        /* renamed from: b, reason: collision with root package name */
        public d[] f27916b = new d[8];

        /* renamed from: d, reason: collision with root package name */
        public int f27918d = 7;

        public b(mt.g gVar) {
            this.f27915a = gVar;
        }

        public final void a(d dVar) {
            int i10;
            int i11 = dVar.f27904c;
            if (i11 > 4096) {
                Arrays.fill(this.f27916b, (Object) null);
                this.f27918d = this.f27916b.length - 1;
                this.f27917c = 0;
                this.f27919e = 0;
                return;
            }
            int i12 = (this.f27919e + i11) - 4096;
            if (i12 > 0) {
                int length = this.f27916b.length - 1;
                int i13 = 0;
                while (true) {
                    i10 = this.f27918d;
                    if (length < i10 || i12 <= 0) {
                        break;
                    }
                    int i14 = this.f27916b[length].f27904c;
                    i12 -= i14;
                    this.f27919e -= i14;
                    this.f27917c--;
                    i13++;
                    length--;
                }
                d[] dVarArr = this.f27916b;
                int i15 = i10 + 1;
                System.arraycopy(dVarArr, i15, dVarArr, i15 + i13, this.f27917c);
                this.f27918d += i13;
            }
            int i16 = this.f27917c + 1;
            d[] dVarArr2 = this.f27916b;
            if (i16 > dVarArr2.length) {
                d[] dVarArr3 = new d[dVarArr2.length * 2];
                System.arraycopy(dVarArr2, 0, dVarArr3, dVarArr2.length, dVarArr2.length);
                this.f27918d = this.f27916b.length - 1;
                this.f27916b = dVarArr3;
            }
            int i17 = this.f27918d;
            this.f27918d = i17 - 1;
            this.f27916b[i17] = dVar;
            this.f27917c++;
            this.f27919e += i11;
        }

        public final void b(k kVar) {
            c(kVar.i(), ModuleDescriptor.MODULE_VERSION, 0);
            this.f27915a.M0(kVar);
        }

        public final void c(int i10, int i11, int i12) {
            mt.g gVar = this.f27915a;
            if (i10 < i11) {
                gVar.N0(i10 | i12);
                return;
            }
            gVar.N0(i12 | i11);
            int i13 = i10 - i11;
            while (i13 >= 128) {
                gVar.N0(128 | (i13 & ModuleDescriptor.MODULE_VERSION));
                i13 >>>= 7;
            }
            gVar.N0(i13);
        }
    }

    static {
        k kVar = k.f23745d;
        f27905a = k.a.c(":");
        d dVar = new d(d.h, "");
        k kVar2 = d.f27899e;
        k kVar3 = d.f27900f;
        k kVar4 = d.f27901g;
        k kVar5 = d.f27898d;
        d[] dVarArr = {dVar, new d(kVar2, "GET"), new d(kVar2, "POST"), new d(kVar3, "/"), new d(kVar3, "/index.html"), new d(kVar4, "http"), new d(kVar4, "https"), new d(kVar5, "200"), new d(kVar5, "204"), new d(kVar5, "206"), new d(kVar5, "304"), new d(kVar5, "400"), new d(kVar5, "404"), new d(kVar5, "500"), new d("accept-charset", ""), new d("accept-encoding", "gzip, deflate"), new d("accept-language", ""), new d("accept-ranges", ""), new d("accept", ""), new d("access-control-allow-origin", ""), new d("age", ""), new d("allow", ""), new d("authorization", ""), new d("cache-control", ""), new d("content-disposition", ""), new d("content-encoding", ""), new d("content-language", ""), new d("content-length", ""), new d("content-location", ""), new d("content-range", ""), new d("content-type", ""), new d("cookie", ""), new d("date", ""), new d("etag", ""), new d("expect", ""), new d("expires", ""), new d("from", ""), new d("host", ""), new d("if-match", ""), new d("if-modified-since", ""), new d("if-none-match", ""), new d("if-range", ""), new d("if-unmodified-since", ""), new d("last-modified", ""), new d("link", ""), new d("location", ""), new d("max-forwards", ""), new d("proxy-authenticate", ""), new d("proxy-authorization", ""), new d("range", ""), new d("referer", ""), new d("refresh", ""), new d("retry-after", ""), new d("server", ""), new d("set-cookie", ""), new d("strict-transport-security", ""), new d("transfer-encoding", ""), new d("user-agent", ""), new d("vary", ""), new d("via", ""), new d("www-authenticate", "")};
        f27906b = dVarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        for (int i10 = 0; i10 < 61; i10++) {
            if (!linkedHashMap.containsKey(dVarArr[i10].f27902a)) {
                linkedHashMap.put(dVarArr[i10].f27902a, Integer.valueOf(i10));
            }
        }
        f27907c = Collections.unmodifiableMap(linkedHashMap);
    }

    public static void a(k kVar) {
        int i10 = kVar.i();
        for (int i11 = 0; i11 < i10; i11++) {
            byte m4 = kVar.m(i11);
            if (m4 >= 65 && m4 <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: ".concat(kVar.s()));
            }
        }
    }
}
