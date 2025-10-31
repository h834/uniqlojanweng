package i;

import android.app.Dialog;
import android.os.Bundle;
import androidx.annotation.NonNull;

/* compiled from: AppCompatDialogFragment.java */
/* loaded from: classes.dex */
public class o extends androidx.fragment.app.n {
    @Override // androidx.fragment.app.n
    @NonNull
    public Dialog v0(Bundle bundle) {
        return new n(u(), this.f3499k0);
    }

    @Override // androidx.fragment.app.n
    public void y0(@NonNull Dialog dialog, int i10) {
        if (dialog instanceof n) {
            n nVar = (n) dialog;
            if (i10 != 1 && i10 != 2) {
                if (i10 == 3) {
                    dialog.getWindow().addFlags(24);
                } else {
                    return;
                }
            }
            nVar.c().w(1);
            return;
        }
        super.y0(dialog, i10);
    }
}
