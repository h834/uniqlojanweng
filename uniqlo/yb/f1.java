package yb;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public final class f1 extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final s5 f36932a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f36933b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f36934c;

    public f1(s5 s5Var) {
        this.f36932a = s5Var;
    }

    public final void a() {
        s5 s5Var = this.f36932a;
        s5Var.Y();
        s5Var.zzl().i();
        s5Var.zzl().i();
        if (!this.f36933b) {
            return;
        }
        s5Var.zzj().f37411w.a("Unregistering connectivity change receiver");
        this.f36933b = false;
        this.f36934c = false;
        try {
            s5Var.f37288t.f36886a.unregisterReceiver(this);
        } catch (IllegalArgumentException e10) {
            s5Var.zzj().f37404i.b("Failed to unregister the network broadcast receiver", e10);
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        s5 s5Var = this.f36932a;
        s5Var.Y();
        String action = intent.getAction();
        s5Var.zzj().f37411w.b("NetworkBroadcastReceiver received action", action);
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            z0 z0Var = s5Var.f37278b;
            s5.t(z0Var);
            boolean s10 = z0Var.s();
            if (this.f36934c != s10) {
                this.f36934c = s10;
                s5Var.zzl().r(new e1(this, s10));
                return;
            }
            return;
        }
        s5Var.zzj().f37407r.b("NetworkBroadcastReceiver received unknown action", action);
    }
}
