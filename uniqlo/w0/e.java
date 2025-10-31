package w0;

import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import androidx.annotation.NonNull;
import java.util.WeakHashMap;
import jd.k;
import v0.e0;
import v0.p0;

/* compiled from: AccessibilityManagerCompat.java */
/* loaded from: classes.dex */
public final class e implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final d f33708a;

    public e(@NonNull d dVar) {
        this.f33708a = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        return this.f33708a.equals(((e) obj).f33708a);
    }

    public final int hashCode() {
        return this.f33708a.hashCode();
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z10) {
        boolean z11;
        k kVar = (k) ((gl.i) this.f33708a).f14885b;
        AutoCompleteTextView autoCompleteTextView = kVar.h;
        if (autoCompleteTextView != null) {
            int i10 = 1;
            if (autoCompleteTextView.getInputType() != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11) {
                if (z10) {
                    i10 = 2;
                }
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                e0.d.s(kVar.f17941d, i10);
            }
        }
    }
}
