package tp;

import aj.t;
import io.grpc.a;
import io.grpc.h;
import java.util.IdentityHashMap;
import java.util.Map;
import mp.m;

/* compiled from: HealthProducerHelper.java */
/* loaded from: classes2.dex */
public final class g extends c {

    /* renamed from: a, reason: collision with root package name */
    public final h.e f31825a;

    /* compiled from: HealthProducerHelper.java */
    /* loaded from: classes2.dex */
    public static final class a extends d {

        /* renamed from: a, reason: collision with root package name */
        public final h.i f31826a;

        /* renamed from: b, reason: collision with root package name */
        public final h.k f31827b;

        /* compiled from: HealthProducerHelper.java */
        /* renamed from: tp.g$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class C0447a implements h.k {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ h.k f31828a;

            public C0447a(h.k kVar) {
                this.f31828a = kVar;
            }

            @Override // io.grpc.h.k
            public final void a(m mVar) {
                this.f31828a.a(mVar);
                a.this.f31827b.a(mVar);
            }
        }

        public a(h.i iVar, h.k kVar) {
            t.t(iVar, "delegate");
            this.f31826a = iVar;
            t.t(kVar, "healthListener");
            this.f31827b = kVar;
        }

        @Override // io.grpc.h.i
        public final io.grpc.a c() {
            io.grpc.a c10 = this.f31826a.c();
            c10.getClass();
            a.b<Boolean> bVar = io.grpc.h.f17216d;
            Boolean bool = Boolean.TRUE;
            IdentityHashMap identityHashMap = new IdentityHashMap(1);
            identityHashMap.put(bVar, bool);
            for (Map.Entry<a.b<?>, Object> entry : c10.f17175a.entrySet()) {
                if (!identityHashMap.containsKey(entry.getKey())) {
                    identityHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            return new io.grpc.a(identityHashMap);
        }

        @Override // io.grpc.h.i
        public final void h(h.k kVar) {
            this.f31826a.h(new C0447a(kVar));
        }

        @Override // tp.d
        public final h.i j() {
            return this.f31826a;
        }
    }

    public g(h.e eVar) {
        t.t(eVar, "helper");
        this.f31825a = eVar;
    }

    @Override // tp.c, io.grpc.h.e
    public final h.i a(h.b bVar) {
        boolean z10;
        a.b<Map<String, ?>> bVar2 = io.grpc.h.f17214b;
        h.k kVar = (h.k) bVar.a();
        h.i a10 = super.a(bVar);
        if (kVar != null && a10.c().a(io.grpc.h.f17216d) == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return a10;
        }
        return new a(a10, kVar);
    }

    @Override // tp.c
    public final h.e g() {
        return this.f31825a;
    }
}
