package com.uniqlo.ja.catalogue.view.widget.cmsER;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import ek.j0;
import fp.c;
import ij.yp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import yr.d;
import yr.e;

/* compiled from: ImagePlusTextERWidget.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ImagePlusTextERWidget extends ConstraintLayout {

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final d f11160y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagePlusTextERWidget(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f11160y = e.a(new c(context, this));
    }

    private final yp getImagePlusTextErWidgetBinding() {
        return (yp) this.f11160y.getValue();
    }

    public final void i(j0 j0Var, @NotNull OkHttpClient videoOkHttpClient, boolean z10) {
        String str;
        Intrinsics.checkNotNullParameter(videoOkHttpClient, "videoOkHttpClient");
        getImagePlusTextErWidgetBinding().n0(j0Var);
        getImagePlusTextErWidgetBinding().o0();
        getImagePlusTextErWidgetBinding().J.q(j0Var.f13109i, videoOkHttpClient);
        ConstraintLayout linkImagePlusTextWidget = getImagePlusTextErWidgetBinding().L;
        Intrinsics.checkNotNullExpressionValue(linkImagePlusTextWidget, "linkImagePlusTextWidget");
        String str2 = "h,1:1";
        if (z10) {
            str = "h,1:1";
        } else {
            str = "h,3:4";
        }
        ViewGroup.LayoutParams layoutParams = linkImagePlusTextWidget.getLayoutParams();
        Intrinsics.d(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
        bVar.G = str;
        linkImagePlusTextWidget.setLayoutParams(bVar);
        VideoImageERWidget imageVideoWidget = getImagePlusTextErWidgetBinding().J;
        Intrinsics.checkNotNullExpressionValue(imageVideoWidget, "imageVideoWidget");
        if (z10) {
            str2 = "h,4:3";
        }
        ViewGroup.LayoutParams layoutParams2 = imageVideoWidget.getLayoutParams();
        Intrinsics.d(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar2 = (ConstraintLayout.b) layoutParams2;
        bVar2.G = str2;
        imageVideoWidget.setLayoutParams(bVar2);
        Unit unit = Unit.f21786a;
    }
}
