package cd;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.StateSet;
import androidx.annotation.NonNull;

/* compiled from: RippleUtils.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f7342a = {R.attr.state_pressed};

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f7343b = {R.attr.state_focused};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f7344c = {R.attr.state_selected, R.attr.state_pressed};

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f7345d = {R.attr.state_selected};

    @NonNull
    public static ColorStateList a(ColorStateList colorStateList) {
        int[] iArr = f7343b;
        return new ColorStateList(new int[][]{f7345d, iArr, StateSet.NOTHING}, new int[]{b(colorStateList, f7344c), b(colorStateList, iArr), b(colorStateList, f7342a)});
    }

    public static int b(ColorStateList colorStateList, int[] iArr) {
        int i10;
        if (colorStateList != null) {
            i10 = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        } else {
            i10 = 0;
        }
        return m0.a.c(i10, Math.min(Color.alpha(i10) * 2, 255));
    }

    @NonNull
    public static ColorStateList c(ColorStateList colorStateList) {
        if (colorStateList != null) {
            return colorStateList;
        }
        return ColorStateList.valueOf(0);
    }

    public static boolean d(@NonNull int[] iArr) {
        boolean z10 = false;
        boolean z11 = false;
        for (int i10 : iArr) {
            if (i10 == 16842910) {
                z10 = true;
            } else if (i10 == 16842908 || i10 == 16842919 || i10 == 16843623) {
                z11 = true;
            }
        }
        if (!z10 || !z11) {
            return false;
        }
        return true;
    }
}
