package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.widget.x;

/* compiled from: TintTypedArray.java */
/* loaded from: classes.dex */
public final class z0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f2765a;

    /* renamed from: b, reason: collision with root package name */
    public final TypedArray f2766b;

    /* renamed from: c, reason: collision with root package name */
    public TypedValue f2767c;

    public z0(Context context, TypedArray typedArray) {
        this.f2765a = context;
        this.f2766b = typedArray;
    }

    public static z0 m(Context context, AttributeSet attributeSet, int[] iArr, int i10) {
        return new z0(context, context.obtainStyledAttributes(attributeSet, iArr, i10, 0));
    }

    public final boolean a(int i10, boolean z10) {
        return this.f2766b.getBoolean(i10, z10);
    }

    public final ColorStateList b(int i10) {
        int resourceId;
        ColorStateList colorStateList;
        TypedArray typedArray = this.f2766b;
        if (typedArray.hasValue(i10) && (resourceId = typedArray.getResourceId(i10, 0)) != 0 && (colorStateList = j0.a.getColorStateList(this.f2765a, resourceId)) != null) {
            return colorStateList;
        }
        return typedArray.getColorStateList(i10);
    }

    public final int c(int i10, int i11) {
        return this.f2766b.getDimensionPixelOffset(i10, i11);
    }

    public final int d(int i10, int i11) {
        return this.f2766b.getDimensionPixelSize(i10, i11);
    }

    public final Drawable e(int i10) {
        int resourceId;
        TypedArray typedArray = this.f2766b;
        if (typedArray.hasValue(i10) && (resourceId = typedArray.getResourceId(i10, 0)) != 0) {
            return j.a.a(this.f2765a, resourceId);
        }
        return typedArray.getDrawable(i10);
    }

    public final Drawable f(int i10) {
        int resourceId;
        Drawable e10;
        if (this.f2766b.hasValue(i10) && (resourceId = this.f2766b.getResourceId(i10, 0)) != 0) {
            i a10 = i.a();
            Context context = this.f2765a;
            synchronized (a10) {
                e10 = a10.f2584a.e(resourceId, context, true);
            }
            return e10;
        }
        return null;
    }

    public final Typeface g(int i10, int i11, x.a aVar) {
        int resourceId = this.f2766b.getResourceId(i10, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f2767c == null) {
            this.f2767c = new TypedValue();
        }
        TypedValue typedValue = this.f2767c;
        ThreadLocal<TypedValue> threadLocal = l0.f.f22010a;
        Context context = this.f2765a;
        if (context.isRestricted()) {
            return null;
        }
        return l0.f.a(context, resourceId, typedValue, i11, aVar, true, false);
    }

    public final int h(int i10, int i11) {
        return this.f2766b.getInt(i10, i11);
    }

    public final int i(int i10, int i11) {
        return this.f2766b.getResourceId(i10, i11);
    }

    public final String j(int i10) {
        return this.f2766b.getString(i10);
    }

    public final CharSequence k(int i10) {
        return this.f2766b.getText(i10);
    }

    public final boolean l(int i10) {
        return this.f2766b.hasValue(i10);
    }

    public final void n() {
        this.f2766b.recycle();
    }
}
