package sp;

import aj.t;
import mp.d;
import mp.e;
import mp.f0;
import mp.g0;
import mp.s;

/* compiled from: MetadataUtils.java */
/* loaded from: classes2.dex */
public final class d implements e {

    /* renamed from: a, reason: collision with root package name */
    public final f0 f31322a;

    /* compiled from: MetadataUtils.java */
    /* loaded from: classes2.dex */
    public final class a<ReqT, RespT> extends s.a<ReqT, RespT> {
        public a(mp.d<ReqT, RespT> dVar) {
            super(dVar);
        }

        @Override // mp.d
        public final void e(d.a<RespT> aVar, f0 f0Var) {
            f0Var.d(d.this.f31322a);
            this.f23550a.e(aVar, f0Var);
        }
    }

    public d(f0 f0Var) {
        t.t(f0Var, "extraHeaders");
        this.f31322a = f0Var;
    }

    @Override // mp.e
    public final a a(g0 g0Var, io.grpc.b bVar, mp.b bVar2) {
        return new a(bVar2.b(g0Var, bVar));
    }
}
