package v2;

import a2.n;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.i;
import androidx.media3.extractor.text.SubtitleDecoderException;
import d2.k;
import d2.y;
import h2.d0;
import h2.e;
import h2.f1;
import h2.j0;
import u3.f;
import u3.g;
import v2.b;
import xd.n0;
import xd.t;

/* compiled from: TextRenderer.java */
/* loaded from: classes.dex */
public final class d extends e implements Handler.Callback {
    public boolean A;
    public int B;
    public i C;
    public u3.e D;
    public f E;
    public g F;
    public g G;
    public int H;
    public long I;
    public long J;
    public long K;
    public final Handler u;

    /* renamed from: v, reason: collision with root package name */
    public final c f32961v;

    /* renamed from: w, reason: collision with root package name */
    public final b f32962w;

    /* renamed from: x, reason: collision with root package name */
    public final j0 f32963x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f32964y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f32965z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(d0.b bVar, Looper looper) {
        super(3);
        Handler handler;
        b.a aVar = b.f32960a;
        this.f32961v = bVar;
        if (looper == null) {
            handler = null;
        } else {
            int i10 = y.f11361a;
            handler = new Handler(looper, this);
        }
        this.u = handler;
        this.f32962w = aVar;
        this.f32963x = new j0(0);
        this.I = -9223372036854775807L;
        this.J = -9223372036854775807L;
        this.K = -9223372036854775807L;
    }

    @Override // h2.e
    public final void B() {
        this.C = null;
        this.I = -9223372036854775807L;
        J();
        this.J = -9223372036854775807L;
        this.K = -9223372036854775807L;
        M();
        u3.e eVar = this.D;
        eVar.getClass();
        eVar.a();
        this.D = null;
        this.B = 0;
    }

    @Override // h2.e
    public final void D(long j10, boolean z10) {
        this.K = j10;
        J();
        this.f32964y = false;
        this.f32965z = false;
        this.I = -9223372036854775807L;
        if (this.B != 0) {
            M();
            u3.e eVar = this.D;
            eVar.getClass();
            eVar.a();
            this.D = null;
            this.B = 0;
            this.A = true;
            i iVar = this.C;
            iVar.getClass();
            this.D = ((b.a) this.f32962w).a(iVar);
            return;
        }
        M();
        u3.e eVar2 = this.D;
        eVar2.getClass();
        eVar2.flush();
    }

    @Override // h2.e
    public final void H(i[] iVarArr, long j10, long j11) {
        this.J = j11;
        i iVar = iVarArr[0];
        this.C = iVar;
        if (this.D != null) {
            this.B = 1;
            return;
        }
        this.A = true;
        iVar.getClass();
        this.D = ((b.a) this.f32962w).a(iVar);
    }

    public final void J() {
        c2.b bVar = new c2.b(L(this.K), n0.f35468e);
        Handler handler = this.u;
        if (handler != null) {
            handler.obtainMessage(0, bVar).sendToTarget();
            return;
        }
        t<c2.a> tVar = bVar.f7062a;
        c cVar = this.f32961v;
        cVar.a(tVar);
        cVar.u(bVar);
    }

    public final long K() {
        if (this.H == -1) {
            return Long.MAX_VALUE;
        }
        this.F.getClass();
        if (this.H >= this.F.i()) {
            return Long.MAX_VALUE;
        }
        return this.F.e(this.H);
    }

    public final long L(long j10) {
        boolean z10;
        boolean z11 = true;
        if (j10 != -9223372036854775807L) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.i(z10);
        if (this.J == -9223372036854775807L) {
            z11 = false;
        }
        ac.g.i(z11);
        return j10 - this.J;
    }

    public final void M() {
        this.E = null;
        this.H = -1;
        g gVar = this.F;
        if (gVar != null) {
            gVar.n();
            this.F = null;
        }
        g gVar2 = this.G;
        if (gVar2 != null) {
            gVar2.n();
            this.G = null;
        }
    }

    @Override // h2.e1
    public final boolean b() {
        return true;
    }

    @Override // h2.e1
    public final boolean c() {
        return this.f32965z;
    }

    @Override // h2.f1
    public final int e(i iVar) {
        int i10;
        if (((b.a) this.f32962w).b(iVar)) {
            if (iVar.O == 0) {
                i10 = 4;
            } else {
                i10 = 2;
            }
            return f1.k(i10, 0, 0);
        }
        if (n.l(iVar.f3973t)) {
            return f1.k(1, 0, 0);
        }
        return f1.k(0, 0, 0);
    }

