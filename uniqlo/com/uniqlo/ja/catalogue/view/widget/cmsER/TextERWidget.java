package com.uniqlo.ja.catalogue.view.widget.cmsER;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import ek.q1;
import fp.h;
import ij.yt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yr.d;
import yr.e;

/* compiled from: TextERWidget.kt */
@Metadata
/* loaded from: classes2.dex */
public final class TextERWidget extends ConstraintLayout {

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final d f11172y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextERWidget(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f11172y = e.a(new h(context, this));
    }

    private final yt getBinding() {
        return (yt) this.f11172y.getValue();
    }

    public final void setTextData(q1 q1Var) {
        if (q1Var != null) {
            getBinding().n0(q1Var);
        }
    }
}
