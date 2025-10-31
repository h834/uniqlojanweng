package r;

import android.os.Handler;
import android.widget.TextView;
import r.b0;

/* compiled from: FingerprintDialogFragment.java */
/* loaded from: classes.dex */
public final class d0 implements androidx.lifecycle.y<CharSequence> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f28899a;

    public d0(b0 b0Var) {
        this.f28899a = b0Var;
    }

    @Override // androidx.lifecycle.y
    public final void b(CharSequence charSequence) {
        CharSequence charSequence2 = charSequence;
        b0 b0Var = this.f28899a;
        Handler handler = b0Var.f28889v0;
        b0.a aVar = b0Var.f28890w0;
        handler.removeCallbacks(aVar);
        TextView textView = b0Var.B0;
        if (textView != null) {
            textView.setText(charSequence2);
        }
        b0Var.f28889v0.postDelayed(aVar, 2000L);
    }
}
