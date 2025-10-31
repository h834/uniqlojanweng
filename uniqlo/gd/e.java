package gd;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import com.google.android.material.snackbar.BaseTransientBottomBar;

/* compiled from: BaseTransientBottomBar.java */
/* loaded from: classes2.dex */
public final class e extends v0.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseTransientBottomBar f14750d;

    public e(BaseTransientBottomBar baseTransientBottomBar) {
        this.f14750d = baseTransientBottomBar;
    }

    @Override // v0.a
    public final void d(@NonNull w0.f fVar, View view) {
        View.AccessibilityDelegate accessibilityDelegate = this.f32828a;
        AccessibilityNodeInfo accessibilityNodeInfo = fVar.f33709a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        fVar.a(1048576);
        accessibilityNodeInfo.setDismissable(true);
    }

    @Override // v0.a
    public final boolean g(View view, int i10, Bundle bundle) {
        if (i10 == 1048576) {
            this.f14750d.a();
            return true;
        }
        return super.g(view, i10, bundle);
    }
}
