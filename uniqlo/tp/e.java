package tp;

import aj.t;
import io.grpc.h;
import mp.l0;

/* compiled from: GracefulSwitchLoadBalancer.java */
/* loaded from: classes2.dex */
public final class e extends tp.b {

    /* renamed from: o, reason: collision with root package name */
    public static final b f31813o = new b();

    /* renamed from: f, reason: collision with root package name */
    public final a f31814f;

    /* renamed from: g, reason: collision with root package name */
    public final h.e f31815g;
    public h.c h;

    /* renamed from: i, reason: collision with root package name */
    public io.grpc.h f31816i;

    /* renamed from: j, reason: collision with root package name */
    public h.c f31817j;

    /* renamed from: k, reason: collision with root package name */
    public io.grpc.h f31818k;

    /* renamed from: l, reason: collision with root package name */
    public mp.l f31819l;

    /* renamed from: m, reason: collision with root package name */
    public h.j f31820m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f31821n;

    /* compiled from: GracefulSwitchLoadBalancer.java */
    /* loaded from: classes2.dex */
    public class b extends h.j {
        @Override // io.grpc.h.j
        public final h.f a(h.g gVar) {
            return h.f.f17227e;
        }

        public final String toString() {
            return "BUFFER_PICKER";
        }
    }

    public e(c cVar) {
        a aVar = new a();
        this.f31814f = aVar;
        this.f31816i = aVar;
        this.f31818k = aVar;
        this.f31815g = cVar;
    }

    @Override // io.grpc.h
    public final void f() {
        this.f31818k.f();
        this.f31816i.f();
    }

    @Override // tp.b
    public final io.grpc.h g() {
        io.grpc.h hVar = this.f31818k;
        if (hVar == this.f31814f) {
            return this.f31816i;
        }
        return hVar;
    }

    public final void h() {
        this.f31815g.f(this.f31819l, this.f31820m);
        this.f31816i.f();
        this.f31816i = this.f31818k;
        this.h = this.f31817j;
        this.f31818k = this.f31814f;
        this.f31817j = null;
    }

    public final void i(io.grpc.i iVar) {
        t.t(iVar, "newBalancerFactory");
        if (iVar.equals(this.f31817j)) {
            return;
        }
        this.f31818k.f();
        this.f31818k = this.f31814f;
        this.f31817j = null;
        this.f31819l = mp.l.CONNECTING;
        this.f31820m = f31813o;
        if (iVar.equals(this.h)) {
            return;
        }
        f fVar = new f(this);
        io.grpc.h a10 = iVar.a(fVar);
        fVar.f31823a = a10;
        this.f31818k = a10;
        this.f31817j = iVar;
        if (!this.f31821n) {
            h();
        }
    }

    /* compiled from: GracefulSwitchLoadBalancer.java */
    /* loaded from: classes2.dex */
    public class a extends io.grpc.h {
        public a() {
        }

        @Override // io.grpc.h
        public final void c(l0 l0Var) {
            e.this.f31815g.f(mp.l.TRANSIENT_FAILURE, new h.d(h.f.a(l0Var)));
        }

        @Override // io.grpc.h
        public final void d(h.C0244h c0244h) {
            throw new IllegalStateException("GracefulSwitchLoadBalancer must switch to a load balancing policy before handling ResolvedAddresses");
        }

        @Override // io.grpc.h
        public final void f() {
        }
    }
}
