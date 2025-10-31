package fh;

import android.app.Application;
import android.content.Context;
import android.os.Messenger;
import android.util.Log;
import fh.g0;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FirebaseSessions.kt */
/* loaded from: classes2.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final fe.f f13930a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final hh.h f13931b;

    /* compiled from: FirebaseSessions.kt */
    @es.e(c = "com.google.firebase.sessions.FirebaseSessions$1", f = "FirebaseSessions.kt", l = {45, 49}, m = "invokeSuspend")
    /* loaded from: classes2.dex */
    public static final class a extends es.j implements Function2<ws.g0, cs.a<? super Unit>, Object> {

        /* renamed from: a, reason: collision with root package name */
        public int f13932a;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ CoroutineContext f13934c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ i0 f13935d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(CoroutineContext coroutineContext, i0 i0Var, cs.a<? super a> aVar) {
            super(2, aVar);
            this.f13934c = coroutineContext;
            this.f13935d = i0Var;
        }

        @Override // es.a
        @NotNull
        public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
            return new a(this.f13934c, this.f13935d, aVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws.g0 g0Var, cs.a<? super Unit> aVar) {
            return ((a) create(g0Var, aVar)).invokeSuspend(Unit.f21786a);
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0091  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0097  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0081  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x007c  */
        @Override // es.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            boolean z10;
            Boolean b9;
            boolean z11;
            ds.a aVar = ds.a.COROUTINE_SUSPENDED;
            int i10 = this.f13932a;
            n nVar = n.this;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        yr.i.b(obj);
                        hh.h hVar = nVar.f13931b;
                        b9 = hVar.f15820a.b();
                        if (b9 == null) {
                            z11 = b9.booleanValue();
                        } else {
                            Boolean b10 = hVar.f15821b.b();
                            if (b10 != null) {
                                z11 = b10.booleanValue();
                            } else {
                                z11 = true;
                            }
                        }
                        if (z11) {
                            Log.d("FirebaseSessions", "Sessions SDK disabled. Not listening to lifecycle events.");
                        } else {
                            g0 g0Var = new g0(this.f13934c);
                            i0 sessionLifecycleServiceBinder = this.f13935d;
                            Intrinsics.checkNotNullParameter(sessionLifecycleServiceBinder, "sessionLifecycleServiceBinder");
                            sessionLifecycleServiceBinder.a(new Messenger(new g0.a(g0Var.f13905a)), g0Var.f13908d);
                            k0.f13926a.getClass();
                            k0.f13928c = g0Var;
                            if (k0.f13927b) {
                                k0.f13927b = false;
                                g0Var.c(1);
                            }
                            a2.c cVar = new a2.c(19);
                            fe.f fVar = nVar.f13930a;
                            fVar.a();
                            fVar.f13790j.add(cVar);
                        }
                        return Unit.f21786a;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                yr.i.b(obj);
            } else {
                yr.i.b(obj);
                gh.a aVar2 = gh.a.f14785a;
                this.f13932a = 1;
                obj = aVar2.b(this);
                if (obj == aVar) {
                    return aVar;
                }
            }
            Collection values = ((Map) obj).values();
            if (!(values instanceof Collection) || !values.isEmpty()) {
                Iterator it = values.iterator();
                while (it.hasNext()) {
                    if (((gh.b) it.next()).b()) {
                        z10 = false;
                        break;
                    }
                }
            }
            z10 = true;
            if (z10) {
                Log.d("FirebaseSessions", "No Sessions subscribers. Not listening to lifecycle events.");
                return Unit.f21786a;
            }
            hh.h hVar2 = nVar.f13931b;
            this.f13932a = 2;
            if (hVar2.b(this) == aVar) {
                return aVar;
            }
            hh.h hVar3 = nVar.f13931b;
            b9 = hVar3.f15820a.b();
            if (b9 == null) {
            }
            if (z11) {
            }
            return Unit.f21786a;
        }
    }

    public n(@NotNull fe.f firebaseApp, @NotNull hh.h settings, @NotNull CoroutineContext backgroundDispatcher, @NotNull i0 lifecycleServiceBinder) {
        Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(lifecycleServiceBinder, "lifecycleServiceBinder");
        this.f13930a = firebaseApp;
        this.f13931b = settings;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions SDK.");
        firebaseApp.a();
        Context applicationContext = firebaseApp.f13782a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(k0.f13926a);
            ws.h.c(ws.h0.a(backgroundDispatcher), null, new a(backgroundDispatcher, lifecycleServiceBinder, null), 3);
        } else {
            Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
        }
    }
}
