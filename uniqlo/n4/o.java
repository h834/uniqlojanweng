package n4;

import android.app.ActivityManager;
import android.content.Context;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import android.util.Log;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r4.c;
import zr.b0;
import zr.d0;
import zr.l0;

/* compiled from: RoomDatabase.kt */
/* loaded from: classes.dex */
public abstract class o {

    /* renamed from: a, reason: collision with root package name */
    public volatile r4.b f24034a;

    /* renamed from: b, reason: collision with root package name */
    public Executor f24035b;

    /* renamed from: c, reason: collision with root package name */
    public r4.c f24036c;

    /* renamed from: e, reason: collision with root package name */
    public boolean f24038e;

    /* renamed from: f, reason: collision with root package name */
    public List<? extends b> f24039f;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final Map<String, Object> f24042j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f24043k;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final i f24037d = d();

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f24040g = new LinkedHashMap();

    @NotNull
    public final ReentrantReadWriteLock h = new ReentrantReadWriteLock();

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final ThreadLocal<Integer> f24041i = new ThreadLocal<>();

    /* compiled from: RoomDatabase.kt */
    /* loaded from: classes.dex */
    public static class a<T extends o> {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final Context f24044a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final Class<T> f24045b;

        /* renamed from: c, reason: collision with root package name */
        public final String f24046c;

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final ArrayList f24047d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final ArrayList f24048e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final ArrayList f24049f;

        /* renamed from: g, reason: collision with root package name */
        public Executor f24050g;
        public Executor h;

        /* renamed from: i, reason: collision with root package name */
        public c.InterfaceC0399c f24051i;

        /* renamed from: j, reason: collision with root package name */
        public boolean f24052j;

        /* renamed from: k, reason: collision with root package name */
        @NotNull
        public final c f24053k;

        /* renamed from: l, reason: collision with root package name */
        public boolean f24054l;

        /* renamed from: m, reason: collision with root package name */
        public boolean f24055m;

        /* renamed from: n, reason: collision with root package name */
        public final long f24056n;

        /* renamed from: o, reason: collision with root package name */
        @NotNull
        public final d f24057o;

        /* renamed from: p, reason: collision with root package name */
        @NotNull
        public final LinkedHashSet f24058p;

        /* renamed from: q, reason: collision with root package name */
        public HashSet f24059q;

        public a(@NotNull Context context, String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(WorkDatabase.class, "klass");
            this.f24044a = context;
            this.f24045b = WorkDatabase.class;
            this.f24046c = str;
            this.f24047d = new ArrayList();
            this.f24048e = new ArrayList();
            this.f24049f = new ArrayList();
            this.f24053k = c.AUTOMATIC;
            this.f24054l = true;
            this.f24056n = -1L;
            this.f24057o = new d();
            this.f24058p = new LinkedHashSet();
        }

        @NotNull
        public final void a(@NotNull o4.a... migrations) {
            Intrinsics.checkNotNullParameter(migrations, "migrations");
            if (this.f24059q == null) {
                this.f24059q = new HashSet();
            }
            for (o4.a aVar : migrations) {
                HashSet hashSet = this.f24059q;
                Intrinsics.c(hashSet);
                hashSet.add(Integer.valueOf(aVar.f25582a));
                HashSet hashSet2 = this.f24059q;
                Intrinsics.c(hashSet2);
                hashSet2.add(Integer.valueOf(aVar.f25583b));
            }
            this.f24057o.a((o4.a[]) Arrays.copyOf(migrations, migrations.length));
        }
    }

    /* compiled from: RoomDatabase.kt */
    /* loaded from: classes.dex */
    public static abstract class b {
        public void a(@NotNull s4.c db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
        }
    }

    /* compiled from: RoomDatabase.kt */
    /* loaded from: classes.dex */
    public enum c {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING;

        private final boolean isLowRamDevice(ActivityManager activityManager) {
            Intrinsics.checkNotNullParameter(activityManager, "activityManager");
            return activityManager.isLowRamDevice();
        }