    @Override // h2.e1, h2.f1
    public final String getName() {
        return "TextRenderer";
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 0) {
            c2.b bVar = (c2.b) message.obj;
            t<c2.a> tVar = bVar.f7062a;
            c cVar = this.f32961v;
            cVar.a(tVar);
            cVar.u(bVar);
            return true;
        }
        throw new IllegalStateException();
    }

    @Override // h2.e1
    public final void q(long j10, long j11) {
        boolean z10;
        boolean z11;
        long j12;
        j0 j0Var = this.f32963x;
        this.K = j10;
        if (this.f15240s) {
            long j13 = this.I;
            if (j13 != -9223372036854775807L && j10 >= j13) {
                M();
                this.f32965z = true;
            }
        }
        if (this.f32965z) {
            return;
        }
        g gVar = this.G;
        b bVar = this.f32962w;
        if (gVar == null) {
            u3.e eVar = this.D;
            eVar.getClass();
            eVar.c(j10);
            try {
                u3.e eVar2 = this.D;
                eVar2.getClass();
                this.G = eVar2.d();
            } catch (SubtitleDecoderException e10) {
                k.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.C, e10);
                J();
                M();
                u3.e eVar3 = this.D;
                eVar3.getClass();
                eVar3.a();
                this.D = null;
                this.B = 0;
                this.A = true;
                i iVar = this.C;
                iVar.getClass();
                this.D = ((b.a) bVar).a(iVar);
                return;
            }
        }
        if (this.f15235f != 2) {
            return;
        }
        if (this.F != null) {
            long K = K();
            z10 = false;
            while (K <= j10) {
                this.H++;
                K = K();
                z10 = true;
            }
        } else {
            z10 = false;
        }
        g gVar2 = this.G;
        if (gVar2 != null) {
            if (gVar2.l(4)) {
                if (!z10 && K() == Long.MAX_VALUE) {
                    if (this.B == 2) {
                        M();
                        u3.e eVar4 = this.D;
                        eVar4.getClass();
                        eVar4.a();
                        this.D = null;
                        this.B = 0;
                        this.A = true;
                        i iVar2 = this.C;
                        iVar2.getClass();
                        this.D = ((b.a) bVar).a(iVar2);
                    } else {
                        M();
                        this.f32965z = true;
                    }
                }
            } else if (gVar2.f14558b <= j10) {
                g gVar3 = this.F;
                if (gVar3 != null) {
                    gVar3.n();
                }
                this.H = gVar2.d(j10);
                this.F = gVar2;
                this.G = null;
                z10 = true;
            }
        }
        if (z10) {
            this.F.getClass();
            int d5 = this.F.d(j10);
            if (d5 != 0 && this.F.i() != 0) {
                if (d5 == -1) {
                    j12 = this.F.e(r4.i() - 1);
                } else {
                    j12 = this.F.e(d5 - 1);
                }
            } else {
                j12 = this.F.f14558b;
            }
            c2.b bVar2 = new c2.b(L(j12), this.F.h(j10));
            Handler handler = this.u;
            if (handler != null) {
                handler.obtainMessage(0, bVar2).sendToTarget();
            } else {
                t<c2.a> tVar = bVar2.f7062a;
                c cVar = this.f32961v;
                cVar.a(tVar);
                cVar.u(bVar2);
            }
        }
        if (this.B == 2) {
            return;
        }
        while (!this.f32964y) {
            try {
                f fVar = this.E;
                if (fVar == null) {
                    u3.e eVar5 = this.D;
                    eVar5.getClass();
                    fVar = eVar5.e();
                    if (fVar == null) {
                        return;
                    } else {
                        this.E = fVar;
                    }
                }
                if (this.B == 1) {
                    fVar.f14546a = 4;
                    u3.e eVar6 = this.D;
                    eVar6.getClass();
                    eVar6.b(fVar);
                    this.E = null;
                    this.B = 2;
                    return;
                }
                int I = I(j0Var, fVar, 0);
                if (I == -4) {
                    if (fVar.l(4)) {
                        this.f32964y = true;
                        this.A = false;
                    } else {
                        i iVar3 = (i) j0Var.f15337c;
                        if (iVar3 == null) {
                            return;
                        }
                        fVar.f32042q = iVar3.f3976x;
                        fVar.q();
                        boolean z12 = this.A;
                        if (!fVar.l(1)) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        this.A = z12 & z11;
                    }
                    if (!this.A) {
                        u3.e eVar7 = this.D;
                        eVar7.getClass();
                        eVar7.b(fVar);
                        this.E = null;
                    }
                } else if (I == -3) {
                    return;
                }
            } catch (SubtitleDecoderException e11) {
                k.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.C, e11);
                J();
                M();
                u3.e eVar8 = this.D;
                eVar8.getClass();
                eVar8.a();
                this.D = null;
                this.B = 0;
                this.A = true;
                i iVar4 = this.C;
                iVar4.getClass();
                this.D = ((b.a) bVar).a(iVar4);
                return;
            }
        }
    }
}
