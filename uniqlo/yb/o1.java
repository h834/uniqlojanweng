package yb;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.gms.internal.measurement.zzby;
import com.google.android.gms.internal.measurement.zzbz;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public final class o1 implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final String f37169a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n1 f37170b;

    public o1(n1 n1Var, String str) {
        this.f37170b = n1Var;
        this.f37169a = str;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        n1 n1Var = this.f37170b;
        if (iBinder == null) {
            w0 w0Var = n1Var.f37157a.f36894q;
            d2.d(w0Var);
            w0Var.f37407r.a("Install Referrer connection returned with null binder");
            return;
        }
        try {
            zzbz zza = zzby.zza(iBinder);
            if (zza == null) {
                w0 w0Var2 = n1Var.f37157a.f36894q;
                d2.d(w0Var2);
                w0Var2.f37407r.a("Install Referrer Service implementation was not found");
            } else {
                w0 w0Var3 = n1Var.f37157a.f36894q;
                d2.d(w0Var3);
                w0Var3.f37411w.a("Install Referrer Service connected");
                a2 a2Var = n1Var.f37157a.f36895r;
                d2.d(a2Var);
                a2Var.r(new eb.l(1, this, zza, this));
            }
        } catch (RuntimeException e10) {
            w0 w0Var4 = n1Var.f37157a.f36894q;
            d2.d(w0Var4);
            w0Var4.f37407r.b("Exception occurred while calling Install Referrer API", e10);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        w0 w0Var = this.f37170b.f37157a.f36894q;
        d2.d(w0Var);
        w0Var.f37411w.a("Install Referrer Service disconnected");
    }
}
