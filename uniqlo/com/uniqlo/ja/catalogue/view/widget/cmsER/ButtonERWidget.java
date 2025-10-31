package com.uniqlo.ja.catalogue.view.widget.cmsER;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import fp.b;
import ij.iq;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yr.d;
import yr.e;
import zl.m1;

/* compiled from: ButtonERWidget.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ButtonERWidget extends ConstraintLayout {

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final d f11159y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ButtonERWidget(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f11159y = e.a(new b(context, this));
    }

    private final iq getBinding() {
        return (iq) this.f11159y.getValue();
    }

    public final void i(ek.d dVar, @NotNull m1 productListViewModel) {
        int i10;
        Intrinsics.checkNotNullParameter(productListViewModel, "productListViewModel");
        iq binding = getBinding();
        TextView textView = binding.D;
        if (Intrinsics.a(dVar.f13040p, Boolean.FALSE)) {
            i10 = -1;
        } else {
            i10 = -2;
        }
        textView.setLayoutParams(new ConstraintLayout.b(i10, -2));
        binding.n0(dVar);
        binding.o0(dVar.u);
        binding.q0(productListViewModel);
        binding.p0(true);
    }
}
