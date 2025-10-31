package np;

import io.grpc.a;
import io.grpc.l;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;

/* compiled from: RetryingNameResolver.java */
/* loaded from: classes2.dex */
public final class r2 extends s0 {

    /* renamed from: d, reason: collision with root package name */
    public static final a.b<b> f25253d = new a.b<>("io.grpc.internal.RetryingNameResolver.RESOLUTION_RESULT_LISTENER_KEY");

    /* renamed from: b, reason: collision with root package name */
    public final q2 f25254b;

    /* renamed from: c, reason: collision with root package name */
    public final mp.o0 f25255c;

    /* compiled from: RetryingNameResolver.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            r2.this.b();
        }
    }

    /* compiled from: RetryingNameResolver.java */
    /* loaded from: classes2.dex */
    public class b {
        public b() {
        }

        public final void a(mp.l0 l0Var) {
            boolean f10 = l0Var.f();
            r2 r2Var = r2.this;
            if (f10) {
                k kVar = (k) r2Var.f25254b;
                mp.o0 o0Var = kVar.f24960b;
                o0Var.d();
                o0Var.execute(new androidx.appcompat.widget.d1(kVar, 22));
                return;
            }
            ((k) r2Var.f25254b).a(new a());
        }
    }

    /* compiled from: RetryingNameResolver.java */
    /* loaded from: classes2.dex */
    public class c extends l.d {

        /* renamed from: a, reason: collision with root package name */
        public final l.d f25258a;

        public c(l.d dVar) {
            this.f25258a = dVar;
        }

        @Override // io.grpc.l.d
        public final void a(mp.l0 l0Var) {
            this.f25258a.a(l0Var);
            r2.this.f25255c.execute(new androidx.appcompat.widget.d1(this, 23));
        }

        @Override // io.grpc.l.d
        public final void b(l.e eVar) {
            a.b<b> bVar = r2.f25253d;
            io.grpc.a aVar = eVar.f17251b;
            if (aVar.a(bVar) == null) {
                Collections.emptyList();
                io.grpc.a aVar2 = io.grpc.a.f17174b;
                aVar.getClass();
                b bVar2 = new b();
                IdentityHashMap identityHashMap = new IdentityHashMap(1);
                identityHashMap.put(bVar, bVar2);
                for (Map.Entry<a.b<?>, Object> entry : aVar.f17175a.entrySet()) {
                    if (!identityHashMap.containsKey(entry.getKey())) {
                        identityHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                this.f25258a.b(new l.e(eVar.f17250a, new io.grpc.a(identityHashMap), eVar.f17252c));
                return;
            }
            throw new IllegalStateException("RetryingNameResolver can only be used once to wrap a NameResolver");
        }
    }

    public r2(io.grpc.l lVar, k kVar, mp.o0 o0Var) {
        super(lVar);
        this.f25254b = kVar;
        this.f25255c = o0Var;
    }

    @Override // np.s0, io.grpc.l
    public final void c() {
        super.c();
        k kVar = (k) this.f25254b;
        mp.o0 o0Var = kVar.f24960b;
        o0Var.d();
        o0Var.execute(new androidx.appcompat.widget.d1(kVar, 22));
    }

    @Override // np.s0, io.grpc.l
    public final void d(l.d dVar) {
        super.d(new c(dVar));
    }
}
