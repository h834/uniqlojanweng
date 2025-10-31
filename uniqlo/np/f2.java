package np;

import io.grpc.h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;
import wd.h;

/* compiled from: PickFirstLoadBalancer.java */
/* loaded from: classes2.dex */
public final class f2 extends io.grpc.h {

    /* renamed from: f, reason: collision with root package name */
    public final h.e f24826f;

    /* renamed from: g, reason: collision with root package name */
    public h.i f24827g;
    public mp.l h = mp.l.IDLE;

    /* compiled from: PickFirstLoadBalancer.java */
    /* loaded from: classes2.dex */
    public class a implements h.k {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h.i f24828a;

        public a(h.i iVar) {
            this.f24828a = iVar;
        }

        @Override // io.grpc.h.k
        public final void a(mp.m mVar) {
            h.j eVar;
            h.j jVar;
            f2 f2Var = f2.this;
            f2Var.getClass();
            mp.l lVar = mVar.f23515a;
            if (lVar != mp.l.SHUTDOWN) {
                mp.l lVar2 = mp.l.TRANSIENT_FAILURE;
                h.e eVar2 = f2Var.f24826f;
                if (lVar == lVar2 || lVar == mp.l.IDLE) {
                    eVar2.e();
                }
                if (f2Var.h == lVar2) {
                    if (lVar != mp.l.CONNECTING) {
                        if (lVar == mp.l.IDLE) {
                            f2Var.e();
                            return;
                        }
                    } else {
                        return;
                    }
                }
                int i10 = b.f24830a[lVar.ordinal()];
                h.i iVar = this.f24828a;
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            if (i10 == 4) {
                                jVar = new d(h.f.a(mVar.f23516b));
                            } else {
                                throw new IllegalArgumentException("Unsupported state:" + lVar);
                            }
                        } else {
                            eVar = new d(h.f.b(iVar, null));
                        }
                    } else {
                        jVar = new d(h.f.f17227e);
                    }
                    f2Var.h = lVar;
                    eVar2.f(lVar, jVar);
                }
                eVar = new e(iVar);
                jVar = eVar;
                f2Var.h = lVar;
                eVar2.f(lVar, jVar);
            }
        }
    }

    /* compiled from: PickFirstLoadBalancer.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f24830a;

        static {
            int[] iArr = new int[mp.l.values().length];
            f24830a = iArr;
            try {
                iArr[mp.l.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24830a[mp.l.CONNECTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24830a[mp.l.READY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24830a[mp.l.TRANSIENT_FAILURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: PickFirstLoadBalancer.java */
    /* loaded from: classes2.dex */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public final Boolean f24831a;

        /* renamed from: b, reason: collision with root package name */
        public final Long f24832b = null;

        public c(Boolean bool) {
            this.f24831a = bool;
        }
    }

    /* compiled from: PickFirstLoadBalancer.java */
    /* loaded from: classes2.dex */
    public static final class d extends h.j {

        /* renamed from: a, reason: collision with root package name */
        public final h.f f24833a;

        public d(h.f fVar) {
            aj.t.t(fVar, "result");
            this.f24833a = fVar;
        }

        @Override // io.grpc.h.j
        public final h.f a(h.g gVar) {
            return this.f24833a;
        }

        public final String toString() {
            h.a aVar = new h.a(d.class.getSimpleName());
            aVar.b(this.f24833a, "result");
            return aVar.toString();
        }
    }

    /* compiled from: PickFirstLoadBalancer.java */
    /* loaded from: classes2.dex */
    public final class e extends h.j {

        /* renamed from: a, reason: collision with root package name */
        public final h.i f24834a;

        /* renamed from: b, reason: collision with root package name */
        public final AtomicBoolean f24835b = new AtomicBoolean(false);

        /* compiled from: PickFirstLoadBalancer.java */
        /* loaded from: classes2.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                e.this.f24834a.f();
            }
        }

        public e(h.i iVar) {
            aj.t.t(iVar, "subchannel");
            this.f24834a = iVar;
        }

        @Override // io.grpc.h.j
        public final h.f a(h.g gVar) {
            if (this.f24835b.compareAndSet(false, true)) {
                f2.this.f24826f.d().execute(new a());
            }
            return h.f.f17227e;
        }
    }

    public f2(h.e eVar) {
        aj.t.t(eVar, "helper");
        this.f24826f = eVar;
    }

    @Override // io.grpc.h
    public final mp.l0 a(h.C0244h c0244h) {
        c cVar;
        Boolean bool;
        Random random;
        List<io.grpc.d> list = c0244h.f17232a;
        if (list.isEmpty()) {
            mp.l0 h = mp.l0.f23508n.h("NameResolver returned no usable address. addrs=" + list + ", attrs=" + c0244h.f17233b);
            c(h);
            return h;
        }
        Object obj = c0244h.f17234c;
        if ((obj instanceof c) && (bool = (cVar = (c) obj).f24831a) != null && bool.booleanValue()) {
            ArrayList arrayList = new ArrayList(list);
            Long l10 = cVar.f24832b;
            if (l10 != null) {
                random = new Random(l10.longValue());
            } else {
                random = new Random();
            }
            Collections.shuffle(arrayList, random);
            list = arrayList;
        }
        h.i iVar = this.f24827g;
        if (iVar == null) {
            h.b.a aVar = new h.b.a();
            aVar.b(list);
            h.b bVar = new h.b(aVar.f17222a, aVar.f17223b, aVar.f17224c);
            h.e eVar = this.f24826f;
            h.i a10 = eVar.a(bVar);
            a10.h(new a(a10));
            this.f24827g = a10;
            mp.l lVar = mp.l.CONNECTING;
            d dVar = new d(h.f.b(a10, null));
            this.h = lVar;
            eVar.f(lVar, dVar);
            a10.f();
        } else {
            iVar.i(list);
        }
        return mp.l0.f23500e;
    }

    @Override // io.grpc.h
    public final void c(mp.l0 l0Var) {
        h.i iVar = this.f24827g;
        if (iVar != null) {
            iVar.g();
            this.f24827g = null;
        }
        mp.l lVar = mp.l.TRANSIENT_FAILURE;
        d dVar = new d(h.f.a(l0Var));
        this.h = lVar;
        this.f24826f.f(lVar, dVar);
    }

    @Override // io.grpc.h
    public final void e() {
        h.i iVar = this.f24827g;
        if (iVar != null) {
            iVar.f();
        }
    }

    @Override // io.grpc.h
    public final void f() {
        h.i iVar = this.f24827g;
        if (iVar != null) {
            iVar.g();
        }
    }
}
