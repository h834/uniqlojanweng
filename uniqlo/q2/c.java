package q2;

import ac.g;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.fragment.app.x;
import androidx.media3.common.i;
import androidx.media3.common.m;
import d2.y;
import h2.d0;
import h2.e;
import h2.f1;
import h2.j0;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import q2.a;

/* compiled from: MetadataRenderer.java */
/* loaded from: classes.dex */
public final class c extends e implements Handler.Callback {
    public boolean A;
    public long B;
    public m C;
    public long D;
    public final a u;

    /* renamed from: v, reason: collision with root package name */
    public final b f28016v;

    /* renamed from: w, reason: collision with root package name */
    public final Handler f28017w;

    /* renamed from: x, reason: collision with root package name */
    public final h3.b f28018x;

    /* renamed from: y, reason: collision with root package name */
    public h3.a f28019y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f28020z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d0.b bVar, Looper looper) {
        super(5);
        Handler handler;
        a.C0378a c0378a = a.f28015a;
        this.f28016v = bVar;
        if (looper == null) {
            handler = null;
        } else {
            int i10 = y.f11361a;
            handler = new Handler(looper, this);
        }
        this.f28017w = handler;
        this.u = c0378a;
        this.f28018x = new h3.b();
        this.D = -9223372036854775807L;
    }

    @Override // h2.e
    public final void B() {
        this.C = null;
        this.f28019y = null;
        this.D = -9223372036854775807L;
    }

    @Override // h2.e
    public final void D(long j10, boolean z10) {
        this.C = null;
        this.f28020z = false;
        this.A = false;
    }

    @Override // h2.e
    public final void H(i[] iVarArr, long j10, long j11) {
        this.f28019y = this.u.a(iVarArr[0]);
        m mVar = this.C;
        if (mVar != null) {
            long j12 = this.D;
            long j13 = mVar.f4175b;
            long j14 = (j12 + j13) - j11;
            if (j13 != j14) {
                mVar = new m(j14, mVar.f4174a);
            }
            this.C = mVar;
        }
        this.D = j11;
    }

    public final void J(m mVar, ArrayList arrayList) {
        int i10 = 0;
        while (true) {
            m.b[] bVarArr = mVar.f4174a;
            if (i10 < bVarArr.length) {
                i r10 = bVarArr[i10].r();
                if (r10 != null) {
                    a aVar = this.u;
                    if (aVar.e(r10)) {
                        x a10 = aVar.a(r10);
                        byte[] V = bVarArr[i10].V();
                        V.getClass();
                        h3.b bVar = this.f28018x;
                        bVar.n();
                        bVar.p(V.length);
                        ByteBuffer byteBuffer = bVar.f4390c;
                        int i11 = y.f11361a;
                        byteBuffer.put(V);
                        bVar.q();
                        m a11 = a10.a(bVar);
                        if (a11 != null) {
                            J(a11, arrayList);
                        }
                        i10++;
                    }
                }
                arrayList.add(bVarArr[i10]);
                i10++;
            } else {
                return;
            }
        }
    }

    public final long K(long j10) {
        boolean z10;
        boolean z11 = true;
        if (j10 != -9223372036854775807L) {
            z10 = true;
        } else {
            z10 = false;
        }
        g.i(z10);
        if (this.D == -9223372036854775807L) {
            z11 = false;
        }
        g.i(z11);
        return j10 - this.D;
    }

    @Override // h2.e1
    public final boolean b() {
        return true;
    }

    @Override // h2.e1
    public final boolean c() {
        return this.A;
    }

    @Override // h2.f1
    public final int e(i iVar) {
        int i10;
        if (this.u.e(iVar)) {
            if (iVar.O == 0) {
                i10 = 4;
            } else {
                i10 = 2;
            }
            return f1.k(i10, 0, 0);
        }
        return f1.k(0, 0, 0);
    }

    @Override // h2.e1, h2.f1
    public final String getName() {
        return "MetadataRenderer";
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 0) {
            this.f28016v.k((m) message.obj);
            return true;
        }
        throw new IllegalStateException();
    }

    @Override // h2.e1
    public final void q(long j10, long j11) {
        boolean z10 = true;
        while (z10) {
            if (!this.f28020z && this.C == null) {
                h3.b bVar = this.f28018x;
                bVar.n();
                j0 j0Var = this.f15231b;
                j0Var.a();
                int I = I(j0Var, bVar, 0);
                if (I == -4) {
                    if (bVar.l(4)) {
                        this.f28020z = true;
                    } else {
                        bVar.f15469q = this.B;
                        bVar.q();
                        h3.a aVar = this.f28019y;
                        int i10 = y.f11361a;
                        m a10 = aVar.a(bVar);
                        if (a10 != null) {
                            ArrayList arrayList = new ArrayList(a10.f4174a.length);
                            J(a10, arrayList);
                            if (!arrayList.isEmpty()) {
                                this.C = new m(K(bVar.f4392e), (m.b[]) arrayList.toArray(new m.b[0]));
                            }
                        }
                    }
                } else if (I == -5) {
                    i iVar = (i) j0Var.f15337c;
                    iVar.getClass();
                    this.B = iVar.f3976x;
                }
            }
            m mVar = this.C;
            if (mVar != null && mVar.f4175b <= K(j10)) {
                m mVar2 = this.C;
                Handler handler = this.f28017w;
                if (handler != null) {
                    handler.obtainMessage(0, mVar2).sendToTarget();
                } else {
                    this.f28016v.k(mVar2);
                }
                this.C = null;
                z10 = true;
            } else {
                z10 = false;
            }
            if (this.f28020z && this.C == null) {
                this.A = true;
            }
        }
    }
}
