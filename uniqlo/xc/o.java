package xc;

import android.view.View;
import androidx.annotation.NonNull;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;

/* compiled from: ViewUtils.java */
/* loaded from: classes2.dex */
public final class o implements View.OnAttachStateChangeListener {
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(@NonNull View view) {
        view.removeOnAttachStateChangeListener(this);
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        e0.h.c(view);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
