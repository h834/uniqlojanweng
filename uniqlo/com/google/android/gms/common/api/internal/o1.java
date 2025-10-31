package com.google.android.gms.common.api.internal;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.widget.ProgressBar;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.internal.base.zao;
import com.google.android.gms.internal.base.zau;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class o1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final n1 f8611a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p1 f8612b;

    public o1(y yVar, n1 n1Var) {
        this.f8612b = yVar;
        this.f8611a = n1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        if (!this.f8612b.f8616a) {
            return;
        }
        fb.b bVar = this.f8611a.f8600b;
        if (bVar.f13669b != 0 && bVar.f13670c != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            p1 p1Var = this.f8612b;
            i iVar = p1Var.mLifecycleFragment;
            Activity activity = p1Var.getActivity();
            PendingIntent pendingIntent = bVar.f13670c;
            com.google.android.gms.common.internal.r.j(pendingIntent);
            int i10 = this.f8611a.f8599a;
            int i11 = GoogleApiActivity.f8481b;
            Intent intent = new Intent(activity, (Class<?>) GoogleApiActivity.class);
            intent.putExtra("pending_intent", pendingIntent);
            intent.putExtra("failing_client_id", i10);
            intent.putExtra("notify_manager", false);
            iVar.startActivityForResult(intent, 1);
            return;
        }
        p1 p1Var2 = this.f8612b;
        if (p1Var2.f8619d.a(bVar.f13669b, p1Var2.getActivity(), null) != null) {
            p1 p1Var3 = this.f8612b;
            p1Var3.f8619d.h(p1Var3.getActivity(), p1Var3.mLifecycleFragment, bVar.f13669b, this.f8612b);
            return;
        }
        if (bVar.f13669b == 18) {
            p1 p1Var4 = this.f8612b;
            fb.e eVar = p1Var4.f8619d;
            Activity activity2 = p1Var4.getActivity();
            eVar.getClass();
            ProgressBar progressBar = new ProgressBar(activity2, null, R.attr.progressBarStyleLarge);
            progressBar.setIndeterminate(true);
            progressBar.setVisibility(0);
            AlertDialog.Builder builder = new AlertDialog.Builder(activity2);
            builder.setView(progressBar);
            builder.setMessage(com.google.android.gms.common.internal.a0.b(activity2, 18));
            builder.setPositiveButton("", (DialogInterface.OnClickListener) null);
            AlertDialog create = builder.create();
            fb.e.f(activity2, create, "GooglePlayServicesUpdatingDialog", p1Var4);
            p1 p1Var5 = this.f8612b;
            Context applicationContext = p1Var5.getActivity().getApplicationContext();
            h2.j0 j0Var = new h2.j0(this, create);
            p1Var5.f8619d.getClass();
            IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
            intentFilter.addDataScheme("package");
            zabx zabxVar = new zabx(j0Var);
            zao.zaa(applicationContext, zabxVar, intentFilter);
            zabxVar.f8668a = applicationContext;
            if (!fb.h.b(applicationContext)) {
                p1 p1Var6 = ((o1) j0Var.f15337c).f8612b;
                p1Var6.f8617b.set(null);
                zau zauVar = ((y) p1Var6).f8663f.f8544v;
                zauVar.sendMessage(zauVar.obtainMessage(3));
                if (((Dialog) j0Var.f15336b).isShowing()) {
                    ((Dialog) j0Var.f15336b).dismiss();
                }
                synchronized (zabxVar) {
                    Context context = zabxVar.f8668a;
                    if (context != null) {
                        context.unregisterReceiver(zabxVar);
                    }
                    zabxVar.f8668a = null;
                }
                return;
            }
            return;
        }
        this.f8612b.a(bVar, this.f8611a.f8599a);
    }
}
