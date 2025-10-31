package uf;

import android.view.View;
import android.view.WindowManager;

/* compiled from: FiamWindowManager.java */
/* loaded from: classes2.dex */
public final class i extends v {

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ WindowManager.LayoutParams f32521w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ WindowManager f32522x;

    /* renamed from: y, reason: collision with root package name */
    public final /* synthetic */ vf.c f32523y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(View view, h hVar, WindowManager.LayoutParams layoutParams, WindowManager windowManager, vf.c cVar) {
        super(view, hVar);
        this.f32521w = layoutParams;
        this.f32522x = windowManager;
        this.f32523y = cVar;
    }

    @Override // uf.v
    public final float b() {
        return this.f32521w.x;
    }

    @Override // uf.v
    public final void c(float f10) {
        WindowManager.LayoutParams layoutParams = this.f32521w;
        layoutParams.x = (int) f10;
        this.f32522x.updateViewLayout(this.f32523y.e(), layoutParams);
    }
}
