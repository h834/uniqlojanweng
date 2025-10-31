package com.google.android.material.timepicker;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import w0.f;

/* compiled from: ClockFaceView.java */
/* loaded from: classes2.dex */
public final class b extends v0.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f9642d;

    public b(ClockFaceView clockFaceView) {
        this.f9642d = clockFaceView;
    }

    @Override // v0.a
    public final void d(@NonNull w0.f fVar, View view) {
        View.AccessibilityDelegate accessibilityDelegate = this.f32828a;
        AccessibilityNodeInfo accessibilityNodeInfo = fVar.f33709a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        int intValue = ((Integer) view.getTag(R.id.material_value_index)).intValue();
        if (intValue > 0) {
            accessibilityNodeInfo.setTraversalAfter(this.f9642d.F.get(intValue - 1));
        }
        fVar.j(f.c.a(0, 1, intValue, 1, view.isSelected()));
        accessibilityNodeInfo.setClickable(true);
        fVar.b(f.a.f33712e);
    }

    @Override // v0.a
    public final boolean g(View view, int i10, Bundle bundle) {
        if (i10 == 16) {
            long uptimeMillis = SystemClock.uptimeMillis();
            ClockFaceView clockFaceView = this.f9642d;
            view.getHitRect(clockFaceView.C);
            float centerX = clockFaceView.C.centerX();
            float centerY = clockFaceView.C.centerY();
            clockFaceView.B.onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, centerX, centerY, 0));
            clockFaceView.B.onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 1, centerX, centerY, 0));
            return true;
        }
        return super.g(view, i10, bundle);
    }
}
