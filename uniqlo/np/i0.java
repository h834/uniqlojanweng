package np;

import com.google.common.base.VerifyException;
import io.grpc.l;
import java.io.IOException;
import java.io.StringReader;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;
import np.j1;
import np.v0;
import np.w2;

/* compiled from: DnsNameResolver.java */
/* loaded from: classes2.dex */
public final class i0 extends io.grpc.l {

    /* renamed from: s, reason: collision with root package name */
    public static final Logger f24915s;

    /* renamed from: t, reason: collision with root package name */
    public static final Set<String> f24916t;
    public static final boolean u;

    /* renamed from: v, reason: collision with root package name */
    public static final boolean f24917v;

    /* renamed from: w, reason: collision with root package name */
    public static final boolean f24918w;

    /* renamed from: x, reason: collision with root package name */
    public static final f f24919x;

    /* renamed from: y, reason: collision with root package name */
    public static String f24920y;

    /* renamed from: a, reason: collision with root package name */
    public final mp.j0 f24921a;

    /* renamed from: b, reason: collision with root package name */
    public final Random f24922b = new Random();

    /* renamed from: c, reason: collision with root package name */
    public volatile c f24923c = c.INSTANCE;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicReference<e> f24924d = new AtomicReference<>();

    /* renamed from: e, reason: collision with root package name */
    public final String f24925e;

    /* renamed from: f, reason: collision with root package name */
    public final String f24926f;

    /* renamed from: g, reason: collision with root package name */
    public final int f24927g;
    public final w2.c<Executor> h;

    /* renamed from: i, reason: collision with root package name */
    public final long f24928i;

    /* renamed from: j, reason: collision with root package name */
    public final mp.o0 f24929j;

    /* renamed from: k, reason: collision with root package name */
    public final wd.q f24930k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f24931l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f24932m;

    /* renamed from: n, reason: collision with root package name */
    public Executor f24933n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f24934o;

    /* renamed from: p, reason: collision with root package name */
    public final l.f f24935p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f24936q;

    /* renamed from: r, reason: collision with root package name */
    public l.d f24937r;

    /* compiled from: DnsNameResolver.java */
    /* loaded from: classes2.dex */
    public interface a {
        List<InetAddress> resolveAddress(String str);
    }

    /* compiled from: DnsNameResolver.java */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public mp.l0 f24938a;

        /* renamed from: b, reason: collision with root package name */
        public List<io.grpc.d> f24939b;

