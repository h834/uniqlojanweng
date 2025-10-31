package i2;

import ag.o0;
import ag.q0;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.inappmessaging.model.MessageType;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigFetchThrottledException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException;
import d2.j;
import eg.a;
import eg.l;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.Date;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import ma.a;
import qh.c;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class y implements j.a, a.InterfaceC0310a, fq.c, fq.a, Continuation, gp.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16864a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16865b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f16866c;

    public /* synthetic */ y(int i10, Object obj, Object obj2) {
        this.f16864a = i10;
        this.f16865b = obj;
        this.f16866c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x037a  */
    @Override // fq.c, ba.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        String str;
        String str2;
        String str3;
        eg.g gVar;
        eg.a aVar;
        eg.o oVar;
        eg.o oVar2;
        eg.i cVar;
        eg.i iVar;
        eg.g gVar2;
        String str4;
        eg.g gVar3;
        eg.a aVar2;
        eg.o oVar3;
        eg.o oVar4;
        eg.o oVar5;
        eg.o oVar6;
        String str5;
        eg.a b9;
        eg.a b10;
        eg.g gVar4;
        eg.g gVar5;
        int i10 = this.f16864a;
        Object obj2 = this.f16866c;
        Object obj3 = this.f16865b;
        switch (i10) {
            case 3:
                ag.z zVar = (ag.z) obj3;
                String str6 = (String) obj2;
                qh.c cVar2 = (qh.c) obj;
                zVar.getClass();
                if (cVar2.K().equals(c.EnumC0386c.VANILLA_PAYLOAD)) {
                    str = cVar2.N().H();
                    str2 = cVar2.N().I();
                } else if (cVar2.K().equals(c.EnumC0386c.EXPERIMENTAL_PAYLOAD)) {
                    String H = cVar2.I().H();
                    String I = cVar2.I().I();
                    if (!cVar2.J()) {
                        qf.m L = cVar2.I().L();
                        ag.a aVar3 = zVar.f984l;
                        aVar3.getClass();
                        aVar3.f836b.execute(new m2.a(9, aVar3, L));
                    }
                    str = H;
                    str2 = I;
                } else {
                    return mq.d.f23617a;
                }
                qf.w G = cVar2.G();
                boolean J = cVar2.J();
                Map<String, String> H2 = cVar2.H();
                aj.t.t(G, "FirebaseInAppMessaging content cannot be null.");
                aj.t.t(str, "FirebaseInAppMessaging campaign id cannot be null.");
                aj.t.t(str2, "FirebaseInAppMessaging campaign name cannot be null.");
                mp.t.z("Decoding message: " + G.toString());
                eg.e eVar = new eg.e(str, str2, J);
                int i11 = l.a.f12944a[G.K().ordinal()];
                eg.a aVar4 = null;
                String str7 = null;
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            if (i11 != 4) {
                                iVar = new eg.k(new eg.e(str, str2, J), MessageType.UNSUPPORTED, H2);
                            } else {
                                qf.v H3 = G.H();
                                if (H3.V()) {
                                    oVar5 = eg.l.c(H3.P());
                                } else {
                                    oVar5 = null;
                                }
                                if (H3.Q()) {
                                    oVar6 = eg.l.c(H3.H());
                                } else {
                                    oVar6 = null;
                                }
                                if (!TextUtils.isEmpty(H3.G())) {
                                    str5 = H3.G();
                                } else {
                                    str5 = null;
                                }
                                if (!H3.R() && !H3.S()) {
                                    b9 = null;
                                } else {
                                    b9 = eg.l.b(H3.L(), H3.M());
                                }
                                if (!H3.T() && !H3.U()) {
                                    b10 = null;
                                } else {
                                    b10 = eg.l.b(H3.N(), H3.O());
                                }
                                if (!TextUtils.isEmpty(H3.K())) {
                                    String K = H3.K();
                                    if (TextUtils.isEmpty(K)) {
                                        K = null;
                                    }
                                    if (!TextUtils.isEmpty(K)) {
                                        gVar4 = new eg.g(K);
                                    } else {
                                        throw new IllegalArgumentException("ImageData model must have an imageUrl");
                                    }
                                } else {
                                    gVar4 = null;
                                }
                                if (!TextUtils.isEmpty(H3.J())) {
                                    String J2 = H3.J();
                                    if (!TextUtils.isEmpty(J2)) {
                                        str7 = J2;
                                    }
                                    if (!TextUtils.isEmpty(str7)) {
                                        gVar5 = new eg.g(str7);
                                    } else {
                                        throw new IllegalArgumentException("ImageData model must have an imageUrl");
                                    }
                                } else {
                                    gVar5 = null;
                                }
                                if (b9 != null) {
                                    if (b9.f12912b != null) {
                                        if (b10 != null && b10.f12912b == null) {
                                            throw new IllegalArgumentException("Card model secondary action must be null or have a button");
                                        }
                                        if (oVar5 != null) {
                                            if (gVar4 == null && gVar5 == null) {
                                                throw new IllegalArgumentException("Card model must have at least one image");
                                            }
                                            if (!TextUtils.isEmpty(str5)) {
                                                iVar = new eg.f(eVar, oVar5, oVar6, gVar4, gVar5, str5, b9, b10, H2);
                                            } else {
                                                throw new IllegalArgumentException("Card model must have a background color");
                                            }
                                        } else {
                                            throw new IllegalArgumentException("Card model must have a title");
                                        }
                                    } else {
                                        throw new IllegalArgumentException("Card model must have a primary action button");
                                    }
                                } else {
                                    throw new IllegalArgumentException("Card model must have a primary action");
                                }
                            }
                            if (!iVar.f12937a.equals(MessageType.UNSUPPORTED)) {
                                return mq.d.f23617a;
                            }
                            return bq.i.e(new eg.p(iVar, str6));
                        }
                        qf.y L2 = G.L();
                        if (!TextUtils.isEmpty(L2.I())) {
                            str4 = L2.I();
                        } else {
                            str4 = null;
                        }
                        if (!TextUtils.isEmpty(L2.L())) {
                            String L3 = L2.L();
                            if (TextUtils.isEmpty(L3)) {
                                L3 = null;
                            }
                            if (!TextUtils.isEmpty(L3)) {
                                gVar3 = new eg.g(L3);
                            } else {
                                throw new IllegalArgumentException("ImageData model must have an imageUrl");
                            }
                        } else {
                            gVar3 = null;
                        }
                        if (L2.N()) {
                            aVar2 = eg.l.b(L2.G(), L2.H());
                        } else {
                            aVar2 = null;
                        }
                        if (L2.O()) {
                            oVar3 = eg.l.c(L2.J());
                        } else {
                            oVar3 = null;
                        }
                        if (L2.P()) {
                            oVar4 = eg.l.c(L2.M());
                        } else {
                            oVar4 = null;
                        }
                        if (oVar4 != null) {
                            if (aVar2 != null && aVar2.f12912b == null) {
                                throw new IllegalArgumentException("Modal model action must be null or have a button");
                            }
                            if (!TextUtils.isEmpty(str4)) {
                                cVar = new eg.j(eVar, oVar4, oVar3, gVar3, aVar2, str4, H2);
                            } else {
                                throw new IllegalArgumentException("Modal model must have a background color");
                            }
                        } else {
                            throw new IllegalArgumentException("Modal model must have a title");
                        }
                    } else {
                        qf.x J3 = G.J();
                        if (!TextUtils.isEmpty(J3.I())) {
                            String I2 = J3.I();
                            if (TextUtils.isEmpty(I2)) {
                                I2 = null;
                            }
                            if (!TextUtils.isEmpty(I2)) {
                                gVar2 = new eg.g(I2);
                            } else {
                                throw new IllegalArgumentException("ImageData model must have an imageUrl");
                            }
                        } else {
                            gVar2 = null;
                        }
                        if (J3.J()) {
                            a.C0177a a10 = eg.l.a(J3.G());
                            aVar4 = new eg.a(a10.f12913a, a10.f12914b);
                        }
                        if (gVar2 != null) {
                            cVar = new eg.h(eVar, gVar2, aVar4, H2);
                        } else {
                            throw new IllegalArgumentException("ImageOnly model must have image data");
                        }
                    }
                } else {
                    qf.t G2 = G.G();
                    if (!TextUtils.isEmpty(G2.H())) {
                        str3 = G2.H();
                    } else {
                        str3 = null;
                    }
                    if (!TextUtils.isEmpty(G2.K())) {
                        String K2 = G2.K();
                        if (TextUtils.isEmpty(K2)) {
                            K2 = null;
                        }
                        if (!TextUtils.isEmpty(K2)) {
                            gVar = new eg.g(K2);
                        } else {
                            throw new IllegalArgumentException("ImageData model must have an imageUrl");
                        }
                    } else {
                        gVar = null;
                    }
                    if (G2.M()) {
                        a.C0177a a11 = eg.l.a(G2.G());
                        aVar = new eg.a(a11.f12913a, a11.f12914b);
                    } else {
                        aVar = null;
                    }
                    if (G2.N()) {
                        oVar = eg.l.c(G2.I());
                    } else {
                        oVar = null;
                    }
                    if (G2.O()) {
                        oVar2 = eg.l.c(G2.L());
                    } else {
                        oVar2 = null;
                    }
                    if (oVar2 != null) {
                        if (!TextUtils.isEmpty(str3)) {
                            cVar = new eg.c(eVar, oVar2, oVar, gVar, aVar, str3, H2);
                        } else {
                            throw new IllegalArgumentException("Banner model must have a background color");
                        }
                    } else {
                        throw new IllegalArgumentException("Banner model must have a title");
                    }
                }
                iVar = cVar;
                if (!iVar.f12937a.equals(MessageType.UNSUPPORTED)) {
                }
                break;
            default:
                q0 q0Var = (q0) obj3;
                o0 o0Var = q0.f942d;
                q0Var.getClass();
                return ((o0) obj).I(((eg.n) obj2).b(), q0Var.b());
        }
    }

    @Override // gp.k
    public final void d(gp.i item, View view) {
        ep.k this$0 = (ep.k) this.f16865b;
        gp.e adapter = (gp.e) this.f16866c;
        int i10 = ep.k.f13356v0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(adapter, "$adapter");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 1>");
        this$0.E0(adapter.H(item));
    }

    @Override // ma.a.InterfaceC0310a
    public final Object execute() {
        ka.h hVar = (ka.h) this.f16865b;
        hVar.f20769c.j((Iterable) this.f16866c);
        return null;
    }

    @Override // d2.j.a
    public final void invoke(Object obj) {
        switch (this.f16864a) {
            case 0:
                ((b) obj).getClass();
                return;
            default:
                ((b) obj).getClass();
                return;
        }
    }

    @Override // fq.a
    public final void run() {
        q0 q0Var = (q0) this.f16865b;
        o0 o0Var = (o0) this.f16866c;
        o0 o0Var2 = q0.f942d;
        q0Var.getClass();
        q0Var.f945c = bq.i.e(o0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Throwable th2;
        Integer num;
        IOException e10;
        HttpURLConnection httpURLConnection;
        Integer num2;
        boolean z10;
        boolean z11;
        FirebaseRemoteConfigServerException firebaseRemoteConfigServerException;
        boolean d5;
        switch (this.f16864a) {
            case 6:
                com.google.firebase.remoteconfig.internal.b bVar = (com.google.firebase.remoteconfig.internal.b) this.f16865b;
                Date date = (Date) this.f16866c;
                int[] iArr = com.google.firebase.remoteconfig.internal.b.f10143j;
                bVar.getClass();
                if (task.isSuccessful()) {
                    com.google.firebase.remoteconfig.internal.c cVar = bVar.f10150g;
                    synchronized (cVar.f10157b) {
                        cVar.f10156a.edit().putInt("last_fetch_status", -1).putLong("last_fetch_time_in_millis", date.getTime()).apply();
                    }
                } else {
                    Exception exception = task.getException();
                    if (exception != null) {
                        if (exception instanceof FirebaseRemoteConfigFetchThrottledException) {
                            com.google.firebase.remoteconfig.internal.c cVar2 = bVar.f10150g;
                            synchronized (cVar2.f10157b) {
                                cVar2.f10156a.edit().putInt("last_fetch_status", 2).apply();
                            }
                        } else {
                            com.google.firebase.remoteconfig.internal.c cVar3 = bVar.f10150g;
                            synchronized (cVar3.f10157b) {
                                cVar3.f10156a.edit().putInt("last_fetch_status", 1).apply();
                            }
                        }
                    }
                }
                return task;
            default:
                com.google.firebase.remoteconfig.internal.d dVar = (com.google.firebase.remoteconfig.internal.d) this.f16865b;
                Task task2 = (Task) this.f16866c;
                int[] iArr2 = com.google.firebase.remoteconfig.internal.d.f10164p;
                dVar.getClass();
                HttpURLConnection httpURLConnection2 = null;
                try {
                    try {
                    } catch (Throwable th3) {
                        httpURLConnection2 = task2;
                        th2 = th3;
                    }
                } catch (IOException e11) {
                    e10 = e11;
                    httpURLConnection = null;
                    num2 = null;
                } catch (Throwable th4) {
                    th2 = th4;
                    num = null;
                }
                if (task2.isSuccessful()) {
                    synchronized (dVar) {
                        dVar.f10167b = true;
                    }
                    httpURLConnection = (HttpURLConnection) task2.getResult();
                    try {
                        num2 = Integer.valueOf(httpURLConnection.getResponseCode());
                        try {
                            if (num2.intValue() == 200) {
                                synchronized (dVar) {
                                    dVar.f10168c = 8;
                                }
                                dVar.f10179o.d(0, com.google.firebase.remoteconfig.internal.c.f10155f);
                                dVar.j(httpURLConnection).c();
                            }
                            com.google.firebase.remoteconfig.internal.d.b(httpURLConnection);
                            synchronized (dVar) {
                                dVar.f10167b = false;
                            }
                            d5 = com.google.firebase.remoteconfig.internal.d.d(num2.intValue());
                            if (d5) {
                                dVar.f10178n.getClass();
                                dVar.k(new Date(System.currentTimeMillis()));
                            }
                        } catch (IOException e12) {
                            e10 = e12;
                            Log.d("FirebaseRemoteConfig", "Exception connecting to real-time RC backend. Retrying the connection...", e10);
                            com.google.firebase.remoteconfig.internal.d.b(httpURLConnection);
                            synchronized (dVar) {
                                dVar.f10167b = false;
                            }
                            if (num2 != null && !com.google.firebase.remoteconfig.internal.d.d(num2.intValue())) {
                                z11 = false;
                            } else {
                                z11 = true;
                            }
                            if (z11) {
                                dVar.f10178n.getClass();
                                dVar.k(new Date(System.currentTimeMillis()));
                            }
                            if (!z11 && num2.intValue() != 200) {
                                String format = String.format("Unable to connect to the server. Try again in a few minutes. HTTP status code: %d", num2);
                                if (num2.intValue() == 403) {
                                    format = com.google.firebase.remoteconfig.internal.d.f(httpURLConnection.getErrorStream());
                                }
                                int intValue = num2.intValue();
                                FirebaseRemoteConfigException.a aVar = FirebaseRemoteConfigException.a.UNKNOWN;
                                firebaseRemoteConfigServerException = new FirebaseRemoteConfigServerException(intValue, format, 0);
                                dVar.g(firebaseRemoteConfigServerException);
                                return Tasks.forResult(null);
                            }
                            dVar.h();
                            return Tasks.forResult(null);
                        }
                    } catch (IOException e13) {
                        e10 = e13;
                        num2 = null;
                    } catch (Throwable th5) {
                        httpURLConnection2 = httpURLConnection;
                        th2 = th5;
                        num = null;
                        com.google.firebase.remoteconfig.internal.d.b(httpURLConnection2);
                        synchronized (dVar) {
                            dVar.f10167b = false;
                        }
                        if (num != null && !com.google.firebase.remoteconfig.internal.d.d(num.intValue())) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        if (z10) {
                            dVar.f10178n.getClass();
                            dVar.k(new Date(System.currentTimeMillis()));
                        }
                        if (!z10 && num.intValue() != 200) {
                            String format2 = String.format("Unable to connect to the server. Try again in a few minutes. HTTP status code: %d", num);
                            if (num.intValue() == 403) {
                                format2 = com.google.firebase.remoteconfig.internal.d.f(httpURLConnection2.getErrorStream());
                            }
                            int intValue2 = num.intValue();
                            FirebaseRemoteConfigException.a aVar2 = FirebaseRemoteConfigException.a.UNKNOWN;
                            dVar.g(new FirebaseRemoteConfigServerException(intValue2, format2, 0));
                            throw th2;
                        }
                        dVar.h();
                        throw th2;
                    }
                    if (!d5 && num2.intValue() != 200) {
                        String format3 = String.format("Unable to connect to the server. Try again in a few minutes. HTTP status code: %d", num2);
                        if (num2.intValue() == 403) {
                            format3 = com.google.firebase.remoteconfig.internal.d.f(httpURLConnection.getErrorStream());
                        }
                        int intValue3 = num2.intValue();
                        FirebaseRemoteConfigException.a aVar3 = FirebaseRemoteConfigException.a.UNKNOWN;
                        firebaseRemoteConfigServerException = new FirebaseRemoteConfigServerException(intValue3, format3, 0);
                        dVar.g(firebaseRemoteConfigServerException);
                        return Tasks.forResult(null);
                    }
                    dVar.h();
                    return Tasks.forResult(null);
                }
                throw new IOException(task2.getException());
        }
    }
}
