package np;

import io.grpc.h;
import np.p1;

/* compiled from: AutoConfiguredLoadBalancerFactory.java */
/* loaded from: classes2.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final io.grpc.j f24908a;

    /* renamed from: b, reason: collision with root package name */
    public final String f24909b;

    /* compiled from: AutoConfiguredLoadBalancerFactory.java */
    /* loaded from: classes2.dex */
    public final class a {

        /* renamed from: a, reason: collision with root package name */
        public final h.e f24910a;

        /* renamed from: b, reason: collision with root package name */
        public io.grpc.h f24911b;

        /* renamed from: c, reason: collision with root package name */
        public io.grpc.i f24912c;

        public a(p1.j jVar) {
            this.f24910a = jVar;
            io.grpc.j jVar2 = i.this.f24908a;
            String str = i.this.f24909b;
            io.grpc.i b9 = jVar2.b(str);
            this.f24912c = b9;
            if (b9 != null) {
                this.f24911b = b9.a(jVar);
                return;
            }
            throw new IllegalStateException(a0.f.i("Could not find policy '", str, "'. Make sure its implementation is either registered to LoadBalancerRegistry or included in META-INF/services/io.grpc.LoadBalancerProvider from your jar files."));
        }
    }

    /* compiled from: AutoConfiguredLoadBalancerFactory.java */
    /* loaded from: classes2.dex */
    public static final class b extends h.j {
        @Override // io.grpc.h.j
        public final h.f a(h.g gVar) {
            return h.f.f17227e;
        }

        public final String toString() {
            return wd.h.b(b.class).toString();
        }
    }

    /* compiled from: AutoConfiguredLoadBalancerFactory.java */
    /* loaded from: classes2.dex */
    public static final class c extends h.j {

        /* renamed from: a, reason: collision with root package name */
        public final mp.l0 f24914a;

        public c(mp.l0 l0Var) {
            this.f24914a = l0Var;
        }

        @Override // io.grpc.h.j
        public final h.f a(h.g gVar) {
            return h.f.a(this.f24914a);
        }
    }

    /* compiled from: AutoConfiguredLoadBalancerFactory.java */
    /* loaded from: classes2.dex */
    public static final class e extends Exception {
        public e(String str) {
            super(str);
        }
    }

    public i(String str) {
        io.grpc.j a10 = io.grpc.j.a();
        aj.t.t(a10, "registry");
        this.f24908a = a10;
        aj.t.t(str, "defaultPolicy");
        this.f24909b = str;
    }

    public static io.grpc.i a(i iVar, String str) {
        io.grpc.i b9 = iVar.f24908a.b(str);
        if (b9 != null) {
            return b9;
        }
        throw new e(a0.f.i("Trying to load '", str, "' because using default policy, but it's unavailable"));
    }

    /* compiled from: AutoConfiguredLoadBalancerFactory.java */
    /* loaded from: classes2.dex */
    public static final class d extends io.grpc.h {
        @Override // io.grpc.h
        public final mp.l0 a(h.C0244h c0244h) {
            return mp.l0.f23500e;
        }

        @Override // io.grpc.h
        public final void f() {
        }

        @Override // io.grpc.h
        public final void c(mp.l0 l0Var) {
        }

        @Override // io.grpc.h
        @Deprecated
        public final void d(h.C0244h c0244h) {
        }
    }
}
