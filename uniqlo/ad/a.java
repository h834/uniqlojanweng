package ad;

import ac.g;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatRadioButton;
import bd.c;
import xc.k;
import z0.b;

/* compiled from: MaterialRadioButton.java */
/* loaded from: classes2.dex */
public final class a extends AppCompatRadioButton {

    /* renamed from: i, reason: collision with root package name */
    public static final int[][] f468i = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* renamed from: e, reason: collision with root package name */
    public ColorStateList f469e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f470f;

    public a(@NonNull Context context, AttributeSet attributeSet) {
        super(ld.a.a(context, attributeSet, com.uniqlo.sg.catalogue.R.attr.radioButtonStyle, 2132018434), attributeSet, 0);
        Context context2 = getContext();
        TypedArray d5 = k.d(context2, attributeSet, g.F, com.uniqlo.sg.catalogue.R.attr.radioButtonStyle, 2132018434, new int[0]);
        if (d5.hasValue(0)) {
            b.c(this, c.a(context2, d5, 0));
        }
        this.f470f = d5.getBoolean(1, false);
        d5.recycle();
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f469e == null) {
            int b9 = rc.a.b(this, com.uniqlo.sg.catalogue.R.attr.colorControlActivated);
            int b10 = rc.a.b(this, com.uniqlo.sg.catalogue.R.attr.colorOnSurface);
            int b11 = rc.a.b(this, com.uniqlo.sg.catalogue.R.attr.colorSurface);
            this.f469e = new ColorStateList(f468i, new int[]{rc.a.d(1.0f, b11, b9), rc.a.d(0.54f, b11, b10), rc.a.d(0.38f, b11, b10), rc.a.d(0.38f, b11, b10)});
        }
        return this.f469e;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f470f && b.a(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.f470f = z10;
        if (z10) {
            b.c(this, getMaterialThemeColorsTintList());
        } else {
            b.c(this, null);
        }
    }
}
