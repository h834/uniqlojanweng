package np;

import io.grpc.n;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import np.k0;
import np.v0;
import op.f;

/* compiled from: ManagedChannelImplBuilder.java */
/* loaded from: classes2.dex */
public final class v1 extends io.grpc.k<v1> {
    public static final Method F;

    /* renamed from: a, reason: collision with root package name */
    public final y2 f25303a;

    /* renamed from: b, reason: collision with root package name */
    public final y2 f25304b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f25305c;

    /* renamed from: d, reason: collision with root package name */
    public final io.grpc.n f25306d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f25307e;

    /* renamed from: f, reason: collision with root package name */
    public final String f25308f;

    /* renamed from: g, reason: collision with root package name */
    public final mp.a f25309g;
    public final String h;

    /* renamed from: i, reason: collision with root package name */
    public final mp.q f25310i;

    /* renamed from: j, reason: collision with root package name */
    public final mp.k f25311j;

    /* renamed from: k, reason: collision with root package name */
    public final long f25312k;

    /* renamed from: l, reason: collision with root package name */
    public final int f25313l;

    /* renamed from: m, reason: collision with root package name */
    public final int f25314m;

    /* renamed from: n, reason: collision with root package name */
    public final long f25315n;

    /* renamed from: o, reason: collision with root package name */
    public final long f25316o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f25317p;

    /* renamed from: q, reason: collision with root package name */
    public final mp.w f25318q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f25319r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f25320s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f25321t;
    public final boolean u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f25322v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f25323w;

    /* renamed from: x, reason: collision with root package name */
    public final b f25324x;

    /* renamed from: y, reason: collision with root package name */
    public final a f25325y;

    /* renamed from: z, reason: collision with root package name */
    public static final Logger f25302z = Logger.getLogger(v1.class.getName());
    public static final long A = TimeUnit.MINUTES.toMillis(30);
    public static final long B = TimeUnit.SECONDS.toMillis(1);
    public static final y2 C = new y2(v0.f25297p);
    public static final mp.q D = mp.q.f23545d;
    public static final mp.k E = mp.k.f23497b;

    /* compiled from: ManagedChannelImplBuilder.java */
    /* loaded from: classes2.dex */
    public interface a {
        int a();
    }

    /* compiled from: ManagedChannelImplBuilder.java */
    /* loaded from: classes2.dex */
    public interface b {
        f.C0352f a();
    }

    static {
        Method method;
        try {
            Class<?> cls = Class.forName("io.grpc.census.InternalCensusStatsAccessor");
            Class<?> cls2 = Boolean.TYPE;
            method = cls.getDeclaredMethod("getClientInterceptor", cls2, cls2, cls2, cls2);
        } catch (ClassNotFoundException e10) {
            f25302z.log(Level.FINE, "Unable to apply census stats", (Throwable) e10);
            method = null;
            F = method;
        } catch (NoSuchMethodException e11) {
            f25302z.log(Level.FINE, "Unable to apply census stats", (Throwable) e11);
            method = null;
            F = method;
        }
        F = method;
    }

    public v1(String str, f.e eVar, f.d dVar) {
        io.grpc.n nVar;
        y2 y2Var = C;
        this.f25303a = y2Var;
        this.f25304b = y2Var;
        this.f25305c = new ArrayList();
        Logger logger = io.grpc.n.f17253d;
        synchronized (io.grpc.n.class) {
            if (io.grpc.n.f17254e == null) {
                ArrayList arrayList = new ArrayList();
                try {
                    boolean z10 = j0.f24954a;
                    arrayList.add(j0.class);
                } catch (ClassNotFoundException e10) {
                    io.grpc.n.f17253d.log(Level.FINE, "Unable to find DNS NameResolver", (Throwable) e10);
                }
                List<io.grpc.m> a10 = io.grpc.q.a(io.grpc.m.class, Collections.unmodifiableList(arrayList), io.grpc.m.class.getClassLoader(), new n.a());
                if (a10.isEmpty()) {
                    io.grpc.n.f17253d.warning("No NameResolverProviders found via ServiceLoader, including for DNS. This is probably due to a broken build. If using ProGuard, check your configuration");
                }
                io.grpc.n.f17254e = new io.grpc.n();
                for (io.grpc.m mVar : a10) {
                    io.grpc.n.f17253d.fine("Service loader found " + mVar);
                    io.grpc.n nVar2 = io.grpc.n.f17254e;
                    synchronized (nVar2) {
                        aj.t.n("isAvailable() returned false", mVar.d());
                        nVar2.f17256b.add(mVar);
                    }
                }
                io.grpc.n.f17254e.a();
            }
            nVar = io.grpc.n.f17254e;
        }
        this.f25306d = nVar;
        this.f25307e = new ArrayList();
        this.h = "pick_first";
        this.f25310i = D;
        this.f25311j = E;
        this.f25312k = A;
        this.f25313l = 5;
        this.f25314m = 5;
        this.f25315n = 16777216L;
        this.f25316o = 1048576L;
        this.f25317p = true;
        this.f25318q = mp.w.f23603e;
        this.f25319r = true;
        this.f25320s = true;
        this.f25321t = true;
        this.u = true;
        this.f25322v = true;
        this.f25323w = true;
        aj.t.t(str, "target");
        this.f25308f = str;
        this.f25309g = null;
        this.f25324x = eVar;
        this.f25325y = dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006e  */
    @Override // io.grpc.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final mp.d0 a() {
        mp.e eVar;
        f.C0352f a10 = this.f25324x.a();
        k0.a aVar = new k0.a();
        y2 y2Var = new y2(v0.f25297p);
        v0.d dVar = v0.f25299r;
        ArrayList arrayList = new ArrayList(this.f25305c);
        synchronized (mp.t.class) {
        }
        mp.e eVar2 = null;
        if (this.f25320s) {
            Method method = F;
            if (method != null) {
                try {
                    eVar = (mp.e) method.invoke(null, Boolean.valueOf(this.f25321t), Boolean.valueOf(this.u), Boolean.FALSE, Boolean.valueOf(this.f25322v));
                } catch (IllegalAccessException e10) {
                    f25302z.log(Level.FINE, "Unable to apply census stats", (Throwable) e10);
                } catch (InvocationTargetException e11) {
                    f25302z.log(Level.FINE, "Unable to apply census stats", (Throwable) e11);
                }
                if (eVar != null) {
                    arrayList.add(0, eVar);
                }
            }
            eVar = null;
            if (eVar != null) {
            }
        }
        if (this.f25323w) {
            try {
                eVar2 = (mp.e) Class.forName("io.grpc.census.InternalCensusTracingAccessor").getDeclaredMethod("getClientInterceptor", new Class[0]).invoke(null, new Object[0]);
            } catch (ClassNotFoundException e12) {
                f25302z.log(Level.FINE, "Unable to apply census stats", (Throwable) e12);
            } catch (IllegalAccessException e13) {
                f25302z.log(Level.FINE, "Unable to apply census stats", (Throwable) e13);
            } catch (NoSuchMethodException e14) {
                f25302z.log(Level.FINE, "Unable to apply census stats", (Throwable) e14);
            } catch (InvocationTargetException e15) {
                f25302z.log(Level.FINE, "Unable to apply census stats", (Throwable) e15);
            }
            if (eVar2 != null) {
                arrayList.add(0, eVar2);
            }
        }
        return new w1(new p1(this, a10, aVar, y2Var, dVar, arrayList));
    }
}
