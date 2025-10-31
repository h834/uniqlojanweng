package hh;

import com.facebook.stetho.websocket.CloseCodes;
import java.util.Map;
import java.util.concurrent.locks.LockSupport;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import m1.e;
import org.jetbrains.annotations.NotNull;
import ws.b0;
import ws.c1;
import ws.g0;
import ws.i0;
import ws.k2;
import ws.w;
import ws.w0;
import ws.w1;
import zr.l0;

/* compiled from: SettingsCache.kt */
/* loaded from: classes2.dex */
public final class i {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final e.a<Boolean> f15828c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final e.a<Double> f15829d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public static final e.a<Integer> f15830e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public static final e.a<Integer> f15831f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public static final e.a<Long> f15832g;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final j1.h<m1.e> f15833a;

    /* renamed from: b, reason: collision with root package name */
    public g f15834b;

    /* compiled from: SettingsCache.kt */
    @es.e(c = "com.google.firebase.sessions.settings.SettingsCache$1", f = "SettingsCache.kt", l = {46}, m = "invokeSuspend")
    /* loaded from: classes2.dex */
    public static final class a extends es.j implements Function2<g0, cs.a<? super Unit>, Object> {

        /* renamed from: a, reason: collision with root package name */
        public i f15835a;

        /* renamed from: b, reason: collision with root package name */
        public int f15836b;

        public a(cs.a<? super a> aVar) {
            super(2, aVar);
        }

        @Override // es.a
        @NotNull
        public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
            return new a(aVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(g0 g0Var, cs.a<? super Unit> aVar) {
            return ((a) create(g0Var, aVar)).invokeSuspend(Unit.f21786a);
        }

        @Override // es.a
        public final Object invokeSuspend(@NotNull Object obj) {
            i iVar;
            ds.a aVar = ds.a.COROUTINE_SUSPENDED;
            int i10 = this.f15836b;
            if (i10 != 0) {
                if (i10 == 1) {
                    iVar = this.f15835a;
                    yr.i.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                yr.i.b(obj);
                i iVar2 = i.this;
                zs.e<m1.e> a10 = iVar2.f15833a.a();
                this.f15835a = iVar2;
                this.f15836b = 1;
                Object b9 = zs.g.b(a10, this);
                if (b9 == aVar) {
                    return aVar;
                }
                iVar = iVar2;
                obj = b9;
            }
            i.a(iVar, new m1.a((Map<e.a<?>, Object>) l0.l(((m1.e) obj).a()), true));
            return Unit.f21786a;
        }
    }

    /* compiled from: SettingsCache.kt */
    @es.e(c = "com.google.firebase.sessions.settings.SettingsCache", f = "SettingsCache.kt", l = {119}, m = "updateConfigValue")
    /* loaded from: classes2.dex */
    public static final class b<T> extends es.c {

        /* renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f15838a;

        /* renamed from: c, reason: collision with root package name */
        public int f15840c;

        public b(cs.a<? super b> aVar) {
            super(aVar);
        }

        @Override // es.a
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f15838a = obj;
            this.f15840c |= Integer.MIN_VALUE;
            e.a<Boolean> aVar = i.f15828c;
            return i.this.c(null, null, this);
        }
    }

    /* compiled from: SettingsCache.kt */
    @es.e(c = "com.google.firebase.sessions.settings.SettingsCache$updateConfigValue$2", f = "SettingsCache.kt", l = {}, m = "invokeSuspend")
    /* loaded from: classes2.dex */
    public static final class c extends es.j implements Function2<m1.a, cs.a<? super Unit>, Object> {

