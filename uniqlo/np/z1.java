package np;

import java.io.Closeable;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import java.util.zip.DataFormatException;
import mp.h;
import np.c3;
import np.k2;
import np.w0;

/* compiled from: MessageDeframer.java */
/* loaded from: classes2.dex */
public final class z1 implements Closeable, a0 {
    public volatile boolean A;

    /* renamed from: a, reason: collision with root package name */
    public b f25402a;

    /* renamed from: b, reason: collision with root package name */
    public int f25403b;

    /* renamed from: c, reason: collision with root package name */
    public final a3 f25404c;

    /* renamed from: d, reason: collision with root package name */
    public final g3 f25405d;

    /* renamed from: e, reason: collision with root package name */
    public mp.p f25406e;

    /* renamed from: f, reason: collision with root package name */
    public w0 f25407f;

    /* renamed from: i, reason: collision with root package name */
    public byte[] f25408i;

    /* renamed from: p, reason: collision with root package name */
    public int f25409p;

    /* renamed from: q, reason: collision with root package name */
    public e f25410q;

    /* renamed from: r, reason: collision with root package name */
    public int f25411r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f25412s;

    /* renamed from: t, reason: collision with root package name */
    public w f25413t;
    public w u;

    /* renamed from: v, reason: collision with root package name */
    public long f25414v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f25415w;

    /* renamed from: x, reason: collision with root package name */
    public int f25416x;

    /* renamed from: y, reason: collision with root package name */
    public int f25417y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f25418z;

    /* compiled from: MessageDeframer.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f25419a;

        static {
            int[] iArr = new int[e.values().length];
            f25419a = iArr;
            try {
                iArr[e.HEADER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25419a[e.BODY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: MessageDeframer.java */
    /* loaded from: classes2.dex */
    public interface b {
        void a(c3.a aVar);

        void c(boolean z10);

        void d(int i10);

        void e(Throwable th2);
    }

    /* compiled from: MessageDeframer.java */
    /* loaded from: classes2.dex */
    public static class c implements c3.a {

        /* renamed from: a, reason: collision with root package name */
        public InputStream f25420a;

        public c(InputStream inputStream) {
            this.f25420a = inputStream;
        }

        @Override // np.c3.a
        public final InputStream next() {
            InputStream inputStream = this.f25420a;
            this.f25420a = null;
            return inputStream;
        }
    }

    /* compiled from: MessageDeframer.java */
    /* loaded from: classes2.dex */
    public enum e {
        HEADER,
        BODY
    }

