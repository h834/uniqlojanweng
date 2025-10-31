package np;

/* compiled from: ManagedClientTransport.java */
/* loaded from: classes2.dex */
public interface y1 extends u {
    void d(mp.l0 l0Var);

    Runnable f(a aVar);

    void h(mp.l0 l0Var);

    /* compiled from: ManagedClientTransport.java */
    /* loaded from: classes2.dex */
    public interface a {
        void b();

        void c();

        void d(boolean z10);

        void e(mp.l0 l0Var);

        default io.grpc.a a(io.grpc.a aVar) {
            return aVar;
        }
    }
}
