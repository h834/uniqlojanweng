package tp;

import aj.t;
import io.grpc.a;
import io.grpc.c;
import io.grpc.h;
import java.lang.reflect.Array;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import mp.c;
import mp.f0;
import mp.l0;
import mp.m;
import mp.n0;
import mp.o0;
import np.d3;
import np.v2;
import xd.p;
import xd.t;

/* compiled from: OutlierDetectionLoadBalancer.java */
/* loaded from: classes2.dex */
public final class i extends io.grpc.h {

    /* renamed from: n, reason: collision with root package name */
    public static final a.b<a> f31847n = new a.b<>("addressTrackerKey");

    /* renamed from: f, reason: collision with root package name */
    public final b f31848f;

    /* renamed from: g, reason: collision with root package name */
    public final o0 f31849g;
    public final tp.e h;

    /* renamed from: i, reason: collision with root package name */
    public final d3 f31850i;

    /* renamed from: j, reason: collision with root package name */
    public final ScheduledExecutorService f31851j;

    /* renamed from: k, reason: collision with root package name */
    public o0.b f31852k;

    /* renamed from: l, reason: collision with root package name */
    public Long f31853l;

    /* renamed from: m, reason: collision with root package name */
    public final mp.c f31854m;

    /* compiled from: OutlierDetectionLoadBalancer.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public f f31855a;

        /* renamed from: d, reason: collision with root package name */
        public Long f31858d;

        /* renamed from: e, reason: collision with root package name */
        public int f31859e;

        /* renamed from: b, reason: collision with root package name */
        public volatile C0448a f31856b = new C0448a();

        /* renamed from: c, reason: collision with root package name */
        public C0448a f31857c = new C0448a();

        /* renamed from: f, reason: collision with root package name */
        public final HashSet f31860f = new HashSet();

        /* compiled from: OutlierDetectionLoadBalancer.java */
        /* renamed from: tp.i$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static class C0448a {

            /* renamed from: a, reason: collision with root package name */
            public final AtomicLong f31861a = new AtomicLong();

