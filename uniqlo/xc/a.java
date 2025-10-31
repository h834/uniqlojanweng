package xc;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import com.google.android.material.internal.CheckableImageButton;

/* compiled from: CheckableImageButton.java */
/* loaded from: classes2.dex */
public final class a extends v0.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CheckableImageButton f35246d;

    public a(CheckableImageButton checkableImageButton) {
        this.f35246d = checkableImageButton;
    }

    @Override // v0.a
    public final void c(View view, @NonNull AccessibilityEvent accessibilityEvent) {
        super.c(view, accessibilityEvent);
        accessibilityEvent.setChecked(this.f35246d.isChecked());
    }

    @Override // v0.a
    public final void d(@NonNull w0.f fVar, View view) {
        View.AccessibilityDelegate accessibilityDelegate = this.f32828a;
        AccessibilityNodeInfo accessibilityNodeInfo = fVar.f33709a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        CheckableImageButton checkableImageButton = this.f35246d;
        accessibilityNodeInfo.setCheckable(checkableImageButton.f9392e);
        accessibilityNodeInfo.setChecked(checkableImageButton.isChecked());
    }
}
