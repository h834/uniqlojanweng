package com.google.android.material.datepicker;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;

/* compiled from: MaterialCalendarGridView.java */
/* loaded from: classes2.dex */
public final class q extends v0.a {
    @Override // v0.a
    public final void d(@NonNull w0.f fVar, View view) {
        View.AccessibilityDelegate accessibilityDelegate = this.f32828a;
        AccessibilityNodeInfo accessibilityNodeInfo = fVar.f33709a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo(null);
    }
}
