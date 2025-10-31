package jc;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;

/* compiled from: BottomSheetDialog.java */
/* loaded from: classes2.dex */
public final class e extends v0.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.bottomsheet.b f17903d;

    public e(com.google.android.material.bottomsheet.b bVar) {
        this.f17903d = bVar;
    }

    @Override // v0.a
    public final void d(@NonNull w0.f fVar, View view) {
        View.AccessibilityDelegate accessibilityDelegate = this.f32828a;
        AccessibilityNodeInfo accessibilityNodeInfo = fVar.f33709a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        if (this.f17903d.f9079r) {
            fVar.a(1048576);
            accessibilityNodeInfo.setDismissable(true);
        } else {
            accessibilityNodeInfo.setDismissable(false);
        }
    }

    @Override // v0.a
    public final boolean g(View view, int i10, Bundle bundle) {
        if (i10 == 1048576) {
            com.google.android.material.bottomsheet.b bVar = this.f17903d;
            if (bVar.f9079r) {
                bVar.cancel();
                return true;
            }
        }
        return super.g(view, i10, bundle);
    }
}
