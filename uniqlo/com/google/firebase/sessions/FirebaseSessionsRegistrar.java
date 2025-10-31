package com.google.firebase.sessions;

import a2.d;
import a2.j;
import android.content.Context;
import androidx.annotation.Keep;
import ba.i;
import com.google.firebase.components.ComponentRegistrar;
import fe.f;
import fh.a0;
import fh.i0;
import fh.j0;
import fh.k;
import fh.n;
import fh.u;
import fh.v;
import fh.z;
import gg.c;
import hh.h;
import i2.x;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import me.b;
import org.jetbrains.annotations.NotNull;
import re.a;
import re.q;
import ws.d0;
import zr.p;

/* compiled from: FirebaseSessionsRegistrar.kt */
@Keep
@Metadata
/* loaded from: classes2.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @NotNull
    private static final a Companion = new a();

    @NotNull
    private static final String LIBRARY_NAME = "fire-sessions";

    @NotNull
    private static final q<d0> backgroundDispatcher;

    @NotNull
    private static final q<d0> blockingDispatcher;

    @NotNull
    private static final q<f> firebaseApp;

    @NotNull
    private static final q<c> firebaseInstallationsApi;

    @NotNull
    private static final q<i0> sessionLifecycleServiceBinder;

    @NotNull
    private static final q<h> sessionsSettings;

    @NotNull
    private static final q<i> transportFactory;

    /* compiled from: FirebaseSessionsRegistrar.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    static {
        q<f> a10 = q.a(f.class);
        Intrinsics.checkNotNullExpressionValue(a10, "unqualified(FirebaseApp::class.java)");
        firebaseApp = a10;
        q<c> a11 = q.a(c.class);
        Intrinsics.checkNotNullExpressionValue(a11, "unqualified(FirebaseInstallationsApi::class.java)");
        firebaseInstallationsApi = a11;
        q<d0> qVar = new q<>(me.a.class, d0.class);
        Intrinsics.checkNotNullExpressionValue(qVar, "qualified(Background::cl…neDispatcher::class.java)");
        backgroundDispatcher = qVar;
        q<d0> qVar2 = new q<>(b.class, d0.class);
        Intrinsics.checkNotNullExpressionValue(qVar2, "qualified(Blocking::clas…neDispatcher::class.java)");
        blockingDispatcher = qVar2;
        q<i> a12 = q.a(i.class);
        Intrinsics.checkNotNullExpressionValue(a12, "unqualified(TransportFactory::class.java)");
        transportFactory = a12;
        q<h> a13 = q.a(h.class);
        Intrinsics.checkNotNullExpressionValue(a13, "unqualified(SessionsSettings::class.java)");
        sessionsSettings = a13;
        q<i0> a14 = q.a(i0.class);
        Intrinsics.checkNotNullExpressionValue(a14, "unqualified(SessionLifec…erviceBinder::class.java)");
        sessionLifecycleServiceBinder = a14;
    }

    public static final n getComponents$lambda$0(re.b bVar) {
        Object c10 = bVar.c(firebaseApp);
        Intrinsics.checkNotNullExpressionValue(c10, "container[firebaseApp]");
        Object c11 = bVar.c(sessionsSettings);
        Intrinsics.checkNotNullExpressionValue(c11, "container[sessionsSettings]");
        Object c12 = bVar.c(backgroundDispatcher);
        Intrinsics.checkNotNullExpressionValue(c12, "container[backgroundDispatcher]");
        Object c13 = bVar.c(sessionLifecycleServiceBinder);
        Intrinsics.checkNotNullExpressionValue(c13, "container[sessionLifecycleServiceBinder]");
        return new n((f) c10, (h) c11, (CoroutineContext) c12, (i0) c13);
    }

    public static final fh.d0 getComponents$lambda$1(re.b bVar) {
        return new fh.d0(0);
    }

    public static final z getComponents$lambda$2(re.b bVar) {
        Object c10 = bVar.c(firebaseApp);
        Intrinsics.checkNotNullExpressionValue(c10, "container[firebaseApp]");
        f fVar = (f) c10;
        Object c11 = bVar.c(firebaseInstallationsApi);
        Intrinsics.checkNotNullExpressionValue(c11, "container[firebaseInstallationsApi]");
        c cVar = (c) c11;
        Object c12 = bVar.c(sessionsSettings);
        Intrinsics.checkNotNullExpressionValue(c12, "container[sessionsSettings]");
        h hVar = (h) c12;
        fg.b f10 = bVar.f(transportFactory);
        Intrinsics.checkNotNullExpressionValue(f10, "container.getProvider(transportFactory)");
        k kVar = new k(f10);
        Object c13 = bVar.c(backgroundDispatcher);
        Intrinsics.checkNotNullExpressionValue(c13, "container[backgroundDispatcher]");
        return new a0(fVar, cVar, hVar, kVar, (CoroutineContext) c13);
    }

    public static final h getComponents$lambda$3(re.b bVar) {
        Object c10 = bVar.c(firebaseApp);
        Intrinsics.checkNotNullExpressionValue(c10, "container[firebaseApp]");
        Object c11 = bVar.c(blockingDispatcher);
        Intrinsics.checkNotNullExpressionValue(c11, "container[blockingDispatcher]");
        Object c12 = bVar.c(backgroundDispatcher);
        Intrinsics.checkNotNullExpressionValue(c12, "container[backgroundDispatcher]");
        Object c13 = bVar.c(firebaseInstallationsApi);
        Intrinsics.checkNotNullExpressionValue(c13, "container[firebaseInstallationsApi]");
        return new h((f) c10, (CoroutineContext) c11, (CoroutineContext) c12, (c) c13);
    }

    public static final u getComponents$lambda$4(re.b bVar) {
        f fVar = (f) bVar.c(firebaseApp);
        fVar.a();
        Context context = fVar.f13782a;
        Intrinsics.checkNotNullExpressionValue(context, "container[firebaseApp].applicationContext");
        Object c10 = bVar.c(backgroundDispatcher);
        Intrinsics.checkNotNullExpressionValue(c10, "container[backgroundDispatcher]");
        return new v(context, (CoroutineContext) c10);
    }

    public static final i0 getComponents$lambda$5(re.b bVar) {
        Object c10 = bVar.c(firebaseApp);
        Intrinsics.checkNotNullExpressionValue(c10, "container[firebaseApp]");
        return new j0((f) c10);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @NotNull
    public List<re.a<? extends Object>> getComponents() {
        a.C0409a a10 = re.a.a(n.class);
        a10.f29620a = LIBRARY_NAME;
        q<f> qVar = firebaseApp;
        a10.a(re.k.c(qVar));
        q<h> qVar2 = sessionsSettings;
        a10.a(re.k.c(qVar2));
        q<d0> qVar3 = backgroundDispatcher;
        a10.a(re.k.c(qVar3));
        a10.a(re.k.c(sessionLifecycleServiceBinder));
        a10.f29625f = new j(0);
        a10.c(2);
        a.C0409a a11 = re.a.a(fh.d0.class);
        a11.f29620a = "session-generator";
        a11.f29625f = new x(2);
        a.C0409a a12 = re.a.a(z.class);
        a12.f29620a = "session-publisher";
        a12.a(new re.k(qVar, 1, 0));
        q<c> qVar4 = firebaseInstallationsApi;
        a12.a(re.k.c(qVar4));
        a12.a(new re.k(qVar2, 1, 0));
        a12.a(new re.k(transportFactory, 1, 1));
        a12.a(new re.k(qVar3, 1, 0));
        a12.f29625f = new i2.f(3);
        a.C0409a a13 = re.a.a(h.class);
        a13.f29620a = "sessions-settings";
        a13.a(new re.k(qVar, 1, 0));
        a13.a(re.k.c(blockingDispatcher));
        a13.a(new re.k(qVar3, 1, 0));
        a13.a(new re.k(qVar4, 1, 0));
        a13.f29625f = new d(4);
        a.C0409a a14 = re.a.a(u.class);
        a14.f29620a = "sessions-datastore";
        a14.a(new re.k(qVar, 1, 0));
        a14.a(new re.k(qVar3, 1, 0));
        a14.f29625f = new a2.b(2);
        a.C0409a a15 = re.a.a(i0.class);
        a15.f29620a = "sessions-service-binder";
        a15.a(new re.k(qVar, 1, 0));
        a15.f29625f = new j(1);
        return p.e(a10.b(), a11.b(), a12.b(), a13.b(), a14.b(), a15.b(), zg.f.a(LIBRARY_NAME, "2.0.6"));
    }
}
