package mp;

/* compiled from: ForwardingClientCall.java */
/* loaded from: classes2.dex */
public abstract class s<ReqT, RespT> extends h0<ReqT, RespT> {

    /* compiled from: ForwardingClientCall.java */
    /* loaded from: classes2.dex */
    public static abstract class a<ReqT, RespT> extends s<ReqT, RespT> {

        /* renamed from: a, reason: collision with root package name */
        public final d<ReqT, RespT> f23550a;

        public a(d<ReqT, RespT> dVar) {
            this.f23550a = dVar;
        }

        @Override // mp.h0
        public final d<ReqT, RespT> f() {
            return this.f23550a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mp.d
    public final void d(ReqT reqt) {
        f().d(reqt);
    }
}