        /* renamed from: c, reason: collision with root package name */
        public l.b f24940c;
    }

    /* compiled from: DnsNameResolver.java */
    /* loaded from: classes2.dex */
    public enum c implements a {
        INSTANCE;

        @Override // np.i0.a
        public List<InetAddress> resolveAddress(String str) {
            return Collections.unmodifiableList(Arrays.asList(InetAddress.getAllByName(str)));
        }
    }

    /* compiled from: DnsNameResolver.java */
    /* loaded from: classes2.dex */
    public final class d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final l.d f24941a;

        /* compiled from: DnsNameResolver.java */
        /* loaded from: classes2.dex */
        public class a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ boolean f24943a;

            public a(boolean z10) {
                this.f24943a = z10;
            }

            @Override // java.lang.Runnable
            public final void run() {
                boolean z10 = this.f24943a;
                d dVar = d.this;
                if (z10) {
                    i0 i0Var = i0.this;
                    i0Var.f24931l = true;
                    if (i0Var.f24928i > 0) {
                        wd.q qVar = i0Var.f24930k;
                        qVar.f34199b = false;
                        qVar.b();
                    }
                }
                i0.this.f24936q = false;
            }
        }

        public d(l.d dVar) {
            aj.t.t(dVar, "savedListener");
            this.f24941a = dVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            b bVar;
            IOException e10;
            a aVar;
            mp.o0 o0Var;
            io.grpc.d dVar;
            io.grpc.a aVar2;
            b bVar2;
            List<io.grpc.d> list;
            l.d dVar2 = this.f24941a;
            Logger logger = i0.f24915s;
            Level level = Level.FINER;
            boolean isLoggable = logger.isLoggable(level);
            i0 i0Var = i0.this;
            if (isLoggable) {
                logger.finer("Attempting DNS resolution of " + i0Var.f24926f);
            }
            b bVar3 = null;
            r5 = null;
            l.b bVar4 = null;
            b bVar5 = null;
            boolean z10 = true;
            try {
                try {
                    mp.i0 a10 = i0Var.f24921a.a(InetSocketAddress.createUnresolved(i0Var.f24926f, i0Var.f24927g));
                    if (a10 != null) {
                        dVar = new io.grpc.d(a10);
                    } else {
                        dVar = null;
                    }
                    List<io.grpc.d> emptyList = Collections.emptyList();
                    aVar2 = io.grpc.a.f17174b;
                    o0Var = i0Var.f24929j;
                    if (dVar != null) {
                        if (logger.isLoggable(level)) {
                            logger.finer("Using proxy address " + dVar);
                        }
                        list = Collections.singletonList(dVar);
                        bVar2 = null;
                    } else {
                        bVar = i0Var.e();
                        try {
                            mp.l0 l0Var = bVar.f24938a;
                            if (l0Var != null) {
                                dVar2.a(l0Var);
                                if (bVar.f24938a != null) {
                                    z10 = false;
                                }
                                o0Var.execute(new a(z10));
                                return;
                            }
                            List<io.grpc.d> list2 = bVar.f24939b;
                            if (list2 != null) {
                                emptyList = list2;
                            }
                            l.b bVar6 = bVar.f24940c;
                            if (bVar6 != null) {
                                bVar4 = bVar6;
                            }
                            bVar2 = bVar;
                            list = emptyList;
                        } catch (IOException e11) {
                            e10 = e11;
                            bVar3 = bVar;
                            dVar2.a(mp.l0.f23508n.h("Unable to resolve host " + i0Var.f24926f).g(e10));
                            if (bVar3 != null) {
                            }
                            z10 = false;
                            aVar = new a(z10);
                            o0Var = i0Var.f24929j;
                            o0Var.execute(aVar);
                        } catch (Throwable th2) {
                            th = th2;
                            if (bVar != null) {
                            }
                            z10 = false;
                            i0Var.f24929j.execute(new a(z10));
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (IOException e12) {
                e = e12;
            }
            try {
                dVar2.b(new l.e(list, aVar2, bVar4));
                if (bVar2 == null || bVar2.f24938a != null) {
                    z10 = false;
                }
                aVar = new a(z10);
            } catch (IOException e13) {
                e = e13;
                bVar3 = bVar2;
                e10 = e;
                dVar2.a(mp.l0.f23508n.h("Unable to resolve host " + i0Var.f24926f).g(e10));
                if (bVar3 != null || bVar3.f24938a != null) {
                    z10 = false;
                }
                aVar = new a(z10);
                o0Var = i0Var.f24929j;
                o0Var.execute(aVar);
            } catch (Throwable th4) {
                th = th4;
                bVar5 = bVar2;
                bVar = bVar5;
                if (bVar != null || bVar.f24938a != null) {
                    z10 = false;
                }
                i0Var.f24929j.execute(new a(z10));
                throw th;
            }
            o0Var.execute(aVar);
        }
    }

    /* compiled from: DnsNameResolver.java */
    /* loaded from: classes2.dex */
    public interface e {
        List<String> a(String str);
    }

    /* compiled from: DnsNameResolver.java */
    /* loaded from: classes2.dex */
    public interface f {
        j1.b a();

        Throwable b();
    }

    static {
        f fVar;
        Logger logger = Logger.getLogger(i0.class.getName());
        f24915s = logger;
        f24916t = Collections.unmodifiableSet(new HashSet(Arrays.asList("clientLanguage", "percentage", "clientHostname", "serviceConfig")));
        String property = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi", "true");
        String property2 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi_localhost", "false");
        String property3 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_service_config", "false");
        u = Boolean.parseBoolean(property);
        f24917v = Boolean.parseBoolean(property2);
        f24918w = Boolean.parseBoolean(property3);
        try {
            try {
                try {
                    fVar = (f) Class.forName("np.j1", true, i0.class.getClassLoader()).asSubclass(f.class).getConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Exception e10) {
                    logger.log(Level.FINE, "Can't construct JndiResourceResolverFactory, skipping.", (Throwable) e10);
                }
            } catch (Exception e11) {
                logger.log(Level.FINE, "Can't find JndiResourceResolverFactory ctor, skipping.", (Throwable) e11);
            }
        } catch (ClassCastException e12) {
            logger.log(Level.FINE, "Unable to cast JndiResourceResolverFactory, skipping.", (Throwable) e12);
        } catch (ClassNotFoundException e13) {
            logger.log(Level.FINE, "Unable to find JndiResourceResolverFactory, skipping.", (Throwable) e13);
        }
        if (fVar.b() != null) {
            logger.log(Level.FINE, "JndiResourceResolverFactory not available, skipping.", fVar.b());
            fVar = null;
        }
        f24919x = fVar;
    }

    public i0(String str, l.a aVar, v0.b bVar, wd.q qVar, boolean z10) {
        boolean z11;
        aj.t.t(aVar, "args");
        this.h = bVar;
        aj.t.t(str, "name");
        URI create = URI.create("//".concat(str));
        if (create.getHost() != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        aj.t.k(str, "Invalid DNS name: %s", z11);
        String authority = create.getAuthority();
        aj.t.u("nameUri (%s) doesn't have an authority", authority, create);
        this.f24925e = authority;
        this.f24926f = create.getHost();
        if (create.getPort() == -1) {
            this.f24927g = aVar.f17241a;
        } else {
            this.f24927g = create.getPort();
        }
        mp.j0 j0Var = aVar.f17242b;
        aj.t.t(j0Var, "proxyDetector");
        this.f24921a = j0Var;
        long j10 = 0;
        if (!z10) {
            String property = System.getProperty("networkaddress.cache.ttl");
            long j11 = 30;
            if (property != null) {
                try {
                    j11 = Long.parseLong(property);
                } catch (NumberFormatException unused) {
                    f24915s.log(Level.WARNING, "Property({0}) valid is not valid number format({1}), fall back to default({2})", new Object[]{"networkaddress.cache.ttl", property, 30L});
                }
            }
            if (j11 > 0) {
                j10 = TimeUnit.SECONDS.toNanos(j11);
            } else {
                j10 = j11;
            }
        }
        this.f24928i = j10;
        this.f24930k = qVar;
        mp.o0 o0Var = aVar.f17243c;
        aj.t.t(o0Var, "syncContext");
        this.f24929j = o0Var;
        Executor executor = aVar.f17247g;
        this.f24933n = executor;
        this.f24934o = executor == null;
        l.f fVar = aVar.f17244d;
        aj.t.t(fVar, "serviceConfigParser");
        this.f24935p = fVar;
    }

    public static Map<String, ?> f(Map<String, ?> map, Random random, String str) {
        boolean z10;
        boolean z11;
        boolean z12;
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            aj.t.f0(entry, "Bad key: %s", f24916t.contains(entry.getKey()));
        }
        List d5 = l1.d("clientLanguage", map);
        if (d5 != null && !d5.isEmpty()) {
            Iterator it = d5.iterator();
            while (true) {
                if (it.hasNext()) {
                    if ("java".equalsIgnoreCase((String) it.next())) {
                        z12 = true;
                        break;
                    }
                } else {
                    z12 = false;
                    break;
                }
            }
            if (!z12) {
                return null;
            }
        }
        Double e10 = l1.e("percentage", map);
        if (e10 != null) {
            int intValue = e10.intValue();
            if (intValue >= 0 && intValue <= 100) {
                z11 = true;
            } else {
                z11 = false;
            }
            aj.t.f0(e10, "Bad percentage: %s", z11);
            if (random.nextInt(100) >= intValue) {
                return null;
            }
        }
        List d10 = l1.d("clientHostname", map);
        if (d10 != null && !d10.isEmpty()) {
            Iterator it2 = d10.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (((String) it2.next()).equals(str)) {
                        z10 = true;
                        break;
                    }
                } else {
                    z10 = false;
                    break;
                }
            }
            if (!z10) {
                return null;
            }
        }
        Map<String, ?> g4 = l1.g("serviceConfig", map);
        if (g4 != null) {
            return g4;
        }
        throw new VerifyException(String.format("key '%s' missing in '%s'", map, "serviceConfig"));
    }

    public static ArrayList g(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!str.startsWith("grpc_config=")) {
                f24915s.log(Level.FINE, "Ignoring non service config {0}", new Object[]{str});
            } else {
                String substring = str.substring(12);
                Logger logger = k1.f24969a;
                ph.a aVar = new ph.a(new StringReader(substring));
                try {
                    Object a10 = k1.a(aVar);
                    if (a10 instanceof List) {
                        List list2 = (List) a10;
                        l1.a(list2);
                        arrayList.addAll(list2);
                    } else {
                        throw new ClassCastException(a2.p.i("wrong type ", a10));
                    }
                } finally {
                    try {
                        aVar.close();
                    } catch (IOException e10) {
                        logger.log(Level.WARNING, "Failed to close", (Throwable) e10);
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // io.grpc.l
    public final String a() {
        return this.f24925e;
    }

    @Override // io.grpc.l
    public final void b() {
        boolean z10;
        if (this.f24937r != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        aj.t.D("not started", z10);
        h();
    }

    @Override // io.grpc.l
    public final void c() {
        if (this.f24932m) {
            return;
        }
        this.f24932m = true;
        Executor executor = this.f24933n;
        if (executor != null && this.f24934o) {
            w2.b(this.h, executor);
            this.f24933n = null;
        }
    }

    @Override // io.grpc.l
    public final void d(l.d dVar) {
        boolean z10;
        if (this.f24937r == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        aj.t.D("already started", z10);
        if (this.f24934o) {
            this.f24933n = (Executor) w2.a(this.h);
        }
        this.f24937r = dVar;
        h();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x006d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final b e() {
        boolean z10;
        e eVar;
        f fVar;
        l.b bVar;
        boolean z11;
        String str = this.f24926f;
        b bVar2 = new b();
        try {
            bVar2.f24939b = i();
            if (f24918w) {
                List<String> emptyList = Collections.emptyList();
                if (u) {
                    if ("localhost".equalsIgnoreCase(str)) {
                        z10 = f24917v;
                    } else if (!str.contains(":")) {
                        boolean z12 = true;
                        for (int i10 = 0; i10 < str.length(); i10++) {
                            char charAt = str.charAt(i10);
                            if (charAt != '.') {
                                if (charAt >= '0' && charAt <= '9') {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                z12 &= z11;
                            }
                        }
                        z10 = !z12;
                    }
                    l.b bVar3 = null;
                    if (z10) {
                        eVar = null;
                    } else {
                        eVar = this.f24924d.get();
                        if (eVar == null && (fVar = f24919x) != null) {
                            eVar = fVar.a();
                        }
                    }
                    Logger logger = f24915s;
                    if (eVar != null) {
                        try {
                            emptyList = eVar.a("_grpc_config." + str);
                        } catch (Exception e10) {
                            logger.log(Level.FINE, "ServiceConfig resolution failure", (Throwable) e10);
                        }
                    }
                    if (emptyList.isEmpty()) {
                        Random random = this.f24922b;
                        if (f24920y == null) {
                            try {
                                f24920y = InetAddress.getLocalHost().getHostName();
                            } catch (UnknownHostException e11) {
                                throw new RuntimeException(e11);
                            }
                        }
                        String str2 = f24920y;
                        try {
                            Iterator it = g(emptyList).iterator();
                            Map<String, ?> map = null;
                            while (it.hasNext()) {
                                try {
                                    map = f((Map) it.next(), random, str2);
                                    if (map != null) {
                                        break;
                                    }
                                } catch (RuntimeException e12) {
                                    bVar = new l.b(mp.l0.f23502g.h("failed to pick service config choice").g(e12));
                                }
                            }
                            if (map == null) {
                                bVar = null;
                            } else {
                                bVar = new l.b(map);
                            }
                        } catch (IOException | RuntimeException e13) {
                            bVar = new l.b(mp.l0.f23502g.h("failed to parse TXT records").g(e13));
                        }
                        if (bVar != null) {
                            mp.l0 l0Var = bVar.f17248a;
                            bVar3 = l0Var != null ? new l.b(l0Var) : this.f24935p.a((Map) bVar.f17249b);
                        }
                    } else {
                        logger.log(Level.FINE, "No TXT records found for {0}", new Object[]{str});
                    }
                    bVar2.f24940c = bVar3;
                }
                z10 = false;
                l.b bVar32 = null;
                if (z10) {
                }
                Logger logger2 = f24915s;
                if (eVar != null) {
                }
                if (emptyList.isEmpty()) {
                }
                bVar2.f24940c = bVar32;
            }
            return bVar2;
        } catch (Exception e14) {
            bVar2.f24938a = mp.l0.f23508n.h("Unable to resolve host " + str).g(e14);
            return bVar2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h() {
        boolean z10;
        if (!this.f24936q && !this.f24932m) {
            if (this.f24931l) {
                long j10 = this.f24928i;
                if (j10 != 0 && (j10 <= 0 || this.f24930k.a(TimeUnit.NANOSECONDS) <= j10)) {
                    z10 = false;
                    if (!z10) {
                        this.f24936q = true;
                        this.f24933n.execute(new d(this.f24937r));
                        return;
                    }
                    return;
                }
            }
            z10 = true;
            if (!z10) {
            }
        }
    }

    public final List<io.grpc.d> i() {
        try {
            try {
                List<InetAddress> resolveAddress = this.f24923c.resolveAddress(this.f24926f);
                ArrayList arrayList = new ArrayList(resolveAddress.size());
                Iterator<InetAddress> it = resolveAddress.iterator();
                while (it.hasNext()) {
                    arrayList.add(new io.grpc.d(new InetSocketAddress(it.next(), this.f24927g)));
                }
                return Collections.unmodifiableList(arrayList);
            } catch (Exception e10) {
                Object obj = wd.v.f34209a;
                if (!(e10 instanceof RuntimeException)) {
                    if (!(e10 instanceof Error)) {
                        throw new RuntimeException(e10);
                    }
                    throw ((Error) e10);
                }
                throw ((RuntimeException) e10);
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                f24915s.log(Level.FINE, "Address resolution failure", (Throwable) null);
            }
            throw th2;
        }
    }
}
