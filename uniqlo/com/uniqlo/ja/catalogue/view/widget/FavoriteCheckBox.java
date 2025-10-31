package com.uniqlo.ja.catalogue.view.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatCheckBox;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FavoriteCheckBox.kt */
@Metadata
/* loaded from: classes2.dex */
public final class FavoriteCheckBox extends AppCompatCheckBox {

    /* renamed from: e, reason: collision with root package name */
    public boolean f11114e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FavoriteCheckBox(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void c(@NotNull FavoriteCheckBox view, boolean z10) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setIsBffVersion2(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setIsBffVersion2(boolean z10) {
        this.f11114e = z10;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final boolean isChecked() {
        if (this.f11114e) {
            return false;
        }
        return super.isChecked();
    }

    @Override // android.view.View
    public final boolean isClickable() {
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f11114e) {
            setChecked(false);
        }
    }
}
