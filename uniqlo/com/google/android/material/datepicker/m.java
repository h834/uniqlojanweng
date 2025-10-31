package com.google.android.material.datepicker;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;

/* compiled from: MaterialCalendar.java */
/* loaded from: classes2.dex */
public final class m extends v0.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f9261d;

    public m(j jVar) {
        this.f9261d = jVar;
    }

    @Override // v0.a
    public final void d(@NonNull w0.f fVar, View view) {
        String y10;
        View.AccessibilityDelegate accessibilityDelegate = this.f32828a;
        AccessibilityNodeInfo accessibilityNodeInfo = fVar.f33709a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        j jVar = this.f9261d;
        if (jVar.f9256s0.getVisibility() == 0) {
            y10 = jVar.y(R.string.mtrl_picker_toggle_to_year_selection);
        } else {
            y10 = jVar.y(R.string.mtrl_picker_toggle_to_day_selection);
        }
        accessibilityNodeInfo.setHintText(y10);
    }
}
