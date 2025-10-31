package com.skydoves.balloon.vectortext;

import aj.t;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import fj.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: VectorTextView.kt */
@Metadata
/* loaded from: classes2.dex */
public final class VectorTextView extends AppCompatTextView {

    /* renamed from: i, reason: collision with root package name */
    public a f10617i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VectorTextView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t.f1115a);
            Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "context.obtainStyledAttr…styleable.VectorTextView)");
            setDrawableTextViewParams(new a(t.e0(obtainStyledAttributes.getResourceId(5, Integer.MIN_VALUE)), t.e0(obtainStyledAttributes.getResourceId(1, Integer.MIN_VALUE)), t.e0(obtainStyledAttributes.getResourceId(0, Integer.MIN_VALUE)), t.e0(obtainStyledAttributes.getResourceId(7, Integer.MIN_VALUE)), null, null, null, null, t.e0(obtainStyledAttributes.getResourceId(3, Integer.MIN_VALUE)), t.e0(obtainStyledAttributes.getColor(6, Integer.MIN_VALUE)), t.e0(obtainStyledAttributes.getResourceId(8, Integer.MIN_VALUE)), t.e0(obtainStyledAttributes.getResourceId(2, Integer.MIN_VALUE)), t.e0(obtainStyledAttributes.getResourceId(4, Integer.MIN_VALUE)), 8176));
            obtainStyledAttributes.recycle();
        }
    }

    public final a getDrawableTextViewParams() {
        return this.f10617i;
    }

    public final void setDrawableTextViewParams(a aVar) {
        if (aVar != null) {
            cj.a.a(this, aVar);
        } else {
            aVar = null;
        }
        this.f10617i = aVar;
    }
}
