package np;

import io.grpc.b;
import io.grpc.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import np.n2;
import np.p1;

/* compiled from: ManagedChannelImpl.java */
/* loaded from: classes2.dex */
public final class t1<ReqT> extends n2<ReqT> {
    public final /* synthetic */ mp.g0 M;
    public final /* synthetic */ io.grpc.b N;
    public final /* synthetic */ mp.n O;
    public final /* synthetic */ p1.d P;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public t1(p1.d dVar, mp.g0 g0Var, mp.f0 f0Var, io.grpc.b bVar, p2 p2Var, x0 x0Var, mp.n nVar) {
        super(g0Var, f0Var, r4, r5, r7, r1 == null ? r3.h : r1, r3.f25128f.q0(), p2Var, x0Var, dVar.f25148a);
        this.P = dVar;
        this.M = g0Var;
        this.N = bVar;
        this.O = nVar;
        p1 p1Var = p1.this;
        n2.s sVar = p1Var.U;
        long j10 = p1Var.V;
        long j11 = p1Var.W;
        Executor executor = bVar.f17181b;
    }

    @Override // np.n2
    public final s r(mp.f0 f0Var, n2.n nVar, int i10, boolean z10) {
        io.grpc.b bVar = this.N;
        bVar.getClass();
        List<c.a> list = bVar.f17186g;
        ArrayList arrayList = new ArrayList(list.size() + 1);
        arrayList.addAll(list);
        arrayList.add(nVar);
        b.a b9 = io.grpc.b.b(bVar);
        b9.f17195g = Collections.unmodifiableList(arrayList);
        io.grpc.b bVar2 = new io.grpc.b(b9);
        io.grpc.c[] c10 = v0.c(bVar2, f0Var, i10, z10);
        mp.g0<?, ?> g0Var = this.M;
        u a10 = this.P.a(new h2(g0Var, f0Var, bVar2));
        mp.n nVar2 = this.O;
        mp.n a11 = nVar2.a();
        try {
            return a10.c(g0Var, f0Var, bVar2, c10);
        } finally {
            nVar2.c(a11);
        }
    }

    @Override // np.n2
    public final void t() {
        mp.l0 l0Var;
        p1.p pVar = p1.this.F;
        synchronized (pVar.f25204a) {
            try {
                pVar.f25205b.remove(this);
                if (pVar.f25205b.isEmpty()) {
                    l0Var = pVar.f25206c;
                    pVar.f25205b = new HashSet();
                } else {
                    l0Var = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (l0Var != null) {
            p1.this.E.h(l0Var);
        }
    }

    @Override // np.n2
    public final mp.l0 w() {
        p1.p pVar = p1.this.F;
        synchronized (pVar.f25204a) {
            mp.l0 l0Var = pVar.f25206c;
            if (l0Var == null) {
                pVar.f25205b.add(this);
                return null;
            }
            return l0Var;
        }
    }
}
