package com.uniqlo.ja.catalogue.view.widget.cmsER;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import ek.b;
import fp.a;
import ij.y;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yr.d;
import yr.e;

/* compiled from: AnnotationERWidget.kt */
@Metadata
/* loaded from: classes2.dex */
public final class AnnotationERWidget extends ConstraintLayout {

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final d f11158y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnotationERWidget(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f11158y = e.a(new a(context, this));
    }

    private final y getBinding() {
        return (y) this.f11158y.getValue();
    }

    public final void setAnnotationLayoutData(b bVar) {
        if (bVar != null) {
            getBinding().n0(bVar);
        }
    }
}
