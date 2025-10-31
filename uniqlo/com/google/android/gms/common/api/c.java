package com.google.android.gms.common.api;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.a.d;
import com.google.android.gms.common.api.d;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import com.google.android.gms.common.api.internal.a1;
import com.google.android.gms.common.api.internal.g0;
import com.google.android.gms.common.api.internal.h1;
import com.google.android.gms.common.api.internal.j;
import com.google.android.gms.common.api.internal.j1;
import com.google.android.gms.common.api.internal.k0;
import com.google.android.gms.common.api.internal.k1;
import com.google.android.gms.common.api.internal.o;
import com.google.android.gms.common.api.internal.q;
import com.google.android.gms.common.api.internal.q0;
import com.google.android.gms.common.api.internal.s;
import com.google.android.gms.common.api.internal.u;
import com.google.android.gms.common.api.internal.y;
import com.google.android.gms.common.api.internal.z;
import com.google.android.gms.common.internal.e;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.internal.base.zau;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.util.Collection;
import java.util.Collections;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public abstract class c<O extends a.d> {

    @NonNull
    protected final com.google.android.gms.common.api.internal.f zaa;
    private final Context zab;
    private final String zac;
    private final com.google.android.gms.common.api.a zad;
    private final a.d zae;
    private final com.google.android.gms.common.api.internal.a zaf;
    private final Looper zag;
    private final int zah;
    private final d zai;
    private final q zaj;

    /* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: c, reason: collision with root package name */
        @NonNull
        public static final a f8499c = new a(new a7.g(), Looper.getMainLooper());

        /* renamed from: a, reason: collision with root package name */
        @NonNull
        public final q f8500a;

        /* renamed from: b, reason: collision with root package name */
        @NonNull
        public final Looper f8501b;

        public a(q qVar, Looper looper) {
            this.f8500a = qVar;
            this.f8501b = looper;
        }
    }

    public c(@NonNull Activity activity, @NonNull com.google.android.gms.common.api.a<O> aVar, @NonNull O o10, @NonNull a aVar2) {
        this(activity, activity, aVar, o10, aVar2);
    }

    private final com.google.android.gms.common.api.internal.c zad(int i10, @NonNull com.google.android.gms.common.api.internal.c cVar) {
        cVar.zak();
        com.google.android.gms.common.api.internal.f fVar = this.zaa;
        fVar.getClass();
        q0 q0Var = new q0(new h1(i10, cVar), fVar.f8540q.get(), this);
        zau zauVar = fVar.f8544v;
        zauVar.sendMessage(zauVar.obtainMessage(4, q0Var));
        return cVar;
    }

    private final Task zae(int i10, @NonNull s sVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        q qVar = this.zaj;
        com.google.android.gms.common.api.internal.f fVar = this.zaa;
        fVar.getClass();
        fVar.f(taskCompletionSource, sVar.f8629c, this);
        q0 q0Var = new q0(new j1(i10, sVar, taskCompletionSource, qVar), fVar.f8540q.get(), this);
        zau zauVar = fVar.f8544v;
        zauVar.sendMessage(zauVar.obtainMessage(4, q0Var));
        return taskCompletionSource.getTask();
    }

    @NonNull
    public d asGoogleApiClient() {
        return this.zai;
    }

    @NonNull
    public e.a createClientSettingsBuilder() {
        Account H;
        Collection emptySet;
        GoogleSignInAccount D;
        e.a aVar = new e.a();
        a.d dVar = this.zae;
        if ((dVar instanceof a.d.b) && (D = ((a.d.b) dVar).D()) != null) {
            String str = D.f8436d;
            if (str != null) {
                H = new Account(str, "com.google");
            }
            H = null;
        } else {
            a.d dVar2 = this.zae;
            if (dVar2 instanceof a.d.InterfaceC0106a) {
                H = ((a.d.InterfaceC0106a) dVar2).H();
            }
            H = null;
        }
        aVar.f8696a = H;
        a.d dVar3 = this.zae;
        if (dVar3 instanceof a.d.b) {
            GoogleSignInAccount D2 = ((a.d.b) dVar3).D();
            if (D2 == null) {
                emptySet = Collections.emptySet();
            } else {
                emptySet = D2.X();
            }
        } else {
            emptySet = Collections.emptySet();
        }
        if (aVar.f8697b == null) {
            aVar.f8697b = new w.d();
        }
        aVar.f8697b.addAll(emptySet);
        aVar.f8699d = this.zab.getClass().getName();
        aVar.f8698c = this.zab.getPackageName();
        return aVar;
    }

    @NonNull
    public Task<Boolean> disconnectService() {
        com.google.android.gms.common.api.internal.f fVar = this.zaa;
        fVar.getClass();
        z zVar = new z(getApiKey());
        zau zauVar = fVar.f8544v;
        zauVar.sendMessage(zauVar.obtainMessage(14, zVar));
        return zVar.f8667b.getTask();
    }

    @NonNull
    public <A extends a.b, T extends com.google.android.gms.common.api.internal.c<? extends g, A>> T doBestEffortWrite(@NonNull T t7) {
        zad(2, t7);
        return t7;
    }

    @NonNull
    public <A extends a.b, T extends com.google.android.gms.common.api.internal.c<? extends g, A>> T doRead(@NonNull T t7) {
        zad(0, t7);
        return t7;
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    @Deprecated
    public <A extends a.b, T extends com.google.android.gms.common.api.internal.n<A, ?>, U extends u<A, ?>> Task<Void> doRegisterEventListener(@NonNull T t7, @NonNull U u) {
        r.j(t7);
        r.j(u);
        r.k(t7.f8590a.f8575c, "Listener has already been released.");
        r.k(u.f8644a, "Listener has already been released.");
        r.a("Listener registration and unregistration methods must be constructed with the same ListenerHolder.", p.a(t7.f8590a.f8575c, u.f8644a));
        return this.zaa.h(this, t7, u, new Runnable() { // from class: com.google.android.gms.common.api.k
            @Override // java.lang.Runnable
            public final void run() {
            }
        });
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    public Task<Boolean> doUnregisterEventListener(@NonNull j.a<?> aVar) {
        return doUnregisterEventListener(aVar, 0);
    }

    @NonNull
    public <A extends a.b, T extends com.google.android.gms.common.api.internal.c<? extends g, A>> T doWrite(@NonNull T t7) {
        zad(1, t7);
        return t7;
    }

    public String getApiFallbackAttributionTag(@NonNull Context context) {
        return null;
    }

    @NonNull
    public final com.google.android.gms.common.api.internal.a<O> getApiKey() {
        return this.zaf;
    }

    @NonNull
    public O getApiOptions() {
        return (O) this.zae;
    }

    @NonNull
    public Context getApplicationContext() {
        return this.zab;
    }

    public String getContextAttributionTag() {
        return this.zac;
    }

    @Deprecated
    public String getContextFeatureId() {
        return this.zac;
    }

    @NonNull
    public Looper getLooper() {
        return this.zag;
    }

    @NonNull
    public <L> com.google.android.gms.common.api.internal.j<L> registerListener(@NonNull L l10, @NonNull String str) {
        return com.google.android.gms.common.api.internal.k.a(this.zag, l10, str);
    }

    public final int zaa() {
        return this.zah;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final a.f zab(Looper looper, g0 g0Var) {
        e.a createClientSettingsBuilder = createClientSettingsBuilder();
        com.google.android.gms.common.internal.e eVar = new com.google.android.gms.common.internal.e(createClientSettingsBuilder.f8696a, createClientSettingsBuilder.f8697b, createClientSettingsBuilder.f8698c, createClientSettingsBuilder.f8699d);
        a.AbstractC0105a abstractC0105a = this.zad.f8495a;
        r.j(abstractC0105a);
        a.f buildClient = abstractC0105a.buildClient(this.zab, looper, eVar, (com.google.android.gms.common.internal.e) this.zae, (d.a) g0Var, (d.b) g0Var);
        String contextAttributionTag = getContextAttributionTag();
        if (contextAttributionTag != null && (buildClient instanceof com.google.android.gms.common.internal.c)) {
            ((com.google.android.gms.common.internal.c) buildClient).setAttributionTag(contextAttributionTag);
        }
        if (contextAttributionTag != null && (buildClient instanceof com.google.android.gms.common.api.internal.l)) {
            ((com.google.android.gms.common.api.internal.l) buildClient).getClass();
        }
        return buildClient;
    }

    public final a1 zac(Context context, Handler handler) {
        e.a createClientSettingsBuilder = createClientSettingsBuilder();
        return new a1(context, handler, new com.google.android.gms.common.internal.e(createClientSettingsBuilder.f8696a, createClientSettingsBuilder.f8697b, createClientSettingsBuilder.f8698c, createClientSettingsBuilder.f8699d));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public c(@NonNull Activity activity, @NonNull com.google.android.gms.common.api.a<O> aVar, @NonNull O o10, @NonNull q qVar) {
        this(activity, (com.google.android.gms.common.api.a) aVar, (a.d) o10, new a(qVar, r0));
        if (qVar != null) {
            Looper mainLooper = activity.getMainLooper();
            r.k(mainLooper, "Looper must not be null.");
            return;
        }
        throw new NullPointerException("StatusExceptionMapper must not be null.");
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    public <TResult, A extends a.b> Task<TResult> doBestEffortWrite(@NonNull s<A, TResult> sVar) {
        return zae(2, sVar);
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    public <TResult, A extends a.b> Task<TResult> doRead(@NonNull s<A, TResult> sVar) {
        return zae(0, sVar);
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    public Task<Boolean> doUnregisterEventListener(@NonNull j.a<?> aVar, int i10) {
        if (aVar != null) {
            com.google.android.gms.common.api.internal.f fVar = this.zaa;
            fVar.getClass();
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            fVar.f(taskCompletionSource, i10, this);
            q0 q0Var = new q0(new k1(aVar, taskCompletionSource), fVar.f8540q.get(), this);
            zau zauVar = fVar.f8544v;
            zauVar.sendMessage(zauVar.obtainMessage(13, q0Var));
            return taskCompletionSource.getTask();
        }
        throw new NullPointerException("Listener key cannot be null.");
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    public <TResult, A extends a.b> Task<TResult> doWrite(@NonNull s<A, TResult> sVar) {
        return zae(1, sVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated
    public c(@NonNull Context context, @NonNull com.google.android.gms.common.api.a<O> aVar, @NonNull O o10, @NonNull q qVar) {
        this(context, aVar, o10, new a(qVar, Looper.getMainLooper()));
        if (qVar != null) {
            return;
        }
        throw new NullPointerException("StatusExceptionMapper must not be null.");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated
    public c(@NonNull Context context, @NonNull com.google.android.gms.common.api.a<O> aVar, @NonNull O o10, @NonNull Looper looper, @NonNull q qVar) {
        this(context, aVar, o10, new a(qVar, looper));
        if (looper == null) {
            throw new NullPointerException("Looper must not be null.");
        }
        if (qVar != null) {
            return;
        }
        throw new NullPointerException("StatusExceptionMapper must not be null.");
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    public <A extends a.b> Task<Void> doRegisterEventListener(@NonNull o<A, ?> oVar) {
        r.j(oVar);
        r.k(oVar.f8601a.f8590a.f8575c, "Listener has already been released.");
        r.k(oVar.f8602b.f8644a, "Listener has already been released.");
        return this.zaa.h(this, oVar.f8601a, oVar.f8602b, new Runnable() { // from class: com.google.android.gms.common.api.internal.s0
            @Override // java.lang.Runnable
            public final void run() {
            }
        });
    }

    private c(@NonNull Context context, Activity activity, com.google.android.gms.common.api.a aVar, a.d dVar, a aVar2) {
        String apiFallbackAttributionTag;
        if (context == null) {
            throw new NullPointerException("Null context is not permitted.");
        }
        if (aVar == null) {
            throw new NullPointerException("Api must not be null.");
        }
        if (aVar2 != null) {
            Context applicationContext = context.getApplicationContext();
            r.k(applicationContext, "The provided context did not have an application context.");
            this.zab = applicationContext;
            if (Build.VERSION.SDK_INT >= 30) {
                apiFallbackAttributionTag = context.getAttributionTag();
            } else {
                apiFallbackAttributionTag = getApiFallbackAttributionTag(context);
            }
            this.zac = apiFallbackAttributionTag;
            this.zad = aVar;
            this.zae = dVar;
            this.zag = aVar2.f8501b;
            com.google.android.gms.common.api.internal.a aVar3 = new com.google.android.gms.common.api.internal.a(aVar, dVar, apiFallbackAttributionTag);
            this.zaf = aVar3;
            this.zai = new k0(this);
            com.google.android.gms.common.api.internal.f g4 = com.google.android.gms.common.api.internal.f.g(applicationContext);
            this.zaa = g4;
            this.zah = g4.f8539p.getAndIncrement();
            this.zaj = aVar2.f8500a;
            if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
                com.google.android.gms.common.api.internal.i fragment = LifecycleCallback.getFragment(activity);
                y yVar = (y) fragment.d(y.class, "ConnectionlessLifecycleHelper");
                yVar = yVar == null ? new y(fragment, g4, fb.e.f13684d) : yVar;
                yVar.f8662e.add(aVar3);
                g4.a(yVar);
            }
            zau zauVar = g4.f8544v;
            zauVar.sendMessage(zauVar.obtainMessage(7, this));
            return;
        }
        throw new NullPointerException("Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
    }

    public c(@NonNull Context context, @NonNull com.google.android.gms.common.api.a<O> aVar, @NonNull O o10, @NonNull a aVar2) {
        this(context, (Activity) null, aVar, o10, aVar2);
    }
}
