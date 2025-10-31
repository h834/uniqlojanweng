package fb;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.h0;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public class j extends androidx.fragment.app.n {

    /* renamed from: v0, reason: collision with root package name */
    public Dialog f13699v0;

    /* renamed from: w0, reason: collision with root package name */
    public DialogInterface.OnCancelListener f13700w0;

    /* renamed from: x0, reason: collision with root package name */
    public AlertDialog f13701x0;

    @Override // androidx.fragment.app.n, android.content.DialogInterface.OnCancelListener
    public final void onCancel(@NonNull DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f13700w0;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.n
    @NonNull
    public final Dialog v0(Bundle bundle) {
        Dialog dialog = this.f13699v0;
        if (dialog == null) {
            this.f3501m0 = false;
            if (this.f13701x0 == null) {
                Context u = u();
                com.google.android.gms.common.internal.r.j(u);
                this.f13701x0 = new AlertDialog.Builder(u).create();
            }
            return this.f13701x0;
        }
        return dialog;
    }

    @Override // androidx.fragment.app.n
    public final void z0(@NonNull h0 h0Var, String str) {
        super.z0(h0Var, str);
    }
}
