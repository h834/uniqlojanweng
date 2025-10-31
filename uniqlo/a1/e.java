package a1;

import ag.o0;
import ag.q0;
import ag.u0;
import ag.v0;
import androidx.credentials.playservices.HiddenActivity;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.inappmessaging.display.FirebaseInAppMessagingDisplayRegistrar;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.c0;
import com.google.firebase.messaging.h0;
import com.google.firebase.remoteconfig.RemoteConfigRegistrar;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import mp.t;
import re.q;
import re.r;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class e implements OnSuccessListener, fq.b, re.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f128a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f129b;

    public /* synthetic */ e(Object obj, int i10) {
        this.f128a = i10;
        this.f129b = obj;
    }

    @Override // fq.b
    public void accept(Object obj) {
        int i10 = this.f128a;
        Object obj2 = this.f129b;
        switch (i10) {
            case 0:
                ((ag.e) obj2).f869d = null;
                return;
            case 1:
                v0 v0Var = (v0) obj2;
                rh.e eVar = (rh.e) obj;
                if (!v0Var.f965b) {
                    boolean z10 = v0Var.f966c;
                    u0 u0Var = v0Var.f964a;
                    if (z10) {
                        int i11 = v0Var.f967d + 1;
                        v0Var.f967d = i11;
                        if (i11 >= 5) {
                            v0Var.f966c = false;
                            u0Var.b("fresh_install", false);
                        }
                    }
                    Iterator<E> it = eVar.J().iterator();
                    while (it.hasNext()) {
                        if (((qh.c) it.next()).J()) {
                            v0Var.f965b = true;
                            u0Var.b("test_device", true);
                            t.E("Setting this device as a test device");
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                q0 q0Var = (q0) obj2;
                o0 o0Var = q0.f942d;
                q0Var.getClass();
                q0Var.f945c = bq.i.e((o0) obj);
                return;
        }
    }

    @Override // re.d
    public Object g(r rVar) {
        int i10 = this.f128a;
        Object obj = this.f129b;
        switch (i10) {
            case 0:
                return FirebaseInAppMessagingDisplayRegistrar.a((FirebaseInAppMessagingDisplayRegistrar) obj, rVar);
            default:
                return RemoteConfigRegistrar.a((q) obj, rVar);
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        boolean j10;
        boolean z10;
        boolean z11;
        switch (this.f128a) {
            case 0:
                Function1 tmp0 = (Function1) this.f129b;
                int i10 = HiddenActivity.f3059c;
                Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
                tmp0.invoke(obj);
                return;
            case 1:
                Function1 tmp02 = (Function1) this.f129b;
                Intrinsics.checkNotNullParameter(tmp02, "$tmp0");
                tmp02.invoke(obj);
                return;
            default:
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f129b;
                h0 h0Var = (h0) obj;
                c0 c0Var = FirebaseMessaging.f9928l;
                FirebaseMessaging.a aVar = firebaseMessaging.f9936f;
                synchronized (aVar) {
                    aVar.a();
                    Boolean bool = aVar.f9942c;
                    if (bool != null) {
                        j10 = bool.booleanValue();
                    } else {
                        j10 = FirebaseMessaging.this.f9931a.j();
                    }
                }
                if (j10) {
                    if (h0Var.h.a() != null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        synchronized (h0Var) {
                            z11 = h0Var.f10010g;
                        }
                        if (!z11) {
                            h0Var.f(0L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
