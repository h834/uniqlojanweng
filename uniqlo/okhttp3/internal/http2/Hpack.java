package okhttp3.internal.http2;

import com.google.android.gms.common.api.a;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mt.g;
import mt.k;
import mt.s;
import mt.x;
import okhttp3.internal.Util;
import okhttp3.internal.http2.Http2Reader;
import okhttp3.internal.http2.Huffman;
import org.jetbrains.annotations.NotNull;

/* compiled from: Hpack.kt */
@Metadata
/* loaded from: classes2.dex */
public final class Hpack {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Hpack f26409a = new Hpack();

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Header[] f26410b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final Map<k, Integer> f26411c;

    /* compiled from: Hpack.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Reader {

        /* renamed from: a, reason: collision with root package name */
        public final int f26412a;

        /* renamed from: b, reason: collision with root package name */
        public int f26413b;

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public final ArrayList f26414c;

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final x f26415d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public Header[] f26416e;

        /* renamed from: f, reason: collision with root package name */
        public int f26417f;

        /* renamed from: g, reason: collision with root package name */
        public int f26418g;
        public int h;

        public Reader(Http2Reader.ContinuationSource source) {
            Intrinsics.checkNotNullParameter(source, "source");
            this.f26412a = 4096;
            this.f26413b = 4096;
            this.f26414c = new ArrayList();
            this.f26415d = s.b(source);
            this.f26416e = new Header[8];
            this.f26417f = 7;
        }

        public final int a(int i10) {
            int i11;
            int i12 = 0;
            if (i10 > 0) {
                int length = this.f26416e.length;
                while (true) {
                    length--;
                    i11 = this.f26417f;
                    if (length < i11 || i10 <= 0) {
                        break;
                    }
                    Header header = this.f26416e[length];
                    Intrinsics.c(header);
                    int i13 = header.f26408c;
                    i10 -= i13;
                    this.h -= i13;
                    this.f26418g--;
                    i12++;
                }
                Header[] headerArr = this.f26416e;
                System.arraycopy(headerArr, i11 + 1, headerArr, i11 + 1 + i12, this.f26418g);
                this.f26417f += i12;
            }
            return i12;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x001f  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final k b(int i10) {
            boolean z10;
            if (i10 >= 0) {
                Hpack.f26409a.getClass();
                if (i10 <= Hpack.f26410b.length - 1) {
                    z10 = true;
                    if (!z10) {
                        Hpack.f26409a.getClass();
                        return Hpack.f26410b[i10].f26406a;
                    }
                    Hpack.f26409a.getClass();
                    int length = this.f26417f + 1 + (i10 - Hpack.f26410b.length);
                    if (length >= 0) {
                        Header[] headerArr = this.f26416e;
                        if (length < headerArr.length) {
                            Header header = headerArr[length];
                            Intrinsics.c(header);
                            return header.f26406a;
                        }
                    }
                    throw new IOException(Intrinsics.i(Integer.valueOf(i10 + 1), "Header index too large "));
                }
            }
            z10 = false;
            if (!z10) {
            }
        }

        public final void c(Header header) {
            this.f26414c.add(header);
            int i10 = this.f26413b;
            int i11 = header.f26408c;
            if (i11 > i10) {
                zr.k.f(this.f26416e, null);
                this.f26417f = this.f26416e.length - 1;
                this.f26418g = 0;
                this.h = 0;
                return;
            }
            a((this.h + i11) - i10);
            int i12 = this.f26418g + 1;
            Header[] headerArr = this.f26416e;
            if (i12 > headerArr.length) {
                Header[] headerArr2 = new Header[headerArr.length * 2];
                System.arraycopy(headerArr, 0, headerArr2, headerArr.length, headerArr.length);
                this.f26417f = this.f26416e.length - 1;
                this.f26416e = headerArr2;
            }
            int i13 = this.f26417f;
            this.f26417f = i13 - 1;
            this.f26416e[i13] = header;
            this.f26418g++;
            this.h += i11;
        }

        @NotNull
        public final k d() {
            boolean z10;
            int i10;
            x source = this.f26415d;
            byte readByte = source.readByte();
            byte[] bArr = Util.f26162a;
            int i11 = readByte & 255;
            int i12 = 0;
            if ((i11 & 128) == 128) {
                z10 = true;
            } else {
                z10 = false;
            }
            long e10 = e(i11, ModuleDescriptor.MODULE_VERSION);
            if (z10) {
                g sink = new g();
                Huffman.f26542a.getClass();
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(sink, "sink");
                Huffman.Node node = Huffman.f26545d;
                long j10 = 0;
                Huffman.Node node2 = node;
                int i13 = 0;
                while (j10 < e10) {
                    j10++;
                    byte readByte2 = source.readByte();
                    byte[] bArr2 = Util.f26162a;
                    i12 = (i12 << 8) | (readByte2 & 255);
                    i13 += 8;
                    while (i13 >= 8) {
                        int i14 = i13 - 8;
                        Huffman.Node[] nodeArr = node2.f26546a;
                        Intrinsics.c(nodeArr);
                        node2 = nodeArr[(i12 >>> i14) & 255];
                        Intrinsics.c(node2);
                        if (node2.f26546a == null) {
                            sink.N0(node2.f26547b);
                            i13 -= node2.f26548c;
                            node2 = node;
                        } else {
                            i13 = i14;
                        }
                    }
                }
                while (i13 > 0) {
                    Huffman.Node[] nodeArr2 = node2.f26546a;
                    Intrinsics.c(nodeArr2);
                    Huffman.Node node3 = nodeArr2[(i12 << (8 - i13)) & 255];
                    Intrinsics.c(node3);
                    if (node3.f26546a != null || (i10 = node3.f26548c) > i13) {
                        break;
                    }
                    sink.N0(node3.f26547b);
                    i13 -= i10;
                    node2 = node;
                }
                return sink.a0();
            }
            return source.m(e10);
        }

        public final int e(int i10, int i11) {
            int i12 = i10 & i11;
            if (i12 < i11) {
                return i12;
            }
            int i13 = 0;
            while (true) {
                byte readByte = this.f26415d.readByte();
                byte[] bArr = Util.f26162a;
                int i14 = readByte & 255;
                if ((i14 & 128) != 0) {
                    i11 += (i14 & ModuleDescriptor.MODULE_VERSION) << i13;
                    i13 += 7;
                } else {
                    return i11 + (i14 << i13);
                }
            }
        }
    }

