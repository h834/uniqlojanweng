package v0;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class w0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32942a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f32943b;

    public /* synthetic */ w0(View view, int i10) {
        this.f32942a = i10;
        this.f32943b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f32942a;
        View this_setVisibleForBinding = this.f32943b;
        switch (i10) {
            case 0:
                ((InputMethodManager) this_setVisibleForBinding.getContext().getSystemService("input_method")).showSoftInput(this_setVisibleForBinding, 0);
                return;
            default:
                Intrinsics.checkNotNullParameter(this_setVisibleForBinding, "$this_setVisibleForBinding");
                this_setVisibleForBinding.setVisibility(8);
                return;
        }
    }
}