    public z1(b bVar, int i10, a3 a3Var, g3 g3Var) {
        h.b bVar2 = h.b.f23495a;
        this.f25410q = e.HEADER;
        this.f25411r = 5;
        this.u = new w();
        this.f25415w = false;
        this.f25416x = -1;
        this.f25418z = false;
        this.A = false;
        aj.t.t(bVar, "sink");
        this.f25402a = bVar;
        this.f25406e = bVar2;
        this.f25403b = i10;
        this.f25404c = a3Var;
        aj.t.t(g3Var, "transportTracer");
        this.f25405d = g3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0017 A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:3:0x0006, B:5:0x000d, B:10:0x0017, B:12:0x001b, B:23:0x002d), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // np.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(j2 j2Var) {
        boolean z10;
        aj.t.t(j2Var, "data");
        boolean z11 = true;
        try {
            if (!isClosed() && !this.f25418z) {
                z10 = false;
                if (!z10) {
                    w0 w0Var = this.f25407f;
                    if (w0Var != null) {
                        aj.t.D("GzipInflatingBuffer is closed", !w0Var.f25347q);
                        w0Var.f25339a.h(j2Var);
                        w0Var.f25352w = false;
                    } else {
                        this.u.h(j2Var);
                    }
                    try {
                        e0();
                        z11 = false;
                    } catch (Throwable th2) {
                        th = th2;
                        z11 = false;
                        if (z11) {
                            j2Var.close();
                        }
                        throw th;
                    }
                }
                if (!z11) {
                    j2Var.close();
                    return;
                }
                return;
            }
            z10 = true;
            if (!z10) {
            }
            if (!z11) {
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // np.a0
    public final void M() {
        boolean z10;
        if (isClosed()) {
            return;
        }
        w0 w0Var = this.f25407f;
        if (w0Var != null) {
            aj.t.D("GzipInflatingBuffer is closed", !w0Var.f25347q);
            z10 = w0Var.f25352w;
        } else if (this.u.f25337c == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            close();
        } else {
            this.f25418z = true;
        }
    }

    @Override // np.a0
    public final void a(int i10) {
        boolean z10;
        if (i10 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        aj.t.n("numMessages must be > 0", z10);
        if (isClosed()) {
            return;
        }
        this.f25414v += i10;
        e0();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0038  */
    @Override // java.io.Closeable, java.lang.AutoCloseable, np.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void close() {
        boolean z10;
        boolean z11;
        if (isClosed()) {
            return;
        }
        w wVar = this.f25413t;
        boolean z12 = true;
        if (wVar != null && wVar.f25337c > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        try {
            w0 w0Var = this.f25407f;
            if (w0Var != null) {
                if (!z10) {
                    aj.t.D("GzipInflatingBuffer is closed", !w0Var.f25347q);
                    if (w0Var.f25341c.d() == 0 && w0Var.f25346p == w0.c.HEADER) {
                        z11 = false;
                        if (z11) {
                            z12 = false;
                        }
                    }
                    z11 = true;
                    if (z11) {
                    }
                }
                this.f25407f.close();
                z10 = z12;
            }
            w wVar2 = this.u;
            if (wVar2 != null) {
                wVar2.close();
            }
            w wVar3 = this.f25413t;
            if (wVar3 != null) {
                wVar3.close();
            }
            this.f25407f = null;
            this.u = null;
            this.f25413t = null;
            this.f25402a.c(z10);
        } catch (Throwable th2) {
            this.f25407f = null;
            this.u = null;
            this.f25413t = null;
            throw th2;
        }
    }

    @Override // np.a0
    public final void d0(mp.p pVar) {
        boolean z10;
        if (this.f25407f == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        aj.t.D("Already set full stream decompressor", z10);
        this.f25406e = pVar;
    }

    public final void e0() {
        if (this.f25415w) {
            return;
        }
        boolean z10 = true;
        this.f25415w = true;
        while (!this.A && this.f25414v > 0 && m0()) {
            try {
                int i10 = a.f25419a[this.f25410q.ordinal()];
                if (i10 != 1) {
                    if (i10 == 2) {
                        h0();
                        this.f25414v--;
                    } else {
                        throw new AssertionError("Invalid state: " + this.f25410q);
                    }
                } else {
                    i0();
                }
            } catch (Throwable th2) {
                this.f25415w = false;
                throw th2;
            }
        }
        if (this.A) {
            close();
            this.f25415w = false;
            return;
        }
        if (this.f25418z) {
            w0 w0Var = this.f25407f;
            if (w0Var != null) {
                aj.t.D("GzipInflatingBuffer is closed", true ^ w0Var.f25347q);
                z10 = w0Var.f25352w;
            } else if (this.u.f25337c != 0) {
                z10 = false;
            }
            if (z10) {
                close();
            }
        }
        this.f25415w = false;
    }

    @Override // np.a0
    public final void h(int i10) {
        this.f25403b = i10;
    }

    public final void h0() {
        InputStream aVar;
        int i10 = this.f25416x;
        long j10 = this.f25417y;
        a3 a3Var = this.f25404c;
        for (androidx.datastore.preferences.protobuf.f fVar : a3Var.f24657a) {
            fVar.e(j10, i10);
        }
        this.f25417y = 0;
        if (this.f25412s) {
            mp.p pVar = this.f25406e;
            if (pVar != h.b.f23495a) {
                try {
                    w wVar = this.f25413t;
                    k2.b bVar = k2.f24971a;
                    aVar = new d(pVar.b(new k2.a(wVar)), this.f25403b, a3Var);
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            } else {
                throw mp.l0.f23507m.h("Can't decode compressed gRPC message as compression not configured").a();
            }
        } else {
            long j11 = this.f25413t.f25337c;
            for (androidx.datastore.preferences.protobuf.f fVar2 : a3Var.f24657a) {
                fVar2.f(j11);
            }
            w wVar2 = this.f25413t;
            k2.b bVar2 = k2.f24971a;
            aVar = new k2.a(wVar2);
        }
        this.f25413t.getClass();
        this.f25413t = null;
        this.f25402a.a(new c(aVar));
        this.f25410q = e.HEADER;
        this.f25411r = 5;
    }

    public final void i0() {
        boolean z10;
        int readUnsignedByte = this.f25413t.readUnsignedByte();
        if ((readUnsignedByte & 254) == 0) {
            if ((readUnsignedByte & 1) != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.f25412s = z10;
            w wVar = this.f25413t;
            wVar.a(4);
            int readUnsignedByte2 = wVar.readUnsignedByte() | (wVar.readUnsignedByte() << 24) | (wVar.readUnsignedByte() << 16) | (wVar.readUnsignedByte() << 8);
            this.f25411r = readUnsignedByte2;
            if (readUnsignedByte2 >= 0 && readUnsignedByte2 <= this.f25403b) {
                int i10 = this.f25416x + 1;
                this.f25416x = i10;
                for (androidx.datastore.preferences.protobuf.f fVar : this.f25404c.f24657a) {
                    fVar.d(i10);
                }
                g3 g3Var = this.f25405d;
                g3Var.f24896b.b();
                g3Var.f24895a.a();
                this.f25410q = e.BODY;
                return;
            }
            throw mp.l0.f23505k.h(String.format(Locale.US, "gRPC message exceeds maximum size %d: %d", Integer.valueOf(this.f25403b), Integer.valueOf(this.f25411r))).a();
        }
        throw mp.l0.f23507m.h("gRPC frame header malformed: reserved bits not zero").a();
    }

    public final boolean isClosed() {
        if (this.u == null && this.f25407f == null) {
            return true;
        }
        return false;
    }

    public final boolean m0() {
        int i10;
        a3 a3Var = this.f25404c;
        int i11 = 0;
        try {
            if (this.f25413t == null) {
                this.f25413t = new w();
            }
            int i12 = 0;
            i10 = 0;
            while (true) {
                try {
                    int i13 = this.f25411r - this.f25413t.f25337c;
                    if (i13 > 0) {
                        if (this.f25407f != null) {
                            try {
                                try {
                                    byte[] bArr = this.f25408i;
                                    if (bArr == null || this.f25409p == bArr.length) {
                                        this.f25408i = new byte[Math.min(i13, 2097152)];
                                        this.f25409p = 0;
                                    }
                                    int a10 = this.f25407f.a(this.f25408i, this.f25409p, Math.min(i13, this.f25408i.length - this.f25409p));
                                    w0 w0Var = this.f25407f;
                                    int i14 = w0Var.u;
                                    w0Var.u = 0;
                                    i12 += i14;
                                    int i15 = w0Var.f25351v;
                                    w0Var.f25351v = 0;
                                    i10 += i15;
                                    if (a10 == 0) {
                                        if (i12 > 0) {
                                            this.f25402a.d(i12);
                                            if (this.f25410q == e.BODY) {
                                                if (this.f25407f != null) {
                                                    a3Var.a(i10);
                                                    this.f25417y += i10;
                                                } else {
                                                    a3Var.a(i12);
                                                    this.f25417y += i12;
                                                }
                                            }
                                        }
                                        return false;
                                    }
                                    w wVar = this.f25413t;
                                    byte[] bArr2 = this.f25408i;
                                    int i16 = this.f25409p;
                                    k2.b bVar = k2.f24971a;
                                    wVar.h(new k2.b(bArr2, i16, a10));
                                    this.f25409p += a10;
                                } catch (IOException e10) {
                                    throw new RuntimeException(e10);
                                }
                            } catch (DataFormatException e11) {
                                throw new RuntimeException(e11);
                            }
                        } else {
                            int i17 = this.u.f25337c;
                            if (i17 == 0) {
                                if (i12 > 0) {
                                    this.f25402a.d(i12);
                                    if (this.f25410q == e.BODY) {
                                        if (this.f25407f != null) {
                                            a3Var.a(i10);
                                            this.f25417y += i10;
                                        } else {
                                            a3Var.a(i12);
                                            this.f25417y += i12;
                                        }
                                    }
                                }
                                return false;
                            }
                            int min = Math.min(i13, i17);
                            i12 += min;
                            this.f25413t.h(this.u.u(min));
                        }
                    } else {
                        if (i12 > 0) {
                            this.f25402a.d(i12);
                            if (this.f25410q == e.BODY) {
                                if (this.f25407f != null) {
                                    a3Var.a(i10);
                                    this.f25417y += i10;
                                    return true;
                                }
                                a3Var.a(i12);
                                this.f25417y += i12;
                                return true;
                            }
                            return true;
                        }
                        return true;
                    }
                } catch (Throwable th2) {
                    int i18 = i12;
                    th = th2;
                    i11 = i18;
                    if (i11 > 0) {
                        this.f25402a.d(i11);
                        if (this.f25410q == e.BODY) {
                            if (this.f25407f != null) {
                                a3Var.a(i10);
                                this.f25417y += i10;
                            } else {
                                a3Var.a(i11);
                                this.f25417y += i11;
                            }
                        }
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            i10 = 0;
        }
    }

    /* compiled from: MessageDeframer.java */
    /* loaded from: classes2.dex */
    public static final class d extends FilterInputStream {

        /* renamed from: a, reason: collision with root package name */
        public final int f25421a;

        /* renamed from: b, reason: collision with root package name */
        public final a3 f25422b;

        /* renamed from: c, reason: collision with root package name */
        public long f25423c;

        /* renamed from: d, reason: collision with root package name */
        public long f25424d;

        /* renamed from: e, reason: collision with root package name */
        public long f25425e;

        public d(InputStream inputStream, int i10, a3 a3Var) {
            super(inputStream);
            this.f25425e = -1L;
            this.f25421a = i10;
            this.f25422b = a3Var;
        }

        public final void a() {
            long j10 = this.f25424d;
            long j11 = this.f25423c;
            if (j10 > j11) {
                long j12 = j10 - j11;
                for (androidx.datastore.preferences.protobuf.f fVar : this.f25422b.f24657a) {
                    fVar.f(j12);
                }
                this.f25423c = this.f25424d;
            }
        }

        public final void h() {
            long j10 = this.f25424d;
            int i10 = this.f25421a;
            if (j10 <= i10) {
                return;
            }
            throw mp.l0.f23505k.h("Decompressed gRPC message exceeds maximum size " + i10).a();
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public final synchronized void mark(int i10) {
            ((FilterInputStream) this).in.mark(i10);
            this.f25425e = this.f25424d;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public final int read() {
            int read = ((FilterInputStream) this).in.read();
            if (read != -1) {
                this.f25424d++;
            }
            h();
            a();
            return read;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public final synchronized void reset() {
            if (((FilterInputStream) this).in.markSupported()) {
                if (this.f25425e != -1) {
                    ((FilterInputStream) this).in.reset();
                    this.f25424d = this.f25425e;
                } else {
                    throw new IOException("Mark not set");
                }
            } else {
                throw new IOException("Mark not supported");
            }
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public final long skip(long j10) {
            long skip = ((FilterInputStream) this).in.skip(j10);
            this.f25424d += skip;
            h();
            a();
            return skip;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public final int read(byte[] bArr, int i10, int i11) {
            int read = ((FilterInputStream) this).in.read(bArr, i10, i11);
            if (read != -1) {
                this.f25424d += read;
            }
            h();
            a();
            return read;
        }
    }
}
