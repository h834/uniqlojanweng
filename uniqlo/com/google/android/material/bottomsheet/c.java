package com.google.android.material.bottomsheet;

import android.app.Dialog;
import android.os.Bundle;
import androidx.annotation.NonNull;
import i.o;

/* compiled from: BottomSheetDialogFragment.java */
/* loaded from: classes2.dex */
public class c extends o {
    @Override // androidx.fragment.app.n
    public final void s0() {
        Dialog dialog = this.f3505q0;
        if (dialog instanceof b) {
            boolean z10 = ((b) dialog).f().Q;
        }
        u0(false, false);
    }

    @Override // i.o, androidx.fragment.app.n
    @NonNull
    public Dialog v0(Bundle bundle) {
        return new b(u(), this.f3499k0);
    }
}
