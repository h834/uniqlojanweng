package com.uniqlo.ja.catalogue.view.widget;

import ac.g;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.airbnb.lottie.LottieAnimationView;
import ep.d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lj.k0;
import lj.q0;
import org.jetbrains.annotations.NotNull;
import u5.c;

/* compiled from: FavoriteButton.kt */
@Metadata
/* loaded from: classes2.dex */
public final class FavoriteButton extends LottieAnimationView {
    public static final /* synthetic */ int H = 0;
    public final boolean E;
    public boolean F;
    public boolean G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FavoriteButton(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        this.F = true;
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, g.X, 0, 0);
        try {
            setFavorite(obtainStyledAttributes.getBoolean(1, false));
            this.E = obtainStyledAttributes.getBoolean(0, false);
            obtainStyledAttributes.recycle();
        } catch (Exception unused) {
        }
    }

    public final boolean getFavorite() {
        return this.G;
    }

    public final void i(Function0<Unit> function0) {
        Unit unit;
        if (function0 != null) {
            this.f7660p.f32081c.addListener(new d(this, function0));
            unit = Unit.f21786a;
        } else {
            unit = null;
        }
        if (unit == null) {
            setFavorite(true);
        }
        g();
    }

    public final void j() {
        if (!this.F) {
            setFrame(0);
        } else if (this.G) {
            setFrame((int) getMaxFrame());
        } else {
            setFrame(0);
        }
    }

    @Override // com.airbnb.lottie.LottieAnimationView, android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.E) {
            int a10 = k0.a(16);
            Intrinsics.checkNotNullParameter(this, "<this>");
            post(new q0(this, a10));
        }
    }

    @Override // com.airbnb.lottie.LottieAnimationView
    public void setComposition(@NotNull c composition) {
        Intrinsics.checkNotNullParameter(composition, "composition");
        super.setComposition(composition);
        j();
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        this.F = z10;
        j();
    }

    public final void setFavorite(boolean z10) {
        this.G = z10;
        j();
    }
}
