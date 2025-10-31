package hh;

import android.content.Context;
import android.util.Log;
import androidx.datastore.core.CorruptionException;
import fh.s;
import fh.t;
import fh.y;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.z;
import org.jetbrains.annotations.NotNull;

/* compiled from: SessionsSettings.kt */
/* loaded from: classes2.dex */
public final class h {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final b f15818c = new b();

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final l1.c f15819d = a7.g.L(t.f13949b, new k1.b(a.f15822a));

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final j f15820a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final j f15821b;

    /* compiled from: SessionsSettings.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function1<CorruptionException, m1.e> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f15822a = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final m1.e invoke(CorruptionException corruptionException) {
            CorruptionException ex = corruptionException;
            Intrinsics.checkNotNullParameter(ex, "ex");
            Log.w("SessionsSettings", "CorruptionException in settings DataStore in " + s.b() + '.', ex);
            return new m1.a(true, 1);
        }
    }

    /* compiled from: SessionsSettings.kt */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ ts.h<Object>[] f15823a;

        static {
            ms.t tVar = new ms.t(b.class);
            z.f23717a.getClass();
            f15823a = new ts.h[]{tVar};
        }
    }

    /* compiled from: SessionsSettings.kt */
    @es.e(c = "com.google.firebase.sessions.settings.SessionsSettings", f = "SessionsSettings.kt", l = {138, 139}, m = "updateSettings")
    /* loaded from: classes2.dex */
    public static final class c extends es.c {

        /* renamed from: a, reason: collision with root package name */
        public h f15824a;

        /* renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f15825b;

        /* renamed from: d, reason: collision with root package name */
        public int f15827d;

        public c(cs.a<? super c> aVar) {
            super(aVar);
        }

        @Override // es.a
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f15825b = obj;
            this.f15827d |= Integer.MIN_VALUE;
            return h.this.b(this);
        }
    }

    public h(@NotNull fe.f firebaseApp, @NotNull CoroutineContext blockingDispatcher, @NotNull CoroutineContext backgroundDispatcher, @NotNull gg.c firebaseInstallationsApi) {
        Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
        Intrinsics.checkNotNullParameter(blockingDispatcher, "blockingDispatcher");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(firebaseInstallationsApi, "firebaseInstallationsApi");
        firebaseApp.a();
        Context context = firebaseApp.f13782a;
        Intrinsics.checkNotNullExpressionValue(context, "firebaseApp.applicationContext");
        y.f13984a.getClass();
        fh.b a10 = y.a(firebaseApp);
        hh.b localOverrideSettings = new hh.b(context);
        f fVar = new f(a10, blockingDispatcher);
        f15818c.getClass();
        d remoteSettings = new d(backgroundDispatcher, firebaseInstallationsApi, a10, fVar, (j1.h) f15819d.a(context, b.f15823a[0]));
        Intrinsics.checkNotNullParameter(localOverrideSettings, "localOverrideSettings");
        Intrinsics.checkNotNullParameter(remoteSettings, "remoteSettings");
        this.f15820a = localOverrideSettings;
        this.f15821b = remoteSettings;
    }

    public final double a() {
        boolean z10;
        Double d5 = this.f15820a.d();
        boolean z11 = true;
        if (d5 != null) {
            double doubleValue = d5.doubleValue();
            if (0.0d <= doubleValue && doubleValue <= 1.0d) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return doubleValue;
            }
        }
        Double d10 = this.f15821b.d();
        if (d10 != null) {
            double doubleValue2 = d10.doubleValue();
            if (0.0d > doubleValue2 || doubleValue2 > 1.0d) {
                z11 = false;
            }
            if (z11) {
                return doubleValue2;
            }
        }
        return 1.0d;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0056 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(@NotNull cs.a<? super Unit> aVar) {
        c cVar;
        ds.a aVar2;
        int i10;
        h hVar;
        j jVar;
        if (aVar instanceof c) {
            cVar = (c) aVar;
            int i11 = cVar.f15827d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                cVar.f15827d = i11 - Integer.MIN_VALUE;
                Object obj = cVar.f15825b;
                aVar2 = ds.a.COROUTINE_SUSPENDED;
                i10 = cVar.f15827d;
                if (i10 == 0) {
                    if (i10 != 1) {
                        if (i10 == 2) {
                            yr.i.b(obj);
                            return Unit.f21786a;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    hVar = cVar.f15824a;
                    yr.i.b(obj);
                } else {
                    yr.i.b(obj);
                    cVar.f15824a = this;
                    cVar.f15827d = 1;
                    if (this.f15820a.a(cVar) == aVar2) {
                        return aVar2;
                    }
                    hVar = this;
                }
                jVar = hVar.f15821b;
                cVar.f15824a = null;
                cVar.f15827d = 2;
                if (jVar.a(cVar) == aVar2) {
                    return aVar2;
                }
                return Unit.f21786a;
            }
        }
        cVar = new c(aVar);
        Object obj2 = cVar.f15825b;
        aVar2 = ds.a.COROUTINE_SUSPENDED;
        i10 = cVar.f15827d;
        if (i10 == 0) {
        }
        jVar = hVar.f15821b;
        cVar.f15824a = null;
        cVar.f15827d = 2;
        if (jVar.a(cVar) == aVar2) {
        }
        return Unit.f21786a;
    }
}