        /* renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f15841a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ T f15842b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ e.a<T> f15843c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ i f15844d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(e.a aVar, i iVar, Object obj, cs.a aVar2) {
            super(2, aVar2);
            this.f15842b = obj;
            this.f15843c = aVar;
            this.f15844d = iVar;
        }

        @Override // es.a
        @NotNull
        public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
            c cVar = new c(this.f15843c, this.f15844d, this.f15842b, aVar);
            cVar.f15841a = obj;
            return cVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(m1.a aVar, cs.a<? super Unit> aVar2) {
            return ((c) create(aVar, aVar2)).invokeSuspend(Unit.f21786a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // es.a
        public final Object invokeSuspend(@NotNull Object obj) {
            ds.a aVar = ds.a.COROUTINE_SUSPENDED;
            yr.i.b(obj);
            m1.a aVar2 = (m1.a) this.f15841a;
            e.a<T> key = this.f15843c;
            Object obj2 = this.f15842b;
            if (obj2 != null) {
                aVar2.getClass();
                Intrinsics.checkNotNullParameter(key, "key");
                aVar2.d(key, obj2);
            } else {
                aVar2.getClass();
                Intrinsics.checkNotNullParameter(key, "key");
                aVar2.c();
                aVar2.f23034a.remove(key);
            }
            i.a(this.f15844d, aVar2);
            return Unit.f21786a;
        }
    }

    static {
        Intrinsics.checkNotNullParameter("firebase_sessions_enabled", "name");
        f15828c = new e.a<>("firebase_sessions_enabled");
        Intrinsics.checkNotNullParameter("firebase_sessions_sampling_rate", "name");
        f15829d = new e.a<>("firebase_sessions_sampling_rate");
        Intrinsics.checkNotNullParameter("firebase_sessions_restart_timeout", "name");
        f15830e = new e.a<>("firebase_sessions_restart_timeout");
        Intrinsics.checkNotNullParameter("firebase_sessions_cache_duration", "name");
        f15831f = new e.a<>("firebase_sessions_cache_duration");
        Intrinsics.checkNotNullParameter("firebase_sessions_cache_updated_time", "name");
        f15832g = new e.a<>("firebase_sessions_cache_updated_time");
    }

    public i(@NotNull j1.h<m1.e> dataStore) {
        long j10;
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        this.f15833a = dataStore;
        a aVar = new a(null);
        kotlin.coroutines.e eVar = kotlin.coroutines.e.f21798a;
        Thread currentThread = Thread.currentThread();
        d.a aVar2 = kotlin.coroutines.d.f21796l;
        eVar.get(aVar2);
        c1 context = k2.a();
        Intrinsics.checkNotNullParameter(context, "context");
        CoroutineContext a10 = b0.a(eVar, context, true);
        dt.c cVar = w0.f35006a;
        if (a10 != cVar && a10.get(aVar2) == null) {
            a10 = a10.plus(cVar);
        }
        ws.f fVar = new ws.f(a10, currentThread, context);
        i0.DEFAULT.invoke(aVar, fVar, fVar);
        c1 c1Var = fVar.f34932e;
        if (c1Var != null) {
            int i10 = c1.f34906f;
            c1Var.L0(false);
        }
        while (!Thread.interrupted()) {
            try {
                if (c1Var != null) {
                    j10 = c1Var.N0();
                } else {
                    j10 = Long.MAX_VALUE;
                }
                if (!fVar.isCompleted()) {
                    LockSupport.parkNanos(fVar, j10);
                } else {
                    Object a11 = w1.a(fVar.F());
                    w wVar = a11 instanceof w ? (w) a11 : null;
                    if (wVar == null) {
                        return;
                    } else {
                        throw wVar.f35005a;
                    }
                }
            } finally {
                if (c1Var != null) {
                    int i11 = c1.f34906f;
                    c1Var.J0(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        fVar.s(interruptedException);
        throw interruptedException;
    }

    public static final void a(i iVar, m1.a aVar) {
        iVar.getClass();
        iVar.f15834b = new g((Boolean) aVar.b(f15828c), (Double) aVar.b(f15829d), (Integer) aVar.b(f15830e), (Integer) aVar.b(f15831f), (Long) aVar.b(f15832g));
    }

    public final boolean b() {
        Integer num;
        g gVar = this.f15834b;
        if (gVar != null) {
            if (gVar != null) {
                Long l10 = gVar.f15817e;
                if (l10 != null && (num = gVar.f15816d) != null && (System.currentTimeMillis() - l10.longValue()) / CloseCodes.NORMAL_CLOSURE < num.intValue()) {
                    return false;
                }
                return true;
            }
            Intrinsics.k("sessionConfigs");
            throw null;
        }
        Intrinsics.k("sessionConfigs");
        throw null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(1:21))|11|12|13))|24|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0049, code lost:
    
        android.util.Log.w("SettingsCache", "Failed to update cache config value: " + r6);
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <T> Object c(e.a<T> aVar, T t7, cs.a<? super Unit> aVar2) {
        b bVar;
        int i10;
        if (aVar2 instanceof b) {
            bVar = (b) aVar2;
            int i11 = bVar.f15840c;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                bVar.f15840c = i11 - Integer.MIN_VALUE;
                Object obj = bVar.f15838a;
                ds.a aVar3 = ds.a.COROUTINE_SUSPENDED;
                i10 = bVar.f15840c;
                if (i10 == 0) {
                    if (i10 == 1) {
                        yr.i.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    yr.i.b(obj);
                    j1.h<m1.e> hVar = this.f15833a;
                    c cVar = new c(aVar, this, t7, null);
                    bVar.f15840c = 1;
                    if (hVar.b(new m1.f(cVar, null), bVar) == aVar3) {
                        return aVar3;
                    }
                }
                return Unit.f21786a;
            }
        }
        bVar = new b(aVar2);
        Object obj2 = bVar.f15838a;
        ds.a aVar32 = ds.a.COROUTINE_SUSPENDED;
        i10 = bVar.f15840c;
        if (i10 == 0) {
        }
        return Unit.f21786a;
    }
}
