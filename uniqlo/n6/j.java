package n6;

import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.GlideException;
import i7.a;
import i7.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import l6.e;
import n6.h;
import n6.m;
import n6.n;
import n6.q;

/* compiled from: DecodeJob.java */
/* loaded from: classes.dex */
public final class j<R> implements h.a, Runnable, Comparable<j<?>>, a.d {
    public g A;
    public long B;
    public boolean C;
    public Object D;
    public Thread E;
    public k6.e F;
    public k6.e G;
    public Object H;
    public k6.a I;
    public l6.d<?> J;
    public volatile n6.h K;
    public volatile boolean L;
    public volatile boolean M;

    /* renamed from: d, reason: collision with root package name */
    public final e f24151d;

    /* renamed from: e, reason: collision with root package name */
    public final u0.d<j<?>> f24152e;

    /* renamed from: p, reason: collision with root package name */
    public com.bumptech.glide.f f24155p;

    /* renamed from: q, reason: collision with root package name */
    public k6.e f24156q;

    /* renamed from: r, reason: collision with root package name */
    public com.bumptech.glide.h f24157r;

    /* renamed from: s, reason: collision with root package name */
    public p f24158s;

    /* renamed from: t, reason: collision with root package name */
    public int f24159t;
    public int u;

    /* renamed from: v, reason: collision with root package name */
    public l f24160v;

    /* renamed from: w, reason: collision with root package name */
    public k6.g f24161w;

    /* renamed from: x, reason: collision with root package name */
    public b<R> f24162x;

    /* renamed from: y, reason: collision with root package name */
    public int f24163y;

    /* renamed from: z, reason: collision with root package name */
    public h f24164z;

    /* renamed from: a, reason: collision with root package name */
    public final i<R> f24148a = new i<>();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f24149b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final d.a f24150c = new d.a();

    /* renamed from: f, reason: collision with root package name */
    public final d<?> f24153f = new d<>();

    /* renamed from: i, reason: collision with root package name */
    public final f f24154i = new f();

    /* compiled from: DecodeJob.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f24165a;

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f24166b;

        /* renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f24167c;

        static {
            int[] iArr = new int[k6.c.values().length];
            f24167c = iArr;
            try {
                iArr[k6.c.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24167c[k6.c.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[h.values().length];
            f24166b = iArr2;
            try {
                iArr2[h.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24166b[h.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f24166b[h.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f24166b[h.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f24166b[h.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[g.values().length];
            f24165a = iArr3;
            try {
                iArr3[g.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f24165a[g.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f24165a[g.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* compiled from: DecodeJob.java */
    /* loaded from: classes.dex */
    public interface b<R> {
    }

    /* compiled from: DecodeJob.java */
    /* loaded from: classes.dex */
    public final class c<Z> {

        /* renamed from: a, reason: collision with root package name */
        public final k6.a f24168a;

        public c(k6.a aVar) {
            this.f24168a = aVar;
        }
    }

    /* compiled from: DecodeJob.java */
    /* loaded from: classes.dex */
    public static class d<Z> {

        /* renamed from: a, reason: collision with root package name */
        public k6.e f24170a;

        /* renamed from: b, reason: collision with root package name */
        public k6.j<Z> f24171b;

        /* renamed from: c, reason: collision with root package name */
        public u<Z> f24172c;
    }

    /* compiled from: DecodeJob.java */
    /* loaded from: classes.dex */
    public interface e {
    }

    /* compiled from: DecodeJob.java */
    /* loaded from: classes.dex */
    public static class f {

        /* renamed from: a, reason: collision with root package name */
        public boolean f24173a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f24174b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f24175c;