        @NotNull
        public final c resolve$room_runtime_release(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (this != AUTOMATIC) {
                return this;
            }
            Object systemService = context.getSystemService("activity");
            Intrinsics.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            if (!isLowRamDevice((ActivityManager) systemService)) {
                return WRITE_AHEAD_LOGGING;
            }
            return TRUNCATE;
        }
    }

    /* compiled from: RoomDatabase.kt */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final LinkedHashMap f24060a = new LinkedHashMap();

        public final void a(@NotNull o4.a... migrations) {
            Intrinsics.checkNotNullParameter(migrations, "migrations");
            for (o4.a aVar : migrations) {
                int i10 = aVar.f25582a;
                LinkedHashMap linkedHashMap = this.f24060a;
                Integer valueOf = Integer.valueOf(i10);
                Object obj = linkedHashMap.get(valueOf);
                if (obj == null) {
                    obj = new TreeMap();
                    linkedHashMap.put(valueOf, obj);
                }
                TreeMap treeMap = (TreeMap) obj;
                int i11 = aVar.f25583b;
                if (treeMap.containsKey(Integer.valueOf(i11))) {
                    Log.w("ROOM", "Overriding migration " + treeMap.get(Integer.valueOf(i11)) + " with " + aVar);
                }
                treeMap.put(Integer.valueOf(i11), aVar);
            }
        }
    }

    public o() {
        Map<String, Object> synchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        Intrinsics.checkNotNullExpressionValue(synchronizedMap, "synchronizedMap(mutableMapOf())");
        this.f24042j = synchronizedMap;
        this.f24043k = new LinkedHashMap();
    }

    public static Object o(Class cls, r4.c cVar) {
        if (cls.isInstance(cVar)) {
            return cVar;
        }
        if (cVar instanceof n4.c) {
            return o(cls, ((n4.c) cVar).a());
        }
        return null;
    }

    public final void a() {
        boolean z10;
        if (this.f24038e) {
            return;
        }
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
        } else {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.".toString());
        }
    }

    public final void b() {
        boolean z10;
        if (!g().S().k0() && this.f24041i.get() != null) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
        } else {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.".toString());
        }
    }

    public final void c() {
        a();
        a();
        r4.b S = g().S();
        this.f24037d.d(S);
        if (S.p0()) {
            S.O();
        } else {
            S.i();
        }
    }

    @NotNull
    public abstract i d();

    @NotNull
    public abstract r4.c e(@NotNull n4.b bVar);

    @NotNull
    public List f(@NotNull LinkedHashMap autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        return b0.f39229a;
    }

    @NotNull
    public final r4.c g() {
        r4.c cVar = this.f24036c;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.k("internalOpenHelper");
        throw null;
    }

    @NotNull
    public Set<Class<Object>> h() {
        return d0.f39238a;
    }

    @NotNull
    public Map<Class<?>, List<Class<?>>> i() {
        return l0.d();
    }

    public final void j() {
        g().S().X();
        if (!g().S().k0()) {
            i iVar = this.f24037d;
            if (iVar.f24004f.compareAndSet(false, true)) {
                Executor executor = iVar.f23999a.f24035b;
                if (executor != null) {
                    executor.execute(iVar.f24010m);
                } else {
                    Intrinsics.k("internalQueryExecutor");
                    throw null;
                }
            }
        }
    }

    public final boolean k() {
        Boolean bool;
        r4.b bVar = this.f24034a;
        if (bVar != null) {
            bool = Boolean.valueOf(bVar.isOpen());
        } else {
            bool = null;
        }
        return Intrinsics.a(bool, Boolean.TRUE);
    }

    @NotNull
    public final Cursor l(@NotNull r4.e query, CancellationSignal cancellationSignal) {
        Intrinsics.checkNotNullParameter(query, "query");
        a();
        b();
        if (cancellationSignal != null) {
            return g().S().t(query, cancellationSignal);
        }
        return g().S().R(query);
    }

    public final <V> V m(@NotNull Callable<V> body) {
        Intrinsics.checkNotNullParameter(body, "body");
        c();
        try {
            V call = body.call();
            n();
            return call;
        } finally {
            j();
        }
    }

    public final void n() {
        g().S().K();
    }
}
