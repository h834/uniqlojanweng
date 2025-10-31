package com.uniqlo.ja.catalogue.view.widget.cmsER;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import ek.b;
import ek.o;
import ek.q1;
import ek.w0;
import fp.f;
import ij.us;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yr.d;
import yr.e;
import zl.m1;

/* compiled from: MediaEnhancementCornerWidget.kt */
@Metadata
/* loaded from: classes2.dex */
public final class MediaEnhancementCornerContent extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final d f11169a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaEnhancementCornerContent(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f11169a = e.a(new f(context, this));
    }

    private final us getBinding() {
        return (us) this.f11169a.getValue();
    }

    public final void a(w0 w0Var, @NotNull m1 productListViewModel) {
        int i10;
        int i11;
        Intrinsics.checkNotNullParameter(productListViewModel, "productListViewModel");
        if (w0Var != null) {
            us binding = getBinding();
            binding.n0(w0Var);
            boolean booleanValue = ((Boolean) w0Var.f13258e.getValue()).booleanValue();
            o oVar = w0Var.f13254a;
            if (booleanValue) {
                Intrinsics.d(oVar, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.screen.cmsER.businessmodel.TextLayoutData");
                binding.F.setTextData((q1) oVar);
                return;
            }
            if (((Boolean) w0Var.f13257d.getValue()).booleanValue()) {
                Intrinsics.d(oVar, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.screen.cmsER.businessmodel.ButtonLayoutData");
                ek.d dVar = (ek.d) oVar;
                if (Intrinsics.a(dVar.f13040p, Boolean.FALSE)) {
                    i10 = -1;
                } else {
                    i10 = -2;
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i10, -2);
                if (w0Var.f13255b) {
                    i11 = 8388613;
                } else {
                    i11 = 8388611;
                }
                layoutParams.gravity = i11;
                ButtonERWidget buttonERWidget = binding.D;
                buttonERWidget.setLayoutParams(layoutParams);
                buttonERWidget.i(dVar, productListViewModel);
                return;
            }
            if (((Boolean) w0Var.f13259f.getValue()).booleanValue()) {
                Intrinsics.d(oVar, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.screen.cmsER.businessmodel.AnnotationLayoutData");
                binding.C.setAnnotationLayoutData((b) oVar);
                return;
            }
            binding.E.setVisibility(8);
        }
    }
}