        public final boolean a() {
            if ((this.f24175c || this.f24174b) && this.f24173a) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: DecodeJob.java */
    /* loaded from: classes.dex */
    public enum g {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    /* compiled from: DecodeJob.java */
    /* loaded from: classes.dex */
    public enum h {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    public j(e eVar, a.c cVar) {
        this.f24151d = eVar;
        this.f24152e = cVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(@NonNull j<?> jVar) {
        j<?> jVar2 = jVar;
        int ordinal = this.f24157r.ordinal() - jVar2.f24157r.ordinal();
        if (ordinal == 0) {
            return this.f24163y - jVar2.f24163y;
        }
        return ordinal;
    }

    @Override // n6.h.a
    public final void d(k6.e eVar, Exception exc, l6.d<?> dVar, k6.a aVar) {
        q6.a aVar2;
        dVar.b();
        GlideException glideException = new GlideException("Fetching data failed", Collections.singletonList(exc));
        Class<?> a10 = dVar.a();
        glideException.f7917b = eVar;
        glideException.f7918c = aVar;
        glideException.f7919d = a10;
        this.f24149b.add(glideException);
        if (Thread.currentThread() != this.E) {
            this.A = g.SWITCH_TO_SOURCE_SERVICE;
            n nVar = (n) this.f24162x;
            if (nVar.f24221v) {
                aVar2 = nVar.f24217q;
            } else if (nVar.f24222w) {
                aVar2 = nVar.f24218r;
            } else {
                aVar2 = nVar.f24216p;
            }
            aVar2.execute(this);
            return;
        }
        s();
    }

    @Override // n6.h.a
    public final void e(k6.e eVar, Object obj, l6.d<?> dVar, k6.a aVar, k6.e eVar2) {
        q6.a aVar2;
        this.F = eVar;
        this.H = obj;
        this.J = dVar;
        this.I = aVar;
        this.G = eVar2;
        if (Thread.currentThread() != this.E) {
            this.A = g.DECODE_DATA;
            n nVar = (n) this.f24162x;
            if (nVar.f24221v) {
                aVar2 = nVar.f24217q;
            } else if (nVar.f24222w) {
                aVar2 = nVar.f24218r;
            } else {
                aVar2 = nVar.f24216p;
            }
            aVar2.execute(this);
            return;
        }
        m();
    }

    @Override // n6.h.a
    public final void h() {
        q6.a aVar;
        this.A = g.SWITCH_TO_SOURCE_SERVICE;
        n nVar = (n) this.f24162x;
        if (nVar.f24221v) {
            aVar = nVar.f24217q;
        } else if (nVar.f24222w) {
            aVar = nVar.f24218r;
        } else {
            aVar = nVar.f24216p;
        }
        aVar.execute(this);
    }

    @Override // i7.a.d
    @NonNull
    public final d.a i() {
        return this.f24150c;
    }

    public final <Data> v<R> j(l6.d<?> dVar, Data data, k6.a aVar) {
        if (data == null) {
            return null;
        }
        try {
            int i10 = h7.f.f15608b;
            long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            v<R> l10 = l(data, aVar);
            if (Log.isLoggable("DecodeJob", 2)) {
                p(elapsedRealtimeNanos, "Decoded result " + l10, null);
            }
            return l10;
        } finally {
            dVar.b();
        }
    }

    public final <Data> v<R> l(Data data, k6.a aVar) {
        boolean z10;
        l6.e b9;
        t<Data, ?, R> c10 = this.f24148a.c(data.getClass());
        k6.g gVar = this.f24161w;
        if (aVar != k6.a.RESOURCE_DISK_CACHE && !this.f24148a.f24147r) {
            z10 = false;
        } else {
            z10 = true;
        }
        k6.f<Boolean> fVar = u6.k.f32186i;
        Boolean bool = (Boolean) gVar.c(fVar);
        if (bool == null || (bool.booleanValue() && !z10)) {
            gVar = new k6.g();
            gVar.f20607b.l(this.f24161w.f20607b);
            gVar.f20607b.put(fVar, Boolean.valueOf(z10));
        }
        k6.g gVar2 = gVar;
        l6.f fVar2 = this.f24155p.f7889b.f7857e;
        synchronized (fVar2) {
            e.a aVar2 = (e.a) fVar2.f22204a.get(data.getClass());
            if (aVar2 == null) {
                Iterator it = fVar2.f22204a.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    e.a aVar3 = (e.a) it.next();
                    if (aVar3.a().isAssignableFrom(data.getClass())) {
                        aVar2 = aVar3;
                        break;
                    }
                }
            }
            if (aVar2 == null) {
                aVar2 = l6.f.f22203b;
            }
            b9 = aVar2.b(data);
        }
        try {
            return c10.a(this.f24159t, this.u, gVar2, b9, new c(aVar));
        } finally {
            b9.b();
        }
    }

    public final void m() {
        u uVar;
        boolean z10;
        Object obj;
        boolean a10;
        if (Log.isLoggable("DecodeJob", 2)) {
            p(this.B, "Retrieved data", "data: " + this.H + ", cache key: " + this.F + ", fetcher: " + this.J);
        }
        u uVar2 = null;
        try {
            uVar = j(this.J, this.H, this.I);
        } catch (GlideException e10) {
            k6.e eVar = this.G;
            k6.a aVar = this.I;
            e10.f7917b = eVar;
            e10.f7918c = aVar;
            e10.f7919d = null;
            this.f24149b.add(e10);
            uVar = null;
        }
        if (uVar != null) {
            k6.a aVar2 = this.I;
            if (uVar instanceof r) {
                ((r) uVar).a();
            }
            boolean z11 = false;
            if (this.f24153f.f24172c != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                uVar2 = (u) u.f24253e.b();
                h7.j.b(uVar2);
                uVar2.f24257d = false;
                uVar2.f24256c = true;
                uVar2.f24255b = uVar;
                uVar = uVar2;
            }
            u();
            n nVar = (n) this.f24162x;
            synchronized (nVar) {
                nVar.f24224y = uVar;
                nVar.f24225z = aVar2;
            }
            synchronized (nVar) {
                nVar.f24210b.a();
                if (nVar.F) {
                    nVar.f24224y.b();
                    nVar.f();
                } else if (!nVar.f24209a.f24232a.isEmpty()) {
                    if (!nVar.A) {
                        n.c cVar = nVar.f24213e;
                        v<?> vVar = nVar.f24224y;
                        boolean z12 = nVar.u;
                        k6.e eVar2 = nVar.f24220t;
                        q.a aVar3 = nVar.f24211c;
                        cVar.getClass();
                        nVar.D = new q<>(vVar, z12, true, eVar2, aVar3);
                        nVar.A = true;
                        n.e eVar3 = nVar.f24209a;
                        eVar3.getClass();
                        ArrayList<n.d> arrayList = new ArrayList(eVar3.f24232a);
                        nVar.d(arrayList.size() + 1);
                        k6.e eVar4 = nVar.f24220t;
                        q<?> qVar = nVar.D;
                        m mVar = (m) nVar.f24214f;
                        synchronized (mVar) {
                            if (qVar != null) {
                                if (qVar.f24241a) {
                                    mVar.f24191g.a(eVar4, qVar);
                                }
                            }
                            s sVar = mVar.f24185a;
                            sVar.getClass();
                            if (nVar.f24223x) {
                                obj = sVar.f24249b;
                            } else {
                                obj = sVar.f24248a;
                            }
                            Map map = (Map) obj;
                            if (nVar.equals(map.get(eVar4))) {
                                map.remove(eVar4);
                            }
                        }
                        for (n.d dVar : arrayList) {
                            dVar.f24231b.execute(new n.b(dVar.f24230a));
                        }
                        nVar.c();
                    } else {
                        throw new IllegalStateException("Already have resource");
                    }
                } else {
                    throw new IllegalStateException("Received a resource without any callbacks to notify");
                }
            }
            this.f24164z = h.ENCODE;
            try {
                d<?> dVar2 = this.f24153f;
                if (dVar2.f24172c != null) {
                    z11 = true;
                }
                if (z11) {
                    e eVar5 = this.f24151d;
                    k6.g gVar = this.f24161w;
                    dVar2.getClass();
                    try {
                        ((m.c) eVar5).a().a(dVar2.f24170a, new n6.g(dVar2.f24171b, dVar2.f24172c, gVar));
                        dVar2.f24172c.a();
                    } catch (Throwable th2) {
                        dVar2.f24172c.a();
                        throw th2;
                    }
                }
                f fVar = this.f24154i;
                synchronized (fVar) {
                    fVar.f24174b = true;
                    a10 = fVar.a();
                }
                if (a10) {
                    r();
                    return;
                }
                return;
            } finally {
                if (uVar2 != null) {
                    uVar2.a();
                }
            }
        }
        s();
    }

    public final n6.h n() {
        int i10 = a.f24166b[this.f24164z.ordinal()];
        i<R> iVar = this.f24148a;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        return null;
                    }
                    throw new IllegalStateException("Unrecognized stage: " + this.f24164z);
                }
                return new a0(iVar, this);
            }
            return new n6.e(iVar.a(), iVar, this);
        }
        return new w(iVar, this);
    }

