package fb;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.annotation.NonNull;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class c extends DialogFragment {

    /* renamed from: a, reason: collision with root package name */
    public Dialog f13676a;

    /* renamed from: b, reason: collision with root package name */
    public DialogInterface.OnCancelListener f13677b;

    /* renamed from: c, reason: collision with root package name */
    public AlertDialog f13678c;

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(@NonNull DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f13677b;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    @NonNull
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.f13676a;
        if (dialog == null) {
            setShowsDialog(false);
            if (this.f13678c == null) {
                Activity activity = getActivity();
                com.google.android.gms.common.internal.r.j(activity);
                this.f13678c = new AlertDialog.Builder(activity).create();
            }
            return this.f13678c;
        }
        return dialog;
    }

    @Override // android.app.DialogFragment
    public final void show(@NonNull FragmentManager fragmentManager, String str) {
        super.show(fragmentManager, str);
    }
}
