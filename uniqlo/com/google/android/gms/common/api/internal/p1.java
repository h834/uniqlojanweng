package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.internal.base.zau;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public abstract class p1 extends LifecycleCallback implements DialogInterface.OnCancelListener {

    /* renamed from: a, reason: collision with root package name */
    public volatile boolean f8616a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReference f8617b;

    /* renamed from: c, reason: collision with root package name */
    public final zau f8618c;

    /* renamed from: d, reason: collision with root package name */
    public final fb.e f8619d;

    public p1(i iVar, fb.e eVar) {
        super(iVar);
        this.f8617b = new AtomicReference(null);
        this.f8618c = new zau(Looper.getMainLooper());
        this.f8619d = eVar;
    }

    public final void a(fb.b bVar, int i10) {
        this.f8617b.set(null);
        ((y) this).f8663f.i(bVar, i10);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onActivityResult(int i10, int i11, Intent intent) {
        AtomicReference atomicReference = this.f8617b;
        n1 n1Var = (n1) atomicReference.get();
        if (i10 != 1) {
            if (i10 == 2) {
                int b9 = this.f8619d.b(getActivity());
                if (b9 == 0) {
                    atomicReference.set(null);
                    zau zauVar = ((y) this).f8663f.f8544v;
                    zauVar.sendMessage(zauVar.obtainMessage(3));
                    return;
                } else if (n1Var != null) {
                    if (n1Var.f8600b.f13669b == 18 && b9 == 18) {
                        return;
                    }
                } else {
                    return;
                }
            }
        } else if (i11 == -1) {
            atomicReference.set(null);
            zau zauVar2 = ((y) this).f8663f.f8544v;
            zauVar2.sendMessage(zauVar2.obtainMessage(3));
            return;
        } else if (i11 == 0) {
            if (n1Var != null) {
                int i12 = 13;
                if (intent != null) {
                    i12 = intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13);
                }
                a(new fb.b(1, i12, null, n1Var.f8600b.toString()), n1Var.f8599a);
                return;
            }
            return;
        }
        if (n1Var != null) {
            a(n1Var.f8600b, n1Var.f8599a);
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        int i10;
        fb.b bVar = new fb.b(13, null);
        n1 n1Var = (n1) this.f8617b.get();
        if (n1Var == null) {
            i10 = -1;
        } else {
            i10 = n1Var.f8599a;
        }
        a(bVar, i10);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onCreate(Bundle bundle) {
        n1 n1Var;
        super.onCreate(bundle);
        if (bundle != null) {
            AtomicReference atomicReference = this.f8617b;
            if (bundle.getBoolean("resolving_error", false)) {
                n1Var = new n1(new fb.b(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1));
            } else {
                n1Var = null;
            }
            atomicReference.set(n1Var);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        n1 n1Var = (n1) this.f8617b.get();
        if (n1Var == null) {
            return;
        }
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", n1Var.f8599a);
        fb.b bVar = n1Var.f8600b;
        bundle.putInt("failed_status", bVar.f13669b);
        bundle.putParcelable("failed_resolution", bVar.f13670c);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void onStart() {
        super.onStart();
        this.f8616a = true;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void onStop() {
        super.onStop();
        this.f8616a = false;
    }
}
