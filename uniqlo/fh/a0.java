package fh;

import android.util.Log;
import fh.p;
import gh.b;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SessionFirelogPublisher.kt */
/* loaded from: classes2.dex */
public final class a0 implements z {

    /* renamed from: f, reason: collision with root package name */
    public static final double f13837f = Math.random();

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f13838g = 0;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final fe.f f13839a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final gg.c f13840b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final hh.h f13841c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final l f13842d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final CoroutineContext f13843e;

    /* compiled from: SessionFirelogPublisher.kt */
    @es.e(c = "com.google.firebase.sessions.SessionFirelogPublisherImpl$logSession$1", f = "SessionFirelogPublisher.kt", l = {63, 64, 70}, m = "invokeSuspend")
    /* loaded from: classes2.dex */
    public static final class a extends es.j implements Function2<ws.g0, cs.a<? super Unit>, Object> {

        /* renamed from: a, reason: collision with root package name */
        public p f13844a;

        /* renamed from: b, reason: collision with root package name */
        public a0 f13845b;

        /* renamed from: c, reason: collision with root package name */
        public y f13846c;

        /* renamed from: d, reason: collision with root package name */
        public fe.f f13847d;

        /* renamed from: e, reason: collision with root package name */
        public w f13848e;

        /* renamed from: f, reason: collision with root package name */
        public hh.h f13849f;

        /* renamed from: i, reason: collision with root package name */
        public int f13850i;

        /* renamed from: q, reason: collision with root package name */
        public final /* synthetic */ w f13852q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(w wVar, cs.a<? super a> aVar) {
            super(2, aVar);
            this.f13852q = wVar;
        }