    /* compiled from: Hpack.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Writer {

        /* renamed from: a, reason: collision with root package name */
        public final boolean f26419a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final g f26420b;

        /* renamed from: c, reason: collision with root package name */
        public int f26421c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f26422d;

        /* renamed from: e, reason: collision with root package name */
        public int f26423e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public Header[] f26424f;

        /* renamed from: g, reason: collision with root package name */
        public int f26425g;
        public int h;

        /* renamed from: i, reason: collision with root package name */
        public int f26426i;

        public Writer(g out) {
            Intrinsics.checkNotNullParameter(out, "out");
            this.f26419a = true;
            this.f26420b = out;
            this.f26421c = a.e.API_PRIORITY_OTHER;
            this.f26423e = 4096;
            this.f26424f = new Header[8];
            this.f26425g = 7;
        }

        public final void a(int i10) {
            int i11;
            if (i10 > 0) {
                int length = this.f26424f.length - 1;
                int i12 = 0;
                while (true) {
                    i11 = this.f26425g;
                    if (length < i11 || i10 <= 0) {
                        break;
                    }
                    Header header = this.f26424f[length];
                    Intrinsics.c(header);
                    i10 -= header.f26408c;
                    int i13 = this.f26426i;
                    Header header2 = this.f26424f[length];
                    Intrinsics.c(header2);
                    this.f26426i = i13 - header2.f26408c;
                    this.h--;
                    i12++;
                    length--;
                }
                Header[] headerArr = this.f26424f;
                int i14 = i11 + 1;
                System.arraycopy(headerArr, i14, headerArr, i14 + i12, this.h);
                Header[] headerArr2 = this.f26424f;
                int i15 = this.f26425g + 1;
                Arrays.fill(headerArr2, i15, i15 + i12, (Object) null);
                this.f26425g += i12;
            }
        }

        public final void b(Header header) {
            int i10 = this.f26423e;
            int i11 = header.f26408c;
            if (i11 > i10) {
                zr.k.f(this.f26424f, null);
                this.f26425g = this.f26424f.length - 1;
                this.h = 0;
                this.f26426i = 0;
                return;
            }
            a((this.f26426i + i11) - i10);
            int i12 = this.h + 1;
            Header[] headerArr = this.f26424f;
            if (i12 > headerArr.length) {
                Header[] headerArr2 = new Header[headerArr.length * 2];
                System.arraycopy(headerArr, 0, headerArr2, headerArr.length, headerArr.length);
                this.f26425g = this.f26424f.length - 1;
                this.f26424f = headerArr2;
            }
            int i13 = this.f26425g;
            this.f26425g = i13 - 1;
            this.f26424f[i13] = header;
            this.h++;
            this.f26426i += i11;
        }

