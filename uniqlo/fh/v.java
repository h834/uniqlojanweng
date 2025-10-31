package fh;

import android.content.Context;
import android.util.Log;
import androidx.datastore.core.CorruptionException;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import m1.e;
import org.jetbrains.annotations.NotNull;

/* compiled from: SessionDatastore.kt */
/* loaded from: classes2.dex */
public final class v implements u {

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public static final c f13950e = new c();

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public static final l1.c f13951f = a7.g.L(t.f13948a, new k1.b(b.f13959a));

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f13952a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final CoroutineContext f13953b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final AtomicReference<o> f13954c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final f f13955d;

    /* compiled from: SessionDatastore.kt */
    @es.e(c = "com.google.firebase.sessions.SessionDatastoreImpl$1", f = "SessionDatastore.kt", l = {82}, m = "invokeSuspend")
    /* loaded from: classes2.dex */
    public static final class a extends es.j implements Function2<ws.g0, cs.a<? super Unit>, Object> {

        /* renamed from: a, reason: collision with root package name */
        public int f13956a;

        /* compiled from: SessionDatastore.kt */
        /* renamed from: fh.v$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C0185a<T> implements zs.f {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ v f13958a;

            public C0185a(v vVar) {
                this.f13958a = vVar;
            }

            @Override // zs.f
            public final Object d(Object obj, cs.a aVar) {
                this.f13958a.f13954c.set((o) obj);
                return Unit.f21786a;
            }
        }

        public a(cs.a<? super a> aVar) {
            super(2, aVar);
        }

        @Override // es.a
        @NotNull
        public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
            return new a(aVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws.g0 g0Var, cs.a<? super Unit> aVar) {
            return ((a) create(g0Var, aVar)).invokeSuspend(Unit.f21786a);
        }

        @Override // es.a
        public final Object invokeSuspend(@NotNull Object obj) {
            ds.a aVar = ds.a.COROUTINE_SUSPENDED;
            int i10 = this.f13956a;
            if (i10 != 0) {
                if (i10 == 1) {
                    yr.i.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                yr.i.b(obj);
                v vVar = v.this;
                f fVar = vVar.f13955d;
                C0185a c0185a = new C0185a(vVar);
                this.f13956a = 1;
                if (fVar.a(c0185a, this) == aVar) {
                    return aVar;
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: SessionDatastore.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<CorruptionException, m1.e> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f13959a = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final m1.e invoke(CorruptionException corruptionException) {
            CorruptionException ex = corruptionException;
            Intrinsics.checkNotNullParameter(ex, "ex");
            Log.w("FirebaseSessionsRepo", "CorruptionException in sessions DataStore in " + s.b() + '.', ex);
            return new m1.a(true, 1);
        }
    }

    /* compiled from: SessionDatastore.kt */
    /* loaded from: classes2.dex */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ ts.h<Object>[] f13960a;

        static {
            ms.t tVar = new ms.t(c.class);
            ms.z.f23717a.getClass();
            f13960a = new ts.h[]{tVar};
        }
    }

    /* compiled from: SessionDatastore.kt */
    /* loaded from: classes2.dex */
    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public static final e.a<String> f13961a;

