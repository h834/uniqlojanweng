package np;

import java.io.Closeable;
import java.util.zip.CRC32;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import java.util.zip.ZipException;

/* compiled from: GzipInflatingBuffer.java */
/* loaded from: classes2.dex */
public final class w0 implements Closeable {

    /* renamed from: e, reason: collision with root package name */
    public int f25343e;

    /* renamed from: f, reason: collision with root package name */
    public int f25344f;

    /* renamed from: i, reason: collision with root package name */
    public Inflater f25345i;

    /* renamed from: r, reason: collision with root package name */
    public int f25348r;

    /* renamed from: s, reason: collision with root package name */
    public int f25349s;

    /* renamed from: t, reason: collision with root package name */
    public long f25350t;

    /* renamed from: a, reason: collision with root package name */
    public final w f25339a = new w();

    /* renamed from: b, reason: collision with root package name */
    public final CRC32 f25340b = new CRC32();

    /* renamed from: c, reason: collision with root package name */
    public final b f25341c = new b();

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f25342d = new byte[512];

    /* renamed from: p, reason: collision with root package name */
    public c f25346p = c.HEADER;

    /* renamed from: q, reason: collision with root package name */
    public boolean f25347q = false;
    public int u = 0;

    /* renamed from: v, reason: collision with root package name */
    public int f25351v = 0;

    /* renamed from: w, reason: collision with root package name */
    public boolean f25352w = true;

    /* compiled from: GzipInflatingBuffer.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f25353a;

        static {
            int[] iArr = new int[c.values().length];
            f25353a = iArr;
            try {
                iArr[c.HEADER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25353a[c.HEADER_EXTRA_LEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25353a[c.HEADER_EXTRA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25353a[c.HEADER_NAME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f25353a[c.HEADER_COMMENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f25353a[c.HEADER_CRC.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f25353a[c.INITIALIZE_INFLATER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f25353a[c.INFLATING.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f25353a[c.INFLATER_NEEDS_INPUT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f25353a[c.TRAILER.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* compiled from: GzipInflatingBuffer.java */
    /* loaded from: classes2.dex */
    public class b {
        public b() {
        }

        public static void a(b bVar, int i10) {
            int i11;
            w0 w0Var = w0.this;
            int i12 = w0Var.f25344f - w0Var.f25343e;
            CRC32 crc32 = w0Var.f25340b;
            if (i12 > 0) {
                int min = Math.min(i12, i10);
                crc32.update(w0Var.f25342d, w0Var.f25343e, min);
                w0Var.f25343e += min;
                i11 = i10 - min;
            } else {
                i11 = i10;
            }
            if (i11 > 0) {
                byte[] bArr = new byte[512];
                int i13 = 0;
                while (i13 < i11) {
                    int min2 = Math.min(i11 - i13, 512);
                    w0Var.f25339a.W(bArr, 0, min2);
                    crc32.update(bArr, 0, min2);
                    i13 += min2;
                }
            }
            w0Var.u += i10;
        }

        public final int b() {
            int readUnsignedByte;
            w0 w0Var = w0.this;
            int i10 = w0Var.f25344f;
            int i11 = w0Var.f25343e;
            if (i10 - i11 > 0) {
                readUnsignedByte = w0Var.f25342d[i11] & 255;
                w0Var.f25343e = i11 + 1;
            } else {
                readUnsignedByte = w0Var.f25339a.readUnsignedByte();
            }
            w0Var.f25340b.update(readUnsignedByte);
            w0Var.u++;
            return readUnsignedByte;
        }

        public final int c() {
            return b() | (b() << 8);
        }

        public final int d() {
            w0 w0Var = w0.this;
            return (w0Var.f25344f - w0Var.f25343e) + w0Var.f25339a.f25337c;
        }
    }

    /* compiled from: GzipInflatingBuffer.java */
    /* loaded from: classes2.dex */
    public enum c {
        HEADER,
        HEADER_EXTRA_LEN,
        HEADER_EXTRA,
        HEADER_NAME,
        HEADER_COMMENT,
        HEADER_CRC,
        INITIALIZE_INFLATER,
        INFLATING,
        INFLATER_NEEDS_INPUT,
        TRAILER
    }