        @Override // es.a
        @NotNull
        public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
            return new a(this.f13852q, aVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws.g0 g0Var, cs.a<? super Unit> aVar) {
            return ((a) create(g0Var, aVar)).invokeSuspend(Unit.f21786a);
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x00e1  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x00e4  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00ca  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x007f A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0080  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x00c7  */
        @Override // es.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            Object b9;
            Object a10;
            Object b10;
            a0 a0Var;
            hh.h sessionsSettings;
            p pVar;
            y yVar;
            fe.f firebaseApp;
            w sessionDetails;
            gh.b bVar;
            i iVar;
            gh.b bVar2;
            i iVar2;
            ds.a aVar = ds.a.COROUTINE_SUSPENDED;
            int i10 = this.f13850i;
            a0 a0Var2 = a0.this;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 == 3) {
                            sessionsSettings = this.f13849f;
                            sessionDetails = this.f13848e;
                            fe.f fVar = this.f13847d;
                            y yVar2 = this.f13846c;
                            a0 a0Var3 = this.f13845b;
                            p pVar2 = this.f13844a;
                            yr.i.b(obj);
                            a0Var = a0Var3;
                            pVar = pVar2;
                            yVar = yVar2;
                            firebaseApp = fVar;
                            b10 = obj;
                            Map subscribers = (Map) b10;
                            String firebaseInstallationId = pVar.f13938a;
                            String firebaseAuthenticationToken = pVar.f13939b;
                            yVar.getClass();
                            Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
                            Intrinsics.checkNotNullParameter(sessionDetails, "sessionDetails");
                            Intrinsics.checkNotNullParameter(sessionsSettings, "sessionsSettings");
                            Intrinsics.checkNotNullParameter(subscribers, "subscribers");
                            Intrinsics.checkNotNullParameter(firebaseInstallationId, "firebaseInstallationId");
                            Intrinsics.checkNotNullParameter(firebaseAuthenticationToken, "firebaseAuthenticationToken");
                            m mVar = m.SESSION_START;
                            String str = sessionDetails.f13977a;
                            String str2 = sessionDetails.f13978b;
                            int i11 = sessionDetails.f13979c;
                            long j10 = sessionDetails.f13980d;
                            bVar = (gh.b) subscribers.get(b.a.PERFORMANCE);
                            if (bVar != null) {
                                iVar = i.COLLECTION_SDK_NOT_INSTALLED;
                            } else if (bVar.b()) {
                                iVar = i.COLLECTION_ENABLED;
                            } else {
                                iVar = i.COLLECTION_DISABLED;
                            }
                            bVar2 = (gh.b) subscribers.get(b.a.CRASHLYTICS);
                            if (bVar2 != null) {
                                iVar2 = i.COLLECTION_SDK_NOT_INSTALLED;
                            } else if (bVar2.b()) {
                                iVar2 = i.COLLECTION_ENABLED;
                            } else {
                                iVar2 = i.COLLECTION_DISABLED;
                            }
                            x xVar = new x(mVar, new e0(str, str2, i11, j10, new j(iVar, iVar2, sessionsSettings.a()), firebaseInstallationId, firebaseAuthenticationToken), y.a(firebaseApp));
                            int i12 = a0.f13838g;
                            a0Var.getClass();
                            try {
                                a0Var.f13842d.a(xVar);
                                Log.d("SessionFirelogPublisher", "Successfully logged Session Start event: " + xVar.f13982b.f13887a);
                            } catch (RuntimeException e10) {
                                Log.e("SessionFirelogPublisher", "Error logging Session Start event to DataTransport: ", e10);
                            }
                            return Unit.f21786a;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    yr.i.b(obj);
                    a10 = obj;
                    p pVar3 = (p) a10;
                    y yVar3 = y.f13984a;
                    fe.f fVar2 = a0Var2.f13839a;
                    gh.a aVar2 = gh.a.f14785a;
                    this.f13844a = pVar3;
                    this.f13845b = a0Var2;
                    this.f13846c = yVar3;
                    this.f13847d = fVar2;
                    w wVar = this.f13852q;
                    this.f13848e = wVar;
                    hh.h hVar = a0Var2.f13841c;
                    this.f13849f = hVar;
                    this.f13850i = 3;
                    b10 = aVar2.b(this);
                    if (b10 != aVar) {
                        return aVar;
                    }
                    a0Var = a0Var2;
                    sessionsSettings = hVar;
                    pVar = pVar3;
                    yVar = yVar3;
                    firebaseApp = fVar2;
                    sessionDetails = wVar;
                    Map subscribers2 = (Map) b10;
                    String firebaseInstallationId2 = pVar.f13938a;
                    String firebaseAuthenticationToken2 = pVar.f13939b;
                    yVar.getClass();
                    Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
                    Intrinsics.checkNotNullParameter(sessionDetails, "sessionDetails");
                    Intrinsics.checkNotNullParameter(sessionsSettings, "sessionsSettings");
                    Intrinsics.checkNotNullParameter(subscribers2, "subscribers");
                    Intrinsics.checkNotNullParameter(firebaseInstallationId2, "firebaseInstallationId");
                    Intrinsics.checkNotNullParameter(firebaseAuthenticationToken2, "firebaseAuthenticationToken");
                    m mVar2 = m.SESSION_START;
                    String str3 = sessionDetails.f13977a;
                    String str22 = sessionDetails.f13978b;
                    int i112 = sessionDetails.f13979c;
                    long j102 = sessionDetails.f13980d;
                    bVar = (gh.b) subscribers2.get(b.a.PERFORMANCE);
                    if (bVar != null) {
                    }
                    bVar2 = (gh.b) subscribers2.get(b.a.CRASHLYTICS);
                    if (bVar2 != null) {
                    }
                    x xVar2 = new x(mVar2, new e0(str3, str22, i112, j102, new j(iVar, iVar2, sessionsSettings.a()), firebaseInstallationId2, firebaseAuthenticationToken2), y.a(firebaseApp));
                    int i122 = a0.f13838g;
                    a0Var.getClass();
                    a0Var.f13842d.a(xVar2);
                    Log.d("SessionFirelogPublisher", "Successfully logged Session Start event: " + xVar2.f13982b.f13887a);
                    return Unit.f21786a;
                }
                yr.i.b(obj);
                b9 = obj;
            } else {
                yr.i.b(obj);
                this.f13850i = 1;
                b9 = a0.b(a0Var2, this);
                if (b9 == aVar) {
                    return aVar;
                }
            }
            if (((Boolean) b9).booleanValue()) {
                p.a aVar3 = p.f13937c;
                gg.c cVar = a0Var2.f13840b;
                this.f13850i = 2;
                a10 = aVar3.a(cVar, this);
                if (a10 == aVar) {
                    return aVar;
                }
                p pVar32 = (p) a10;
                y yVar32 = y.f13984a;
                fe.f fVar22 = a0Var2.f13839a;
                gh.a aVar22 = gh.a.f14785a;
                this.f13844a = pVar32;
                this.f13845b = a0Var2;
                this.f13846c = yVar32;
                this.f13847d = fVar22;
                w wVar2 = this.f13852q;
                this.f13848e = wVar2;
                hh.h hVar2 = a0Var2.f13841c;
                this.f13849f = hVar2;
                this.f13850i = 3;
                b10 = aVar22.b(this);
                if (b10 != aVar) {
                }
            }
            return Unit.f21786a;
        }
    }

    public a0(@NotNull fe.f firebaseApp, @NotNull gg.c firebaseInstallations, @NotNull hh.h sessionSettings, @NotNull k eventGDTLogger, @NotNull CoroutineContext backgroundDispatcher) {
        Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
        Intrinsics.checkNotNullParameter(firebaseInstallations, "firebaseInstallations");
        Intrinsics.checkNotNullParameter(sessionSettings, "sessionSettings");
        Intrinsics.checkNotNullParameter(eventGDTLogger, "eventGDTLogger");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        this.f13839a = firebaseApp;
        this.f13840b = firebaseInstallations;
        this.f13841c = sessionSettings;
        this.f13842d = eventGDTLogger;
        this.f13843e = backgroundDispatcher;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(a0 a0Var, cs.a aVar) {
        b0 b0Var;
        int i10;
        Boolean b9;
        boolean z10;
        a0Var.getClass();
        if (aVar instanceof b0) {
            b0Var = (b0) aVar;
            int i11 = b0Var.f13862d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                b0Var.f13862d = i11 - Integer.MIN_VALUE;
                Object obj = b0Var.f13860b;
                ds.a aVar2 = ds.a.COROUTINE_SUSPENDED;
                i10 = b0Var.f13862d;
                boolean z11 = true;
                if (i10 == 0) {
                    if (i10 == 1) {
                        a0Var = b0Var.f13859a;
                        yr.i.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    yr.i.b(obj);
                    Log.d("SessionFirelogPublisher", "Data Collection is enabled for at least one Subscriber");
                    b0Var.f13859a = a0Var;
                    b0Var.f13862d = 1;
                    if (a0Var.f13841c.b(b0Var) == aVar2) {
                        return aVar2;
                    }
                }
                hh.h hVar = a0Var.f13841c;
                b9 = hVar.f15820a.b();
                if (b9 == null) {
                    z10 = b9.booleanValue();
                } else {
                    Boolean b10 = hVar.f15821b.b();
                    if (b10 != null) {
                        z10 = b10.booleanValue();
                    } else {
                        z10 = true;
                    }
                }
                if (z10) {
                    Log.d("SessionFirelogPublisher", "Sessions SDK disabled. Events will not be sent.");
                    return Boolean.FALSE;
                }
                if (f13837f > a0Var.f13841c.a()) {
                    z11 = false;
                }
                if (!z11) {
                    Log.d("SessionFirelogPublisher", "Sessions SDK has dropped this session due to sampling.");
                    return Boolean.FALSE;
                }
                return Boolean.TRUE;
            }
        }
        b0Var = new b0(a0Var, aVar);
        Object obj2 = b0Var.f13860b;
        ds.a aVar22 = ds.a.COROUTINE_SUSPENDED;
        i10 = b0Var.f13862d;
        boolean z112 = true;
        if (i10 == 0) {
        }
        hh.h hVar2 = a0Var.f13841c;
        b9 = hVar2.f15820a.b();
        if (b9 == null) {
        }
        if (z10) {
        }
    }

    @Override // fh.z
    public final void a(@NotNull w sessionDetails) {
        Intrinsics.checkNotNullParameter(sessionDetails, "sessionDetails");
        ws.h.c(ws.h0.a(this.f13843e), null, new a(sessionDetails, null), 3);
    }
}
