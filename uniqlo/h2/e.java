package h2;

import androidx.media3.common.i;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;

/* compiled from: BaseRenderer.java */
/* loaded from: classes.dex */
public abstract class e implements e1, f1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f15230a;

    /* renamed from: c, reason: collision with root package name */
    public g1 f15232c;

    /* renamed from: d, reason: collision with root package name */
    public int f15233d;

    /* renamed from: e, reason: collision with root package name */
    public i2.i0 f15234e;

    /* renamed from: f, reason: collision with root package name */
    public int f15235f;

    /* renamed from: i, reason: collision with root package name */
    public t2.o f15236i;

    /* renamed from: p, reason: collision with root package name */
    public androidx.media3.common.i[] f15237p;

    /* renamed from: q, reason: collision with root package name */
    public long f15238q;

    /* renamed from: s, reason: collision with root package name */
    public boolean f15240s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f15241t;

    /* renamed from: b, reason: collision with root package name */
    public final j0 f15231b = new j0(0);

    /* renamed from: r, reason: collision with root package name */
    public long f15239r = Long.MIN_VALUE;

    public e(int i10) {
        this.f15230a = i10;
    }

    public final ExoPlaybackException A(MediaCodecUtil.DecoderQueryException decoderQueryException, androidx.media3.common.i iVar) {
        return z(4002, iVar, decoderQueryException, false);
    }

    public abstract void B();

    public abstract void D(long j10, boolean z10);

    public abstract void H(androidx.media3.common.i[] iVarArr, long j10, long j11);

    public final int I(j0 j0Var, DecoderInputBuffer decoderInputBuffer, int i10) {
        t2.o oVar = this.f15236i;
        oVar.getClass();
        int l10 = oVar.l(j0Var, decoderInputBuffer, i10);
        if (l10 == -4) {
            if (decoderInputBuffer.l(4)) {
                this.f15239r = Long.MIN_VALUE;
                if (this.f15240s) {
                    return -4;
                }
                return -3;
            }
            long j10 = decoderInputBuffer.f4392e + this.f15238q;
            decoderInputBuffer.f4392e = j10;
            this.f15239r = Math.max(this.f15239r, j10);
        } else if (l10 == -5) {
            androidx.media3.common.i iVar = (androidx.media3.common.i) j0Var.f15337c;
            iVar.getClass();
            if (iVar.f3976x != Long.MAX_VALUE) {
                i.a a10 = iVar.a();
                a10.f3992o = iVar.f3976x + this.f15238q;
                j0Var.f15337c = a10.a();
            }
        }
        return l10;
    }

    @Override // h2.e1
    public final void f() {
        boolean z10 = true;
        if (this.f15235f != 1) {
            z10 = false;
        }
        ac.g.i(z10);
        this.f15231b.a();
        this.f15235f = 0;
        this.f15236i = null;
        this.f15237p = null;
        this.f15240s = false;
        B();
    }

    @Override // h2.e1
    public final void g(androidx.media3.common.i[] iVarArr, t2.o oVar, long j10, long j11) {
        ac.g.i(!this.f15240s);
        this.f15236i = oVar;
        if (this.f15239r == Long.MIN_VALUE) {
            this.f15239r = j10;
        }
        this.f15237p = iVarArr;
        this.f15238q = j11;
        H(iVarArr, j10, j11);
    }

    @Override // h2.e1
    public final int getState() {
        return this.f15235f;
    }

    @Override // h2.e1
    public final boolean h() {
        if (this.f15239r == Long.MIN_VALUE) {
            return true;
        }
        return false;
    }

    @Override // h2.e1
    public final void i() {
        this.f15240s = true;
    }

    @Override // h2.e1
    public final void n(int i10, i2.i0 i0Var) {
        this.f15233d = i10;
        this.f15234e = i0Var;
    }

    @Override // h2.e1
    public final void o(g1 g1Var, androidx.media3.common.i[] iVarArr, t2.o oVar, long j10, boolean z10, boolean z11, long j11, long j12) {
        boolean z12;
        if (this.f15235f == 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        ac.g.i(z12);
        this.f15232c = g1Var;
        this.f15235f = 1;
        C(z10, z11);
        g(iVarArr, oVar, j11, j12);
        this.f15240s = false;
        this.f15239r = j10;
        D(j10, z10);
    }

    public int p() {
        return 0;
    }

    @Override // h2.e1
    public final void reset() {
        boolean z10;
        if (this.f15235f == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.i(z10);
        this.f15231b.a();
        E();
    }

    @Override // h2.e1
    public final t2.o s() {
        return this.f15236i;
    }

    @Override // h2.e1
    public final void start() {
        boolean z10 = true;
        if (this.f15235f != 1) {
            z10 = false;
        }
        ac.g.i(z10);
        this.f15235f = 2;
        F();
    }

    @Override // h2.e1
    public final void stop() {
        boolean z10;
        if (this.f15235f == 2) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.i(z10);
        this.f15235f = 1;
        G();
    }

    @Override // h2.e1
    public final void t() {
        t2.o oVar = this.f15236i;
        oVar.getClass();
        oVar.c();
    }

    @Override // h2.e1
    public final long u() {
        return this.f15239r;
    }

    @Override // h2.e1
    public final void v(long j10) {
        this.f15240s = false;
        this.f15239r = j10;
        D(j10, false);
    }

    @Override // h2.e1
    public final boolean w() {
        return this.f15240s;
    }

    @Override // h2.e1
    public m0 x() {
        return null;
    }

    @Override // h2.e1
    public final int y() {
        return this.f15230a;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ExoPlaybackException z(int i10, androidx.media3.common.i iVar, Exception exc, boolean z10) {
        int i11;
        int i12;
        if (iVar != null && !this.f15241t) {
            this.f15241t = true;
            try {
                i11 = e(iVar) & 7;
            } catch (ExoPlaybackException unused) {
            } finally {
                this.f15241t = false;
            }
            String name = getName();
            int i13 = this.f15233d;
            if (iVar != null) {
                i12 = 4;
            } else {
                i12 = i11;
            }
            return new ExoPlaybackException(1, exc, i10, name, i13, iVar, i12, z10);
        }
        i11 = 4;
        String name2 = getName();
        int i132 = this.f15233d;
        if (iVar != null) {
        }
        return new ExoPlaybackException(1, exc, i10, name2, i132, iVar, i12, z10);
    }

    public void E() {
    }

    public void F() {
    }

    public void G() {
    }

    @Override // h2.e1
    public final e j() {
        return this;
    }

    public void C(boolean z10, boolean z11) {
    }

    @Override // h2.c1.b
    public void r(int i10, Object obj) {
    }
}