            /* renamed from: b, reason: collision with root package name */
            public final AtomicLong f31862b = new AtomicLong();
        }

        public a(f fVar) {
            this.f31855a = fVar;
        }

        public final void a(h hVar) {
            if (e() && !hVar.f31894c) {
                hVar.k();
            } else if (!e() && hVar.f31894c) {
                hVar.f31894c = false;
                m mVar = hVar.f31895d;
                if (mVar != null) {
                    hVar.f31896e.a(mVar);
                    hVar.f31897f.b(c.a.INFO, "Subchannel unejected: {0}", hVar);
                }
            }
            hVar.f31893b = this;
            this.f31860f.add(hVar);
        }

        public final void b(long j10) {
            this.f31858d = Long.valueOf(j10);
            this.f31859e++;
            Iterator it = this.f31860f.iterator();
            while (it.hasNext()) {
                ((h) it.next()).k();
            }
        }

        public final long c() {
            return this.f31857c.f31862b.get() + this.f31857c.f31861a.get();
        }

        public final void d(boolean z10) {
            f fVar = this.f31855a;
            if (fVar.f31875e == null && fVar.f31876f == null) {
                return;
            }
            if (z10) {
                this.f31856b.f31861a.getAndIncrement();
            } else {
                this.f31856b.f31862b.getAndIncrement();
            }
        }

        public final boolean e() {
            if (this.f31858d != null) {
                return true;
            }
            return false;
        }

        public final void f() {
            boolean z10;
            if (this.f31858d != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            t.D("not currently ejected", z10);
            this.f31858d = null;
            Iterator it = this.f31860f.iterator();
            while (it.hasNext()) {
                h hVar = (h) it.next();
                hVar.f31894c = false;
                m mVar = hVar.f31895d;
                if (mVar != null) {
                    hVar.f31896e.a(mVar);
                    hVar.f31897f.b(c.a.INFO, "Subchannel unejected: {0}", hVar);
                }
            }
        }

        public final String toString() {
            return "AddressTracker{subchannels=" + this.f31860f + '}';
        }
    }

    /* compiled from: OutlierDetectionLoadBalancer.java */
    /* loaded from: classes2.dex */
    public static class b extends p<SocketAddress, a> {

        /* renamed from: a, reason: collision with root package name */
        public final HashMap f31863a = new HashMap();

        @Override // xd.q
        public final Object a() {
            return this.f31863a;
        }

        @Override // xd.p
        public final Map<SocketAddress, a> d() {
            return this.f31863a;
        }

        public final double e() {
            HashMap hashMap = this.f31863a;
            if (hashMap.isEmpty()) {
                return 0.0d;
            }
            Iterator it = hashMap.values().iterator();
            int i10 = 0;
            int i11 = 0;
            while (it.hasNext()) {
                i11++;
                if (((a) it.next()).e()) {
                    i10++;
                }
            }
            return (i10 / i11) * 100.0d;
        }
    }

    /* compiled from: OutlierDetectionLoadBalancer.java */
    /* loaded from: classes2.dex */
    public class c extends tp.c {

        /* renamed from: a, reason: collision with root package name */
        public final tp.g f31864a;

        public c(h.e eVar) {
            this.f31864a = new tp.g(eVar);
        }

        @Override // tp.c, io.grpc.h.e
        public final h.i a(h.b bVar) {
            i iVar = i.this;
            h hVar = new h(bVar, this.f31864a);
            List<io.grpc.d> list = bVar.f17219a;
            if (i.g(list) && iVar.f31848f.containsKey(list.get(0).f17204a.get(0))) {
                a aVar = iVar.f31848f.get(list.get(0).f17204a.get(0));
                aVar.a(hVar);
                if (aVar.f31858d != null) {
                    hVar.k();
                }
            }
            return hVar;
        }

        @Override // tp.c, io.grpc.h.e
        public final void f(mp.l lVar, h.j jVar) {
            this.f31864a.f(lVar, new g(jVar));
        }

        @Override // tp.c
        public final h.e g() {
            return this.f31864a;
        }
    }

    /* compiled from: OutlierDetectionLoadBalancer.java */
    /* loaded from: classes2.dex */
    public class d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final f f31866a;

        /* renamed from: b, reason: collision with root package name */
        public final mp.c f31867b;

        public d(f fVar, mp.c cVar) {
            this.f31866a = fVar;
            this.f31867b = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z10;
            i iVar = i.this;
            iVar.f31853l = Long.valueOf(iVar.f31850i.a());
            for (a aVar : i.this.f31848f.f31863a.values()) {
                a.C0448a c0448a = aVar.f31857c;
                c0448a.f31861a.set(0L);
                c0448a.f31862b.set(0L);
                a.C0448a c0448a2 = aVar.f31856b;
                aVar.f31856b = aVar.f31857c;
                aVar.f31857c = c0448a2;
            }
            f fVar = this.f31866a;
            mp.c cVar = this.f31867b;
            t.b bVar = xd.t.f35504b;
            t.a aVar2 = new t.a();
            if (fVar.f31875e != null) {
                aVar2.b(new j(fVar, cVar));
            }
            if (fVar.f31876f != null) {
                aVar2.b(new e(fVar, cVar));
            }
            t.b listIterator = aVar2.e().listIterator(0);
            while (listIterator.hasNext()) {
                InterfaceC0450i interfaceC0450i = (InterfaceC0450i) listIterator.next();
                i iVar2 = i.this;
                interfaceC0450i.a(iVar2.f31848f, iVar2.f31853l.longValue());
            }
            i iVar3 = i.this;
            b bVar2 = iVar3.f31848f;
            Long l10 = iVar3.f31853l;
            for (a aVar3 : bVar2.f31863a.values()) {
                if (!aVar3.e()) {
                    int i10 = aVar3.f31859e;
                    aVar3.f31859e = i10 == 0 ? 0 : i10 - 1;
                }
                if (aVar3.e()) {
                    if (l10.longValue() > Math.min(aVar3.f31855a.f31872b.longValue() * aVar3.f31859e, Math.max(aVar3.f31855a.f31872b.longValue(), aVar3.f31855a.f31873c.longValue())) + aVar3.f31858d.longValue()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        aVar3.f();
                    }
                }
            }
        }
    }

    /* compiled from: OutlierDetectionLoadBalancer.java */
    /* loaded from: classes2.dex */
    public static class e implements InterfaceC0450i {

        /* renamed from: a, reason: collision with root package name */
        public final f f31869a;

        /* renamed from: b, reason: collision with root package name */
        public final mp.c f31870b;

        public e(f fVar, mp.c cVar) {
            this.f31869a = fVar;
            this.f31870b = cVar;
        }

        @Override // tp.i.InterfaceC0450i
        public final void a(b bVar, long j10) {
            f fVar = this.f31869a;
            ArrayList h = i.h(bVar, fVar.f31876f.f31881d.intValue());
            int size = h.size();
            f.a aVar = fVar.f31876f;
            if (size >= aVar.f31880c.intValue() && h.size() != 0) {
                Iterator it = h.iterator();
                while (it.hasNext()) {
                    a aVar2 = (a) it.next();
                    if (bVar.e() >= fVar.f31874d.intValue()) {
                        return;
                    }
                    if (aVar2.c() >= aVar.f31881d.intValue() && aVar2.f31857c.f31862b.get() / aVar2.c() > aVar.f31878a.intValue() / 100.0d) {
                        this.f31870b.b(c.a.DEBUG, "FailurePercentage algorithm detected outlier: {0}, failureRate={1}", aVar2, Double.valueOf(aVar2.f31857c.f31862b.get() / aVar2.c()));
                        if (new Random().nextInt(100) < aVar.f31879b.intValue()) {
                            aVar2.b(j10);
                        }
                    }
                }
            }
        }
    }

    /* compiled from: OutlierDetectionLoadBalancer.java */
    /* loaded from: classes2.dex */
    public static final class f {

        /* renamed from: a, reason: collision with root package name */
        public final Long f31871a;

        /* renamed from: b, reason: collision with root package name */
        public final Long f31872b;

        /* renamed from: c, reason: collision with root package name */
        public final Long f31873c;

        /* renamed from: d, reason: collision with root package name */
        public final Integer f31874d;

        /* renamed from: e, reason: collision with root package name */
        public final b f31875e;

        /* renamed from: f, reason: collision with root package name */
        public final a f31876f;

        /* renamed from: g, reason: collision with root package name */
        public final v2.b f31877g;

        /* compiled from: OutlierDetectionLoadBalancer.java */
        /* loaded from: classes2.dex */
        public static class a {

            /* renamed from: a, reason: collision with root package name */
            public final Integer f31878a;

            /* renamed from: b, reason: collision with root package name */
            public final Integer f31879b;

            /* renamed from: c, reason: collision with root package name */
            public final Integer f31880c;

            /* renamed from: d, reason: collision with root package name */
            public final Integer f31881d;

            public a(Integer num, Integer num2, Integer num3, Integer num4) {
                this.f31878a = num;
                this.f31879b = num2;
                this.f31880c = num3;
                this.f31881d = num4;
            }
        }

        /* compiled from: OutlierDetectionLoadBalancer.java */
        /* loaded from: classes2.dex */
        public static class b {

            /* renamed from: a, reason: collision with root package name */
            public final Integer f31882a;

            /* renamed from: b, reason: collision with root package name */
            public final Integer f31883b;

            /* renamed from: c, reason: collision with root package name */
            public final Integer f31884c;

            /* renamed from: d, reason: collision with root package name */
            public final Integer f31885d;

            public b(Integer num, Integer num2, Integer num3, Integer num4) {
                this.f31882a = num;
                this.f31883b = num2;
                this.f31884c = num3;
                this.f31885d = num4;
            }
        }

        public f(Long l10, Long l11, Long l12, Integer num, b bVar, a aVar, v2.b bVar2) {
            this.f31871a = l10;
            this.f31872b = l11;
            this.f31873c = l12;
            this.f31874d = num;
            this.f31875e = bVar;
            this.f31876f = aVar;
            this.f31877g = bVar2;
        }
    }

    /* compiled from: OutlierDetectionLoadBalancer.java */
    /* loaded from: classes2.dex */
    public class g extends h.j {

        /* renamed from: a, reason: collision with root package name */
        public final h.j f31886a;

        /* compiled from: OutlierDetectionLoadBalancer.java */
        /* loaded from: classes2.dex */
        public class a extends c.a {

            /* renamed from: a, reason: collision with root package name */
            public final a f31887a;

            /* renamed from: b, reason: collision with root package name */
            public final c.a f31888b;

            /* compiled from: OutlierDetectionLoadBalancer.java */
            /* renamed from: tp.i$g$a$a, reason: collision with other inner class name */
            /* loaded from: classes2.dex */
            public class C0449a extends tp.a {

                /* renamed from: c, reason: collision with root package name */
                public final /* synthetic */ io.grpc.c f31889c;

                public C0449a(io.grpc.c cVar) {
                    this.f31889c = cVar;
                }

                @Override // androidx.datastore.preferences.protobuf.f
                public final void c0(l0 l0Var) {
                    a.this.f31887a.d(l0Var.f());
                    this.f31889c.c0(l0Var);
                }
            }

            /* compiled from: OutlierDetectionLoadBalancer.java */
            /* loaded from: classes2.dex */
            public class b extends io.grpc.c {
                public b() {
                }

                @Override // androidx.datastore.preferences.protobuf.f
                public final void c0(l0 l0Var) {
                    a.this.f31887a.d(l0Var.f());
                }
            }

            public a(a aVar, c.a aVar2) {
                this.f31887a = aVar;
                this.f31888b = aVar2;
            }

            @Override // io.grpc.c.a
            public final io.grpc.c a(c.b bVar, f0 f0Var) {
                c.a aVar = this.f31888b;
                if (aVar != null) {
                    return new C0449a(aVar.a(bVar, f0Var));
                }
                return new b();
            }
        }

        public g(h.j jVar) {
            this.f31886a = jVar;
        }

        @Override // io.grpc.h.j
        public final h.f a(h.g gVar) {
            h.f a10 = this.f31886a.a(gVar);
            h.i iVar = a10.f17228a;
            if (iVar != null) {
                return h.f.b(iVar, new a((a) iVar.c().a(i.f31847n), a10.f17229b));
            }
            return a10;
        }
    }

    /* compiled from: OutlierDetectionLoadBalancer.java */
    /* loaded from: classes2.dex */
    public class h extends tp.d {

        /* renamed from: a, reason: collision with root package name */
        public final h.i f31892a;

        /* renamed from: b, reason: collision with root package name */
        public a f31893b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f31894c;

        /* renamed from: d, reason: collision with root package name */
        public m f31895d;

        /* renamed from: e, reason: collision with root package name */
        public h.k f31896e;

        /* renamed from: f, reason: collision with root package name */
        public final mp.c f31897f;

        /* compiled from: OutlierDetectionLoadBalancer.java */
        /* loaded from: classes2.dex */
        public class a implements h.k {

            /* renamed from: a, reason: collision with root package name */
            public final h.k f31899a;

            public a(h.k kVar) {
                this.f31899a = kVar;
            }

            @Override // io.grpc.h.k
            public final void a(m mVar) {
                h hVar = h.this;
                hVar.f31895d = mVar;
                if (!hVar.f31894c) {
                    this.f31899a.a(mVar);
                }
            }
        }

        public h(h.b bVar, tp.g gVar) {
            a.b<Map<String, ?>> bVar2 = io.grpc.h.f17214b;
            h.k kVar = (h.k) bVar.a();
            if (kVar != null) {
                this.f31896e = kVar;
                a aVar = new a(kVar);
                h.b.a aVar2 = new h.b.a();
                aVar2.b(bVar.f17219a);
                io.grpc.a aVar3 = bVar.f17220b;
                aj.t.t(aVar3, "attrs");
                aVar2.f17223b = aVar3;
                Object[][] objArr = bVar.f17221c;
                Object[][] objArr2 = (Object[][]) Array.newInstance((Class<?>) Object.class, objArr.length, 2);
                aVar2.f17224c = objArr2;
                System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
                aVar2.a(aVar);
                this.f31892a = gVar.a(new h.b(aVar2.f17222a, aVar2.f17223b, aVar2.f17224c));
            } else {
                this.f31892a = gVar.a(bVar);
            }
            this.f31897f = this.f31892a.d();
        }

        @Override // io.grpc.h.i
        public final io.grpc.a c() {
            a aVar = this.f31893b;
            h.i iVar = this.f31892a;
            if (aVar != null) {
                io.grpc.a c10 = iVar.c();
                c10.getClass();
                a.b<a> bVar = i.f31847n;
                a aVar2 = this.f31893b;
                IdentityHashMap identityHashMap = new IdentityHashMap(1);
                identityHashMap.put(bVar, aVar2);
                for (Map.Entry<a.b<?>, Object> entry : c10.f17175a.entrySet()) {
                    if (!identityHashMap.containsKey(entry.getKey())) {
                        identityHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                return new io.grpc.a(identityHashMap);
            }
            return iVar.c();
        }

        @Override // tp.d, io.grpc.h.i
        public final void g() {
            a aVar = this.f31893b;
            if (aVar != null) {
                this.f31893b = null;
                aVar.f31860f.remove(this);
            }
            super.g();
        }

        @Override // io.grpc.h.i
        public final void h(h.k kVar) {
            if (this.f31896e != null) {
                j().h(kVar);
                return;
            }
            this.f31896e = kVar;
            j().h(new a(kVar));
        }

        @Override // tp.d, io.grpc.h.i
        public final void i(List<io.grpc.d> list) {
            boolean g4 = i.g(b());
            i iVar = i.this;
            if (g4 && i.g(list)) {
                if (iVar.f31848f.containsValue(this.f31893b)) {
                    a aVar = this.f31893b;
                    aVar.getClass();
                    this.f31893b = null;
                    aVar.f31860f.remove(this);
                }
                SocketAddress socketAddress = list.get(0).f17204a.get(0);
                if (iVar.f31848f.containsKey(socketAddress)) {
                    iVar.f31848f.get(socketAddress).a(this);
                }
            } else if (i.g(b()) && !i.g(list)) {
                if (iVar.f31848f.containsKey(a().f17204a.get(0))) {
                    a aVar2 = iVar.f31848f.get(a().f17204a.get(0));
                    aVar2.getClass();
                    this.f31893b = null;
                    aVar2.f31860f.remove(this);
                    a.C0448a c0448a = aVar2.f31856b;
                    c0448a.f31861a.set(0L);
                    c0448a.f31862b.set(0L);
                    a.C0448a c0448a2 = aVar2.f31857c;
                    c0448a2.f31861a.set(0L);
                    c0448a2.f31862b.set(0L);
                }
            } else if (!i.g(b()) && i.g(list)) {
                SocketAddress socketAddress2 = list.get(0).f17204a.get(0);
                if (iVar.f31848f.containsKey(socketAddress2)) {
                    iVar.f31848f.get(socketAddress2).a(this);
                }
            }
            this.f31892a.i(list);
        }

        @Override // tp.d
        public final h.i j() {
            return this.f31892a;
        }

        public final void k() {
            this.f31894c = true;
            h.k kVar = this.f31896e;
            l0 l0Var = l0.f23508n;
            aj.t.n("The error status must not be OK", !l0Var.f());
            kVar.a(new m(mp.l.TRANSIENT_FAILURE, l0Var));
            this.f31897f.b(c.a.INFO, "Subchannel ejected: {0}", this);
        }

        @Override // tp.d
        public final String toString() {
            return "OutlierDetectionSubchannel{addresses=" + this.f31892a.b() + '}';
        }
    }

    /* compiled from: OutlierDetectionLoadBalancer.java */
    /* renamed from: tp.i$i, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface InterfaceC0450i {
        void a(b bVar, long j10);
    }

    /* compiled from: OutlierDetectionLoadBalancer.java */
    /* loaded from: classes2.dex */
    public static class j implements InterfaceC0450i {

        /* renamed from: a, reason: collision with root package name */
        public final f f31901a;

        /* renamed from: b, reason: collision with root package name */
        public final mp.c f31902b;

        public j(f fVar, mp.c cVar) {
            boolean z10;
            if (fVar.f31875e != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            aj.t.n("success rate ejection config is null", z10);
            this.f31901a = fVar;
            this.f31902b = cVar;
        }

        @Override // tp.i.InterfaceC0450i
        public final void a(b bVar, long j10) {
            f fVar = this.f31901a;
            ArrayList h = i.h(bVar, fVar.f31875e.f31885d.intValue());
            int size = h.size();
            f.b bVar2 = fVar.f31875e;
            if (size >= bVar2.f31884c.intValue() && h.size() != 0) {
                ArrayList arrayList = new ArrayList();
                Iterator it = h.iterator();
                while (it.hasNext()) {
                    a aVar = (a) it.next();
                    arrayList.add(Double.valueOf(aVar.f31857c.f31861a.get() / aVar.c()));
                }
                Iterator it2 = arrayList.iterator();
                double d5 = 0.0d;
                double d10 = 0.0d;
                while (it2.hasNext()) {
                    d10 += ((Double) it2.next()).doubleValue();
                }
                double size2 = d10 / arrayList.size();
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    double doubleValue = ((Double) it3.next()).doubleValue() - size2;
                    d5 += doubleValue * doubleValue;
                }
                double sqrt = Math.sqrt(d5 / arrayList.size());
                double intValue = size2 - ((bVar2.f31882a.intValue() / 1000.0f) * sqrt);
                Iterator it4 = h.iterator();
                while (it4.hasNext()) {
                    a aVar2 = (a) it4.next();
                    f fVar2 = fVar;
                    Iterator it5 = it4;
                    if (bVar.e() >= fVar.f31874d.intValue()) {
                        return;
                    }
                    if (aVar2.f31857c.f31861a.get() / aVar2.c() < intValue) {
                        this.f31902b.b(c.a.DEBUG, "SuccessRate algorithm detected outlier: {0}. Parameters: successRate={1}, mean={2}, stdev={3}, requiredSuccessRate={4}", aVar2, Double.valueOf(aVar2.f31857c.f31861a.get() / aVar2.c()), Double.valueOf(size2), Double.valueOf(sqrt), Double.valueOf(intValue));
                        if (new Random().nextInt(100) < bVar2.f31883b.intValue()) {
                            aVar2.b(j10);
                            fVar = fVar2;
                            it4 = it5;
                        }
                    }
                    fVar = fVar2;
                    it4 = it5;
                }
            }
        }
    }

    public i(h.e eVar) {
        d3.a aVar = d3.f24758a;
        mp.c b9 = eVar.b();
        this.f31854m = b9;
        this.h = new tp.e(new c(eVar));
        this.f31848f = new b();
        o0 d5 = eVar.d();
        aj.t.t(d5, "syncContext");
        this.f31849g = d5;
        ScheduledExecutorService c10 = eVar.c();
        aj.t.t(c10, "timeService");
        this.f31851j = c10;
        this.f31850i = aVar;
        b9.a(c.a.DEBUG, "OutlierDetection lb created.");
    }

    public static boolean g(List list) {
        Iterator it = list.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            i10 += ((io.grpc.d) it.next()).f17204a.size();
            if (i10 > 1) {
                return false;
            }
        }
        return true;
    }

    public static ArrayList h(b bVar, int i10) {
        ArrayList arrayList = new ArrayList();
        for (a aVar : bVar.values()) {
            if (aVar.c() >= i10) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    @Override // io.grpc.h
    public final l0 a(h.C0244h c0244h) {
        Long valueOf;
        boolean z10 = true;
        mp.c cVar = this.f31854m;
        cVar.b(c.a.DEBUG, "Received resolution result: {0}", c0244h);
        f fVar = (f) c0244h.f17234c;
        ArrayList arrayList = new ArrayList();
        Iterator<io.grpc.d> it = c0244h.f17232a.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().f17204a);
        }
        b bVar = this.f31848f;
        bVar.keySet().retainAll(arrayList);
        Iterator it2 = bVar.f31863a.values().iterator();
        while (it2.hasNext()) {
            ((a) it2.next()).f31855a = fVar;
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            SocketAddress socketAddress = (SocketAddress) it3.next();
            HashMap hashMap = bVar.f31863a;
            if (!hashMap.containsKey(socketAddress)) {
                hashMap.put(socketAddress, new a(fVar));
            }
        }
        io.grpc.i iVar = fVar.f31877g.f25328a;
        tp.e eVar = this.h;
        eVar.i(iVar);
        if (fVar.f31875e == null && fVar.f31876f == null) {
            z10 = false;
        }
        if (z10) {
            Long l10 = this.f31853l;
            Long l11 = fVar.f31871a;
            if (l10 == null) {
                valueOf = l11;
            } else {
                valueOf = Long.valueOf(Math.max(0L, l11.longValue() - (this.f31850i.a() - this.f31853l.longValue())));
            }
            o0.b bVar2 = this.f31852k;
            if (bVar2 != null) {
                bVar2.a();
                for (a aVar : bVar.f31863a.values()) {
                    a.C0448a c0448a = aVar.f31856b;
                    c0448a.f31861a.set(0L);
                    c0448a.f31862b.set(0L);
                    a.C0448a c0448a2 = aVar.f31857c;
                    c0448a2.f31861a.set(0L);
                    c0448a2.f31862b.set(0L);
                }
            }
            d dVar = new d(fVar, cVar);
            long longValue = valueOf.longValue();
            long longValue2 = l11.longValue();
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            ScheduledExecutorService scheduledExecutorService = this.f31851j;
            o0 o0Var = this.f31849g;
            o0Var.getClass();
            o0.a aVar2 = new o0.a(dVar);
            this.f31852k = new o0.b(aVar2, scheduledExecutorService.scheduleWithFixedDelay(new n0(o0Var, aVar2, dVar, longValue2), longValue, longValue2, timeUnit));
        } else {
            o0.b bVar3 = this.f31852k;
            if (bVar3 != null) {
                bVar3.a();
                this.f31853l = null;
                for (a aVar3 : bVar.f31863a.values()) {
                    if (aVar3.e()) {
                        aVar3.f();
                    }
                    aVar3.f31859e = 0;
                }
            }
        }
        io.grpc.a aVar4 = io.grpc.a.f17174b;
        eVar.d(new h.C0244h(c0244h.f17232a, c0244h.f17233b, fVar.f31877g.f25329b));
        return l0.f23500e;
    }

    @Override // io.grpc.h
    public final void c(l0 l0Var) {
        this.h.c(l0Var);
    }

    @Override // io.grpc.h
    public final void f() {
        this.h.f();
    }
}
