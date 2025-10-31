package com.uniqlo.ja.catalogue.view.widget.cmsER;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import ao.f;
import ek.o;
import ek.t;
import ek.w0;
import ek.x0;
import fp.g;
import ij.et;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import yr.d;
import yr.e;
import zl.m1;

/* compiled from: MediaEnhancementERWidget.kt */
@Metadata
/* loaded from: classes2.dex */
public final class MediaEnhancementERWidget extends ConstraintLayout {

    /* renamed from: z, reason: collision with root package name */
    public static final /* synthetic */ int f11170z = 0;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final d f11171y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaEnhancementERWidget(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f11171y = e.a(new g(context, this));
    }

    private final et getViewBinding() {
        return (et) this.f11171y.getValue();
    }

    public final void i(x0 x0Var, @NotNull m1 productListViewModel, @NotNull OkHttpClient videoOkHttpClient, @NotNull t destination, boolean z10) {
        boolean z11;
        boolean z12;
        boolean z13;
        Intrinsics.checkNotNullParameter(productListViewModel, "productListViewModel");
        Intrinsics.checkNotNullParameter(videoOkHttpClient, "videoOkHttpClient");
        Intrinsics.checkNotNullParameter(destination, "destination");
        et viewBinding = getViewBinding();
        viewBinding.p0(x0Var);
        viewBinding.n0();
        o oVar = x0Var.f13274d;
        VideoImageERWidget videoImageERWidget = viewBinding.E;
        videoImageERWidget.q(oVar, videoOkHttpClient);
        viewBinding.o0(z10);
        videoImageERWidget.setOnClickListener(new f(4, productListViewModel, destination));
        boolean z14 = true;
        w0 w0Var = x0Var.f13277i;
        if (w0Var != null && w0Var.a()) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            viewBinding.F.a(w0Var, productListViewModel);
        }
        w0 w0Var2 = x0Var.f13278p;
        if (w0Var2 != null && w0Var2.a()) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z12) {
            viewBinding.G.a(w0Var2, productListViewModel);
        }
        w0 w0Var3 = x0Var.f13272b;
        if (w0Var3 != null && w0Var3.a()) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (z13) {
            viewBinding.C.a(w0Var3, productListViewModel);
        }
        w0 w0Var4 = x0Var.f13273c;
        if (w0Var4 == null || !w0Var4.a()) {
            z14 = false;
        }
        if (z14) {
            viewBinding.D.a(w0Var4, productListViewModel);
        }
    }
}
