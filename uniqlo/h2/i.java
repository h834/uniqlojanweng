package h2;

/* compiled from: DefaultLoadControl.java */
/* loaded from: classes.dex */
public final class i implements l0 {

    /* renamed from: a, reason: collision with root package name */
    public final x2.e f15279a;

    /* renamed from: b, reason: collision with root package name */
    public final long f15280b;

    /* renamed from: c, reason: collision with root package name */
    public final long f15281c;

    /* renamed from: d, reason: collision with root package name */
    public final long f15282d;

    /* renamed from: e, reason: collision with root package name */
    public final long f15283e;

    /* renamed from: f, reason: collision with root package name */
    public final int f15284f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f15285g;
    public final long h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f15286i;

    /* renamed from: j, reason: collision with root package name */
    public int f15287j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f15288k;

    public i(x2.e eVar, int i10, int i11, int i12, int i13, boolean z10) {
        j("bufferForPlaybackMs", i12, 0, "0");
        j("bufferForPlaybackAfterRebufferMs", i13, 0, "0");
        j("minBufferMs", i10, i12, "bufferForPlaybackMs");
        j("minBufferMs", i10, i13, "bufferForPlaybackAfterRebufferMs");
        j("maxBufferMs", i11, i10, "minBufferMs");
        j("backBufferDurationMs", 0, 0, "0");
        this.f15279a = eVar;
        this.f15280b = d2.y.K(i10);
        this.f15281c = d2.y.K(i11);
        this.f15282d = d2.y.K(i12);
        this.f15283e = d2.y.K(i13);
        this.f15284f = -1;
        this.f15287j = 13107200;
        this.f15285g = z10;
        this.h = d2.y.K(0);
        this.f15286i = false;
    }

    public static void j(String str, int i10, int i11, String str2) {
        boolean z10;
        if (i10 >= i11) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.b(str + " cannot be less than " + str2, z10);
    }

    @Override // h2.l0
    public final boolean a() {
        return this.f15286i;
    }

    @Override // h2.l0
    public final long b() {
        return this.h;
    }

    @Override // h2.l0
    public final void c() {
        k(false);
    }

    @Override // h2.l0
    public final boolean d(long j10, float f10) {
        int i10;
        boolean z10;
        x2.e eVar = this.f15279a;
        synchronized (eVar) {
            i10 = eVar.f35078d * eVar.f35076b;
        }
        boolean z11 = true;
        if (i10 >= this.f15287j) {
            z10 = true;
        } else {
            z10 = false;
        }
        long j11 = this.f15281c;
        long j12 = this.f15280b;
        if (f10 > 1.0f) {
            j12 = Math.min(d2.y.t(j12, f10), j11);
        }
        if (j10 < Math.max(j12, 500000L)) {
            if (!this.f15285g && z10) {
                z11 = false;
            }
            this.f15288k = z11;
            if (!z11 && j10 < 500000) {
                d2.k.f("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j10 >= j11 || z10) {
            this.f15288k = false;
        }
        return this.f15288k;
    }

    @Override // h2.l0
    public final void e() {
        k(true);
    }

    @Override // h2.l0
    public final boolean f(long j10, float f10, boolean z10, long j11) {
        long j12;
        int i10;
        long x10 = d2.y.x(j10, f10);
        if (z10) {
            j12 = this.f15283e;
        } else {
            j12 = this.f15282d;
        }
        if (j11 != -9223372036854775807L) {
            j12 = Math.min(j11 / 2, j12);
        }
        if (j12 > 0 && x10 < j12) {
            if (!this.f15285g) {
                x2.e eVar = this.f15279a;
                synchronized (eVar) {
                    i10 = eVar.f35078d * eVar.f35076b;
                }
                if (i10 >= this.f15287j) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // h2.l0
    public final x2.e g() {
        return this.f15279a;
    }

    @Override // h2.l0
    public final void h() {
        k(true);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x0017. Please report as an issue. */
    @Override // h2.l0
    public final void i(e1[] e1VarArr, w2.i[] iVarArr) {
        int i10 = this.f15284f;
        boolean z10 = false;
        if (i10 == -1) {
            int i11 = 0;
            int i12 = 0;
            while (true) {
                int i13 = 13107200;
                if (i11 < e1VarArr.length) {
                    if (iVarArr[i11] != null) {
                        switch (e1VarArr[i11].y()) {
                            case -2:
                                i13 = 0;
                                i12 += i13;
                                break;
                            case -1:
                            default:
                                throw new IllegalArgumentException();
                            case 0:
                                i13 = 144310272;
                                i12 += i13;
                                break;
                            case 1:
                                i12 += i13;
                                break;
                            case 2:
                                i13 = 131072000;
                                i12 += i13;
                                break;
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                i13 = 131072;
                                i12 += i13;
                                break;
                        }
                    }
                    i11++;
                } else {
                    i10 = Math.max(13107200, i12);
                }
            }
        }
        this.f15287j = i10;
        x2.e eVar = this.f15279a;
        synchronized (eVar) {
            if (i10 < eVar.f35077c) {
                z10 = true;
            }
            eVar.f35077c = i10;
            if (z10) {
                eVar.a();
            }
        }
    }

    public final void k(boolean z10) {
        boolean z11;
        int i10 = this.f15284f;
        if (i10 == -1) {
            i10 = 13107200;
        }
        this.f15287j = i10;
        this.f15288k = false;
        if (z10) {
            x2.e eVar = this.f15279a;
            synchronized (eVar) {
                if (eVar.f35075a) {
                    synchronized (eVar) {
                        if (eVar.f35077c > 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        eVar.f35077c = 0;
                        if (z11) {
                            eVar.a();
                        }
                    }
                }
            }
        }
    }
}