        static {
            Intrinsics.checkNotNullParameter("session_id", "name");
            f13961a = new e.a<>("session_id");
        }
    }

    /* compiled from: SessionDatastore.kt */
    @es.e(c = "com.google.firebase.sessions.SessionDatastoreImpl$firebaseSessionDataFlow$1", f = "SessionDatastore.kt", l = {76}, m = "invokeSuspend")
    /* loaded from: classes2.dex */
    public static final class e extends es.j implements ls.n<zs.f<? super m1.e>, Throwable, cs.a<? super Unit>, Object> {

        /* renamed from: a, reason: collision with root package name */
        public int f13962a;

        /* renamed from: b, reason: collision with root package name */
        public /* synthetic */ zs.f f13963b;

        /* renamed from: c, reason: collision with root package name */
        public /* synthetic */ Throwable f13964c;

        public e(cs.a<? super e> aVar) {
            super(3, aVar);
        }

        @Override // ls.n
        public final Object a(zs.f<? super m1.e> fVar, Throwable th2, cs.a<? super Unit> aVar) {
            e eVar = new e(aVar);
            eVar.f13963b = fVar;
            eVar.f13964c = th2;
            return eVar.invokeSuspend(Unit.f21786a);
        }

        @Override // es.a
        public final Object invokeSuspend(@NotNull Object obj) {
            ds.a aVar = ds.a.COROUTINE_SUSPENDED;
            int i10 = this.f13962a;
            if (i10 != 0) {
                if (i10 == 1) {
                    yr.i.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                yr.i.b(obj);
                zs.f fVar = this.f13963b;
                Log.e("FirebaseSessionsRepo", "Error reading stored session data.", this.f13964c);
                m1.a aVar2 = new m1.a(true, 1);
                this.f13963b = null;
                this.f13962a = 1;
                if (fVar.d(aVar2, this) == aVar) {
                    return aVar;
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: SafeCollector.common.kt */
    /* loaded from: classes2.dex */
    public static final class f implements zs.e<o> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ zs.e f13965a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ v f13966b;

        /* compiled from: Emitters.kt */
        /* loaded from: classes2.dex */
        public static final class a<T> implements zs.f {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ zs.f f13967a;

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ v f13968b;

            /* compiled from: Emitters.kt */
            @es.e(c = "com.google.firebase.sessions.SessionDatastoreImpl$special$$inlined$map$1$2", f = "SessionDatastore.kt", l = {223}, m = "emit")
            /* renamed from: fh.v$f$a$a, reason: collision with other inner class name */
            /* loaded from: classes2.dex */
            public static final class C0186a extends es.c {

                /* renamed from: a, reason: collision with root package name */
                public /* synthetic */ Object f13969a;

                /* renamed from: b, reason: collision with root package name */
                public int f13970b;

                public C0186a(cs.a aVar) {
                    super(aVar);
                }

                @Override // es.a
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f13969a = obj;
                    this.f13970b |= Integer.MIN_VALUE;
                    return a.this.d(null, this);
                }
            }

            public a(zs.f fVar, v vVar) {
                this.f13967a = fVar;
                this.f13968b = vVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
            @Override // zs.f
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object d(Object obj, @NotNull cs.a aVar) {
                C0186a c0186a;
                int i10;
                if (aVar instanceof C0186a) {
                    c0186a = (C0186a) aVar;
                    int i11 = c0186a.f13970b;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c0186a.f13970b = i11 - Integer.MIN_VALUE;
                        Object obj2 = c0186a.f13969a;
                        ds.a aVar2 = ds.a.COROUTINE_SUSPENDED;
                        i10 = c0186a.f13970b;
                        if (i10 == 0) {
                            if (i10 == 1) {
                                yr.i.b(obj2);
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            yr.i.b(obj2);
                            c cVar = v.f13950e;
                            this.f13968b.getClass();
                            o oVar = new o((String) ((m1.e) obj).b(d.f13961a));
                            c0186a.f13970b = 1;
                            if (this.f13967a.d(oVar, c0186a) == aVar2) {
                                return aVar2;
                            }
                        }
                        return Unit.f21786a;
                    }
                }
                c0186a = new C0186a(aVar);
                Object obj22 = c0186a.f13969a;
                ds.a aVar22 = ds.a.COROUTINE_SUSPENDED;
                i10 = c0186a.f13970b;
                if (i10 == 0) {
                }
                return Unit.f21786a;
            }
        }

        public f(zs.j jVar, v vVar) {
            this.f13965a = jVar;
            this.f13966b = vVar;
        }

        @Override // zs.e
        public final Object a(@NotNull zs.f<? super o> fVar, @NotNull cs.a aVar) {
            Object a10 = this.f13965a.a(new a(fVar, this.f13966b), aVar);
            if (a10 == ds.a.COROUTINE_SUSPENDED) {
                return a10;
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: SessionDatastore.kt */
    @es.e(c = "com.google.firebase.sessions.SessionDatastoreImpl$updateSessionId$1", f = "SessionDatastore.kt", l = {89}, m = "invokeSuspend")
    /* loaded from: classes2.dex */
    public static final class g extends es.j implements Function2<ws.g0, cs.a<? super Unit>, Object> {

        /* renamed from: a, reason: collision with root package name */
        public int f13972a;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f13974c;

        /* compiled from: SessionDatastore.kt */
        @es.e(c = "com.google.firebase.sessions.SessionDatastoreImpl$updateSessionId$1$1", f = "SessionDatastore.kt", l = {}, m = "invokeSuspend")
        /* loaded from: classes2.dex */
        public static final class a extends es.j implements Function2<m1.a, cs.a<? super Unit>, Object> {

            /* renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f13975a;

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ String f13976b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, cs.a<? super a> aVar) {
                super(2, aVar);
                this.f13976b = str;
            }

            @Override // es.a
            @NotNull
            public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
                a aVar2 = new a(this.f13976b, aVar);
                aVar2.f13975a = obj;
                return aVar2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(m1.a aVar, cs.a<? super Unit> aVar2) {
                return ((a) create(aVar, aVar2)).invokeSuspend(Unit.f21786a);
            }

            @Override // es.a
            public final Object invokeSuspend(@NotNull Object obj) {
                ds.a aVar = ds.a.COROUTINE_SUSPENDED;
                yr.i.b(obj);
                m1.a aVar2 = (m1.a) this.f13975a;
                e.a<String> key = d.f13961a;
                aVar2.getClass();
                Intrinsics.checkNotNullParameter(key, "key");
                aVar2.d(key, this.f13976b);
                return Unit.f21786a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, cs.a<? super g> aVar) {
            super(2, aVar);
            this.f13974c = str;
        }

        @Override // es.a
        @NotNull
        public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
            return new g(this.f13974c, aVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws.g0 g0Var, cs.a<? super Unit> aVar) {
            return ((g) create(g0Var, aVar)).invokeSuspend(Unit.f21786a);
        }

        @Override // es.a
        public final Object invokeSuspend(@NotNull Object obj) {
            ds.a aVar = ds.a.COROUTINE_SUSPENDED;
            int i10 = this.f13972a;
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        yr.i.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    yr.i.b(obj);
                    c cVar = v.f13950e;
                    Context context = v.this.f13952a;
                    cVar.getClass();
                    j1.h hVar = (j1.h) v.f13951f.a(context, c.f13960a[0]);
                    a aVar2 = new a(this.f13974c, null);
                    this.f13972a = 1;
                    if (hVar.b(new m1.f(aVar2, null), this) == aVar) {
                        return aVar;
                    }
                }
            } catch (IOException e10) {
                Log.w("FirebaseSessionsRepo", "Failed to update session Id: " + e10);
            }
            return Unit.f21786a;
        }
    }

    public v(@NotNull Context context, @NotNull CoroutineContext backgroundDispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        this.f13952a = context;
        this.f13953b = backgroundDispatcher;
        this.f13954c = new AtomicReference<>();
        f13950e.getClass();
        this.f13955d = new f(new zs.j(((j1.h) f13951f.a(context, c.f13960a[0])).a(), new e(null)), this);
        ws.h.c(ws.h0.a(backgroundDispatcher), null, new a(null), 3);
    }

    @Override // fh.u
    public final String a() {
        o oVar = this.f13954c.get();
        if (oVar != null) {
            return oVar.f13936a;
        }
        return null;
    }

    @Override // fh.u
    public final void b(@NotNull String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        ws.h.c(ws.h0.a(this.f13953b), null, new g(sessionId, null), 3);
    }
}