        public final void c(@NotNull k source) {
            Intrinsics.checkNotNullParameter(source, "data");
            boolean z10 = this.f26419a;
            g gVar = this.f26420b;
            int i10 = 0;
            if (z10) {
                Huffman.f26542a.getClass();
                Intrinsics.checkNotNullParameter(source, "bytes");
                int i11 = source.i();
                int i12 = 0;
                long j10 = 0;
                while (i12 < i11) {
                    int i13 = i12 + 1;
                    byte m4 = source.m(i12);
                    byte[] bArr = Util.f26162a;
                    j10 += Huffman.f26544c[m4 & 255];
                    i12 = i13;
                }
                if (((int) ((j10 + 7) >> 3)) < source.i()) {
                    g sink = new g();
                    Huffman.f26542a.getClass();
                    Intrinsics.checkNotNullParameter(source, "source");
                    Intrinsics.checkNotNullParameter(sink, "sink");
                    int i14 = source.i();
                    long j11 = 0;
                    int i15 = 0;
                    while (i10 < i14) {
                        int i16 = i10 + 1;
                        byte m7 = source.m(i10);
                        byte[] bArr2 = Util.f26162a;
                        int i17 = m7 & 255;
                        int i18 = Huffman.f26543b[i17];
                        byte b9 = Huffman.f26544c[i17];
                        j11 = (j11 << b9) | i18;
                        i15 += b9;
                        while (i15 >= 8) {
                            i15 -= 8;
                            sink.N0((int) (j11 >> i15));
                        }
                        i10 = i16;
                    }
                    if (i15 > 0) {
                        sink.N0((int) ((255 >>> i15) | (j11 << (8 - i15))));
                    }
                    k a02 = sink.a0();
                    e(a02.i(), ModuleDescriptor.MODULE_VERSION, 128);
                    gVar.M0(a02);
                    return;
                }
            }
            e(source.i(), ModuleDescriptor.MODULE_VERSION, 0);
            gVar.M0(source);
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0082  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00c9  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00d1  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void d(@NotNull ArrayList headerBlock) {
            int i10;
            int i11;
            boolean z10;
            Intrinsics.checkNotNullParameter(headerBlock, "headerBlock");
            if (this.f26422d) {
                int i12 = this.f26421c;
                if (i12 < this.f26423e) {
                    e(i12, 31, 32);
                }
                this.f26422d = false;
                this.f26421c = a.e.API_PRIORITY_OTHER;
                e(this.f26423e, 31, 32);
            }
            int size = headerBlock.size();
            int i13 = 0;
            while (i13 < size) {
                int i14 = i13 + 1;
                Header header = (Header) headerBlock.get(i13);
                k q10 = header.f26406a.q();
                Hpack.f26409a.getClass();
                Integer num = Hpack.f26411c.get(q10);
                k kVar = header.f26407b;
                if (num != null) {
                    i10 = num.intValue() + 1;
                    if (2 <= i10 && i10 < 8) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        Header[] headerArr = Hpack.f26410b;
                        if (!Intrinsics.a(headerArr[i10 - 1].f26407b, kVar)) {
                            if (Intrinsics.a(headerArr[i10].f26407b, kVar)) {
                                i11 = i10;
                                i10++;
                                if (i10 == -1) {
                                    int i15 = this.f26425g + 1;
                                    int length = this.f26424f.length;
                                    while (true) {
                                        if (i15 >= length) {
                                            break;
                                        }
                                        int i16 = i15 + 1;
                                        Header header2 = this.f26424f[i15];
                                        Intrinsics.c(header2);
                                        if (Intrinsics.a(header2.f26406a, q10)) {
                                            Header header3 = this.f26424f[i15];
                                            Intrinsics.c(header3);
                                            if (Intrinsics.a(header3.f26407b, kVar)) {
                                                int i17 = i15 - this.f26425g;
                                                Hpack.f26409a.getClass();
                                                i10 = Hpack.f26410b.length + i17;
                                                break;
                                            } else if (i11 == -1) {
                                                int i18 = i15 - this.f26425g;
                                                Hpack.f26409a.getClass();
                                                i11 = Hpack.f26410b.length + i18;
                                            }
                                        }
                                        i15 = i16;
                                    }
                                }
                                if (i10 != -1) {
                                    e(i10, ModuleDescriptor.MODULE_VERSION, 128);
                                } else if (i11 == -1) {
                                    this.f26420b.N0(64);
                                    c(q10);
                                    c(kVar);
                                    b(header);
                                } else {
                                    k prefix = Header.f26401d;
                                    q10.getClass();
                                    Intrinsics.checkNotNullParameter(prefix, "prefix");
                                    if (q10.p(prefix, prefix.i()) && !Intrinsics.a(Header.f26405i, q10)) {
                                        e(i11, 15, 0);
                                        c(kVar);
                                    } else {
                                        e(i11, 63, 64);
                                        c(kVar);
                                        b(header);
                                    }
                                }
                                i13 = i14;
                            }
                        }
                    }
                    i11 = i10;
                    i10 = -1;
                    if (i10 == -1) {
                    }
                    if (i10 != -1) {
                    }
                    i13 = i14;
                } else {
                    i10 = -1;
                }
                i11 = i10;
                if (i10 == -1) {
                }
                if (i10 != -1) {
                }
                i13 = i14;
            }
        }

