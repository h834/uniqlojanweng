package com.google.android.material.timepicker;

import android.view.ViewTreeObserver;

/* compiled from: ClockFaceView.java */
/* loaded from: classes2.dex */
public final class a implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f9641a;

    public a(ClockFaceView clockFaceView) {
        this.f9641a = clockFaceView;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ClockFaceView clockFaceView = this.f9641a;
        if (!clockFaceView.isShown()) {
            return true;
        }
        clockFaceView.getViewTreeObserver().removeOnPreDrawListener(this);
        int height = ((clockFaceView.getHeight() / 2) - clockFaceView.B.f9629d) - clockFaceView.J;
        if (height != clockFaceView.f9644z) {
            clockFaceView.f9644z = height;
            clockFaceView.i();
            int i10 = clockFaceView.f9644z;
            ClockHandView clockHandView = clockFaceView.B;
            clockHandView.f9637t = i10;
            clockHandView.invalidate();
        }
        return true;
    }
}