    /* JADX WARN: Code restructure failed: missing block: B:158:0x020a, code lost:
    
        if (r2 == false) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0210, code lost:
    
        if (r12.f25346p != np.w0.c.HEADER) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0216, code lost:
    
        if (r5.d() >= 10) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0219, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x021a, code lost:
    
        r12.f25352w = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x021c, code lost:
    
        return r3;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x0029. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(byte[] bArr, int i10, int i11) {
        int i12;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15 = true;
        aj.t.D("GzipInflatingBuffer is closed", !this.f25347q);
        int i13 = 0;
        while (true) {
            boolean z16 = true;
            while (true) {
                b bVar = this.f25341c;
                if (z16 && (i12 = i11 - i13) > 0) {
                    int i14 = a.f25353a[this.f25346p.ordinal()];
                    CRC32 crc32 = this.f25340b;
                    byte[] bArr2 = this.f25342d;
                    switch (i14) {
                        case 1:
                            if (bVar.d() >= 10) {
                                if (bVar.c() == 35615) {
                                    if (bVar.b() == 8) {
                                        this.f25348r = bVar.b();
                                        b.a(bVar, 6);
                                        this.f25346p = c.HEADER_EXTRA_LEN;
                                        break;
                                    } else {
                                        throw new ZipException("Unsupported compression method");
                                    }
                                } else {
                                    throw new ZipException("Not in GZIP format");
                                }
                            }
                            z16 = false;
                        case 2:
                            if ((this.f25348r & 4) != 4) {
                                this.f25346p = c.HEADER_NAME;
                                break;
                            } else {
                                if (bVar.d() >= 2) {
                                    this.f25349s = bVar.c();
                                    this.f25346p = c.HEADER_EXTRA;
                                    break;
                                }
                                z16 = false;
                            }
                        case 3:
                            int d5 = bVar.d();
                            int i15 = this.f25349s;
                            if (d5 >= i15) {
                                b.a(bVar, i15);
                                this.f25346p = c.HEADER_NAME;
                                break;
                            }
                            z16 = false;
                        case 4:
                            if ((this.f25348r & 8) != 8) {
                                this.f25346p = c.HEADER_COMMENT;
                                break;
                            }
                            while (true) {
                                if (bVar.d() > 0) {
                                    if (bVar.b() == 0) {
                                        z10 = true;
                                    }
                                } else {
                                    z10 = false;
                                }
                            }
                            if (z10) {
                                this.f25346p = c.HEADER_COMMENT;
                                break;
                            }
                            z16 = false;
                        case 5:
                            if ((this.f25348r & 16) != 16) {
                                this.f25346p = c.HEADER_CRC;
                                break;
                            }
                            while (true) {
                                if (bVar.d() > 0) {
                                    if (bVar.b() == 0) {
                                        z11 = true;
                                    }
                                } else {
                                    z11 = false;
                                }
                            }
                            if (z11) {
                                this.f25346p = c.HEADER_CRC;
                                break;
                            }
                            z16 = false;
                        case 6:
                            if ((this.f25348r & 2) != 2) {
                                this.f25346p = c.INITIALIZE_INFLATER;
                                break;
                            } else {
                                if (bVar.d() >= 2) {
                                    if ((((int) crc32.getValue()) & 65535) == bVar.c()) {
                                        this.f25346p = c.INITIALIZE_INFLATER;
                                        break;
                                    } else {
                                        throw new ZipException("Corrupt GZIP header");
                                    }
                                }
                                z16 = false;
                            }
                        case 7:
                            Inflater inflater = this.f25345i;
                            if (inflater == null) {
                                this.f25345i = new Inflater(true);
                            } else {
                                inflater.reset();
                            }
                            crc32.reset();
                            int i16 = this.f25344f;
                            int i17 = this.f25343e;
                            int i18 = i16 - i17;
                            if (i18 > 0) {
                                this.f25345i.setInput(bArr2, i17, i18);
                                this.f25346p = c.INFLATING;
                                break;
                            } else {
                                this.f25346p = c.INFLATER_NEEDS_INPUT;
                                break;
                            }
                        case 8:
                            int i19 = i10 + i13;
                            if (this.f25345i != null) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            aj.t.D("inflater is null", z12);
                            try {
                                int totalIn = this.f25345i.getTotalIn();
                                int inflate = this.f25345i.inflate(bArr, i19, i12);
                                int totalIn2 = this.f25345i.getTotalIn() - totalIn;
                                this.u += totalIn2;
                                this.f25351v += totalIn2;
                                this.f25343e += totalIn2;
                                crc32.update(bArr, i19, inflate);
                                if (this.f25345i.finished()) {
                                    this.f25350t = this.f25345i.getBytesWritten() & 4294967295L;
                                    this.f25346p = c.TRAILER;
                                } else if (this.f25345i.needsInput()) {
                                    this.f25346p = c.INFLATER_NEEDS_INPUT;
                                }
                                i13 += inflate;
                                if (this.f25346p == c.TRAILER) {
                                    z16 = h();
                                }
                            } catch (DataFormatException e10) {
                                throw new DataFormatException("Inflater data format exception: " + e10.getMessage());
                            }
                            break;
                        case 9:
                            if (this.f25345i != null) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            aj.t.D("inflater is null", z13);
                            if (this.f25343e == this.f25344f) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            aj.t.D("inflaterInput has unconsumed bytes", z14);
                            w wVar = this.f25339a;
                            int min = Math.min(wVar.f25337c, 512);
                            if (min != 0) {
                                this.f25343e = 0;
                                this.f25344f = min;
                                wVar.W(bArr2, 0, min);
                                this.f25345i.setInput(bArr2, this.f25343e, min);
                                this.f25346p = c.INFLATING;
                                break;
                            }
                            z16 = false;
                        case 10:
                            z16 = h();
                        default:
                            throw new AssertionError("Invalid state: " + this.f25346p);
                    }
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (!this.f25347q) {
            this.f25347q = true;
            this.f25339a.close();
            Inflater inflater = this.f25345i;
            if (inflater != null) {
                inflater.end();
                this.f25345i = null;
            }
        }
    }

    public final boolean h() {
        Inflater inflater = this.f25345i;
        b bVar = this.f25341c;
        if (inflater != null && bVar.d() <= 18) {
            this.f25345i.end();
            this.f25345i = null;
        }
        if (bVar.d() < 8) {
            return false;
        }
        CRC32 crc32 = this.f25340b;
        if (crc32.getValue() == (bVar.c() | (bVar.c() << 16)) && this.f25350t == (bVar.c() | (bVar.c() << 16))) {
            crc32.reset();
            this.f25346p = c.HEADER;
            return true;
        }
        throw new ZipException("Corrupt GZIP trailer");
    }
}