        public final void e(int i10, int i11, int i12) {
            g gVar = this.f26420b;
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
        Header header = new Header(Header.f26405i, "");
        int i10 = 0;
        k kVar = Header.f26403f;
        k kVar2 = Header.f26404g;
        k kVar3 = Header.h;
        k kVar4 = Header.f26402e;
        Header[] headerArr = {header, new Header(kVar, "GET"), new Header(kVar, "POST"), new Header(kVar2, "/"), new Header(kVar2, "/index.html"), new Header(kVar3, "http"), new Header(kVar3, "https"), new Header(kVar4, "200"), new Header(kVar4, "204"), new Header(kVar4, "206"), new Header(kVar4, "304"), new Header(kVar4, "400"), new Header(kVar4, "404"), new Header(kVar4, "500"), new Header("accept-charset", ""), new Header("accept-encoding", "gzip, deflate"), new Header("accept-language", ""), new Header("accept-ranges", ""), new Header("accept", ""), new Header("access-control-allow-origin", ""), new Header("age", ""), new Header("allow", ""), new Header("authorization", ""), new Header("cache-control", ""), new Header("content-disposition", ""), new Header("content-encoding", ""), new Header("content-language", ""), new Header("content-length", ""), new Header("content-location", ""), new Header("content-range", ""), new Header("content-type", ""), new Header("cookie", ""), new Header("date", ""), new Header("etag", ""), new Header("expect", ""), new Header("expires", ""), new Header("from", ""), new Header("host", ""), new Header("if-match", ""), new Header("if-modified-since", ""), new Header("if-none-match", ""), new Header("if-range", ""), new Header("if-unmodified-since", ""), new Header("last-modified", ""), new Header("link", ""), new Header("location", ""), new Header("max-forwards", ""), new Header("proxy-authenticate", ""), new Header("proxy-authorization", ""), new Header("range", ""), new Header("referer", ""), new Header("refresh", ""), new Header("retry-after", ""), new Header("server", ""), new Header("set-cookie", ""), new Header("strict-transport-security", ""), new Header("transfer-encoding", ""), new Header("user-agent", ""), new Header("vary", ""), new Header("via", ""), new Header("www-authenticate", "")};
        f26410b = headerArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(headerArr.length);
        int length = headerArr.length;
        while (i10 < length) {
            int i11 = i10 + 1;
            if (!linkedHashMap.containsKey(headerArr[i10].f26406a)) {
                linkedHashMap.put(headerArr[i10].f26406a, Integer.valueOf(i10));
            }
            i10 = i11;
        }
        Map<k, Integer> unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        Intrinsics.checkNotNullExpressionValue(unmodifiableMap, "unmodifiableMap(result)");
        f26411c = unmodifiableMap;
    }

    private Hpack() {
    }

    @NotNull
    public static void a(@NotNull k name) {
        boolean z10;
        Intrinsics.checkNotNullParameter(name, "name");
        int i10 = name.i();
        int i11 = 0;
        while (i11 < i10) {
            int i12 = i11 + 1;
            byte m4 = name.m(i11);
            if (65 <= m4 && m4 <= 90) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                i11 = i12;
            } else {
                throw new IOException(Intrinsics.i(name.s(), "PROTOCOL_ERROR response malformed: mixed case name: "));
            }
        }
    }
}
