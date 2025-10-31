package np;

import np.t;

/* compiled from: FailingClientStream.java */
/* loaded from: classes2.dex */
public final class l0 extends a7.g {
    public boolean K;
    public final mp.l0 L;
    public final t.a M;
    public final io.grpc.c[] N;

    public l0(mp.l0 l0Var, io.grpc.c[] cVarArr) {
        this(l0Var, t.a.PROCESSED, cVarArr);
    }

    @Override // a7.g, np.s
    public final void u(yb.x1 x1Var) {
        x1Var.g(this.L, "error");
        x1Var.g(this.M, "progress");
    }

    @Override // a7.g, np.s
    public final void v(t tVar) {
        aj.t.D("already started", !this.K);
        this.K = true;
        io.grpc.c[] cVarArr = this.N;
        int length = cVarArr.length;
        int i10 = 0;
        while (true) {
            mp.l0 l0Var = this.L;
            if (i10 < length) {
                cVarArr[i10].c0(l0Var);
                i10++;
            } else {
                tVar.c(l0Var, this.M, new mp.f0());
                return;
            }
        }
    }

    public l0(mp.l0 l0Var, t.a aVar, io.grpc.c[] cVarArr) {
        aj.t.n("error must not be OK", !l0Var.f());
        this.L = l0Var;
        this.M = aVar;
        this.N = cVarArr;
    }
}
