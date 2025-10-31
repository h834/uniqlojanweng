package com.fastretailing.design.widget;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tr.a;

/* compiled from: HideViewLayout.kt */
@Metadata
/* loaded from: classes.dex */
public final class HideViewLayout extends LinearLayout {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a<Boolean> f8191a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HideViewLayout(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        a<Boolean> D = a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f8191a = D;
    }

    @NotNull
    public final a<Boolean> getShownKeyboard() {
        return this.f8191a;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        boolean z10;
        if (i13 == 0) {
            return;
        }
        float f10 = (i11 - i13) / Resources.getSystem().getDisplayMetrics().density;
        float floatValue = Float.valueOf(f10).floatValue();
        boolean z11 = true;
        if (floatValue >= -160.0f && floatValue <= 160.0f) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return;
        }
        if (f10 <= 0.0f) {
            z11 = false;
        }
        a<Boolean> aVar = this.f8191a;
        if (z11) {
            aVar.c(Boolean.FALSE);
        } else {
            aVar.c(Boolean.TRUE);
        }
    }
}
