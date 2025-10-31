package com.google.android.gms.common.api.internal;

import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.google.android.gms.internal.base.zau;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class zabx extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public Context f8668a;

    /* renamed from: b, reason: collision with root package name */
    public final h2.j0 f8669b;

    public zabx(h2.j0 j0Var) {
        this.f8669b = j0Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String str;
        Uri data = intent.getData();
        if (data != null) {
            str = data.getSchemeSpecificPart();
        } else {
            str = null;
        }
        if ("com.google.android.gms".equals(str)) {
            h2.j0 j0Var = this.f8669b;
            p1 p1Var = ((o1) j0Var.f15337c).f8612b;
            p1Var.f8617b.set(null);
            zau zauVar = ((y) p1Var).f8663f.f8544v;
            zauVar.sendMessage(zauVar.obtainMessage(3));
            if (((Dialog) j0Var.f15336b).isShowing()) {
                ((Dialog) j0Var.f15336b).dismiss();
            }
            synchronized (this) {
                Context context2 = this.f8668a;
                if (context2 != null) {
                    context2.unregisterReceiver(this);
                }
                this.f8668a = null;
            }
        }
    }
}