    public final h o(h hVar) {
        int i10 = a.f24166b[hVar.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3 && i10 != 4) {
                    if (i10 == 5) {
                        if (this.f24160v.b()) {
                            return h.RESOURCE_CACHE;
                        }
                        return o(h.RESOURCE_CACHE);
                    }
                    throw new IllegalArgumentException("Unrecognized stage: " + hVar);
                }
                return h.FINISHED;
            }
            if (this.C) {
                return h.FINISHED;
            }
            return h.SOURCE;
        }
        if (this.f24160v.a()) {
            return h.DATA_CACHE;
        }
        return o(h.DATA_CACHE);
    }

    public final void p(long j10, String str, String str2) {
        String str3;
        StringBuilder m4 = a2.p.m(str, " in ");
        m4.append(h7.f.a(j10));
        m4.append(", load key: ");
        m4.append(this.f24158s);
        if (str2 != null) {
            str3 = ", ".concat(str2);
        } else {
            str3 = "";
        }
        m4.append(str3);
        m4.append(", thread: ");
        m4.append(Thread.currentThread().getName());
        Log.v("DecodeJob", m4.toString());
    }

    public final void q() {
        Object obj;
        boolean a10;
        u();
        GlideException glideException = new GlideException("Failed to load resource", new ArrayList(this.f24149b));
        n nVar = (n) this.f24162x;
        synchronized (nVar) {
            nVar.B = glideException;
        }
        synchronized (nVar) {
            nVar.f24210b.a();
            if (nVar.F) {
                nVar.f();
            } else if (!nVar.f24209a.f24232a.isEmpty()) {
                if (!nVar.C) {
                    nVar.C = true;
                    k6.e eVar = nVar.f24220t;
                    n.e eVar2 = nVar.f24209a;
                    eVar2.getClass();
                    ArrayList<n.d> arrayList = new ArrayList(eVar2.f24232a);
                    nVar.d(arrayList.size() + 1);
                    m mVar = (m) nVar.f24214f;
                    synchronized (mVar) {
                        s sVar = mVar.f24185a;
                        sVar.getClass();
                        if (nVar.f24223x) {
                            obj = sVar.f24249b;
                        } else {
                            obj = sVar.f24248a;
                        }
                        Map map = (Map) obj;
                        if (nVar.equals(map.get(eVar))) {
                            map.remove(eVar);
                        }
                    }
                    for (n.d dVar : arrayList) {
                        dVar.f24231b.execute(new n.a(dVar.f24230a));
                    }
                    nVar.c();
                } else {
                    throw new IllegalStateException("Already failed once");
                }
            } else {
                throw new IllegalStateException("Received an exception without any callbacks to notify");
            }
        }
        f fVar = this.f24154i;
        synchronized (fVar) {
            fVar.f24175c = true;
            a10 = fVar.a();
        }
        if (a10) {
            r();
        }
    }

    public final void r() {
        f fVar = this.f24154i;
        synchronized (fVar) {
            fVar.f24174b = false;
            fVar.f24173a = false;
            fVar.f24175c = false;
        }
        d<?> dVar = this.f24153f;
        dVar.f24170a = null;
        dVar.f24171b = null;
        dVar.f24172c = null;
        i<R> iVar = this.f24148a;
        iVar.f24133c = null;
        iVar.f24134d = null;
        iVar.f24143n = null;
        iVar.f24137g = null;
        iVar.f24140k = null;
        iVar.f24138i = null;
        iVar.f24144o = null;
        iVar.f24139j = null;
        iVar.f24145p = null;
        iVar.f24131a.clear();
        iVar.f24141l = false;
        iVar.f24132b.clear();
        iVar.f24142m = false;
        this.L = false;
        this.f24155p = null;
        this.f24156q = null;
        this.f24161w = null;
        this.f24157r = null;
        this.f24158s = null;
        this.f24162x = null;
        this.f24164z = null;
        this.K = null;
        this.E = null;
        this.F = null;
        this.H = null;
        this.I = null;
        this.J = null;
        this.B = 0L;
        this.M = false;
        this.D = null;
        this.f24149b.clear();
        this.f24152e.a(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        l6.d<?> dVar = this.J;
        try {
            try {
                try {
                    if (this.M) {
                        q();
                        if (dVar != null) {
                            dVar.b();
                            return;
                        }
                        return;
                    }
                    t();
                    if (dVar != null) {
                        dVar.b();
                    }
                } catch (Throwable th2) {
                    if (Log.isLoggable("DecodeJob", 3)) {
                        Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.M + ", stage: " + this.f24164z, th2);
                    }
                    if (this.f24164z != h.ENCODE) {
                        this.f24149b.add(th2);
                        q();
                    }
                    if (!this.M) {
                        throw th2;
                    }
                    throw th2;
                }
            } catch (n6.d e10) {
                throw e10;
            }
        } catch (Throwable th3) {
            if (dVar != null) {
                dVar.b();
            }
            throw th3;
        }
    }

    public final void s() {
        this.E = Thread.currentThread();
        int i10 = h7.f.f15608b;
        this.B = SystemClock.elapsedRealtimeNanos();
        boolean z10 = false;
        while (!this.M && this.K != null && !(z10 = this.K.a())) {
            this.f24164z = o(this.f24164z);
            this.K = n();
            if (this.f24164z == h.SOURCE) {
                h();
                return;
            }
        }
        if ((this.f24164z == h.FINISHED || this.M) && !z10) {
            q();
        }
    }

    public final void t() {
        int i10 = a.f24165a[this.A.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    m();
                    return;
                } else {
                    throw new IllegalStateException("Unrecognized run reason: " + this.A);
                }
            }
            s();
            return;
        }
        this.f24164z = o(h.INITIALIZE);
        this.K = n();
        s();
    }

    public final void u() {
        Throwable th2;
        this.f24150c.a();
        if (this.L) {
            if (this.f24149b.isEmpty()) {
                th2 = null;
            } else {
                ArrayList arrayList = this.f24149b;
                th2 = (Throwable) arrayList.get(arrayList.size() - 1);
            }
            throw new IllegalStateException("Already notified", th2);
        }
        this.L = true;
    }
}
