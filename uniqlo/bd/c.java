package bd;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.z0;

/* compiled from: MaterialResources.java */
/* loaded from: classes2.dex */
public final class c {
    public static ColorStateList a(@NonNull Context context, @NonNull TypedArray typedArray, int i10) {
        int resourceId;
        ColorStateList colorStateList;
        if (typedArray.hasValue(i10) && (resourceId = typedArray.getResourceId(i10, 0)) != 0 && (colorStateList = j0.a.getColorStateList(context, resourceId)) != null) {
            return colorStateList;
        }
        return typedArray.getColorStateList(i10);
    }

    public static ColorStateList b(@NonNull Context context, @NonNull z0 z0Var, int i10) {
        int i11;
        ColorStateList colorStateList;
        if (z0Var.l(i10) && (i11 = z0Var.i(i10, 0)) != 0 && (colorStateList = j0.a.getColorStateList(context, i11)) != null) {
            return colorStateList;
        }
        return z0Var.b(i10);
    }

    public static Drawable c(@NonNull Context context, @NonNull TypedArray typedArray, int i10) {
        int resourceId;
        Drawable a10;
        if (typedArray.hasValue(i10) && (resourceId = typedArray.getResourceId(i10, 0)) != 0 && (a10 = j.a.a(context, resourceId)) != null) {
            return a10;
        }
        return typedArray.getDrawable(i10);
    }

    public static boolean d(@NonNull Context context) {
        if (context.getResources().getConfiguration().fontScale >= 1.3f) {
            return true;
        }
        return false;
    }
}
