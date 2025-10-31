package com.skydoves.balloon.radius;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import dj.b;
import dj.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ms.l;
import ms.z;
import org.jetbrains.annotations.NotNull;
import ts.h;

/* compiled from: RadiusLayout.kt */
@Metadata
/* loaded from: classes2.dex */
public final class RadiusLayout extends FrameLayout {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ h<Object>[] f10614c;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Path f10615a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final b f10616b;

    static {
        l lVar = new l(RadiusLayout.class, "radius", "getRadius()F");
        z.f23717a.getClass();
        f10614c = new h[]{lVar};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadiusLayout(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f10615a = new Path();
        this.f10616b = c.a(this, Float.valueOf(0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.clipPath(this.f10615a);
        super.dispatchDraw(canvas);
    }

    public final float getRadius() {
        return ((Number) this.f10616b.a(this, f10614c[0])).floatValue();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f10615a.addRoundRect(new RectF(0.0f, 0.0f, i10, i11), getRadius(), getRadius(), Path.Direction.CW);
    }

    public final void setRadius(float f10) {
        h<Object> hVar = f10614c[0];
        this.f10616b.b(Float.valueOf(f10), hVar);
    }
}
