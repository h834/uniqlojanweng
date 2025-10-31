package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.WeakHashMap;
import l0.f;
import v0.e0;
import z0.j;

/* compiled from: AppCompatTextHelper.java */
/* loaded from: classes.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f2734a;

    /* renamed from: b, reason: collision with root package name */
    public x0 f2735b;

    /* renamed from: c, reason: collision with root package name */
    public x0 f2736c;

    /* renamed from: d, reason: collision with root package name */
    public x0 f2737d;

    /* renamed from: e, reason: collision with root package name */
    public x0 f2738e;

    /* renamed from: f, reason: collision with root package name */
    public x0 f2739f;

    /* renamed from: g, reason: collision with root package name */
    public x0 f2740g;
    public x0 h;

    /* renamed from: i, reason: collision with root package name */
    @NonNull
    public final z f2741i;

    /* renamed from: j, reason: collision with root package name */
    public int f2742j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f2743k = -1;

    /* renamed from: l, reason: collision with root package name */
    public Typeface f2744l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2745m;

    /* compiled from: AppCompatTextHelper.java */
    /* loaded from: classes.dex */
    public static class b {
        public static Drawable[] a(TextView textView) {
            return textView.getCompoundDrawablesRelative();
        }

        public static void b(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        }

        public static void c(TextView textView, Locale locale) {
            textView.setTextLocale(locale);
        }
    }

    /* compiled from: AppCompatTextHelper.java */
    /* loaded from: classes.dex */
    public static class c {
        public static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }

        public static void b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    /* compiled from: AppCompatTextHelper.java */
    /* loaded from: classes.dex */
    public static class d {
        public static int a(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        public static void b(TextView textView, int i10, int i11, int i12, int i13) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
        }

        public static void c(TextView textView, int[] iArr, int i10) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
        }

        public static boolean d(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    /* compiled from: AppCompatTextHelper.java */
    /* loaded from: classes.dex */
    public static class e {
        public static Typeface a(Typeface typeface, int i10, boolean z10) {
            return Typeface.create(typeface, i10, z10);
        }
    }

    public x(@NonNull TextView textView) {
        this.f2734a = textView;
        this.f2741i = new z(textView);
    }

    public static x0 c(Context context, i iVar, int i10) {
        ColorStateList h;
        synchronized (iVar) {
            h = iVar.f2584a.h(context, i10);
        }
        if (h != null) {
            x0 x0Var = new x0();
            x0Var.f2753d = true;
            x0Var.f2750a = h;
            return x0Var;
        }
        return null;
    }

    public static void h(@NonNull TextView textView, InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
        int i10;
        int i11;
        boolean z10;
        int i12;
        CharSequence subSequence;
        int i13 = Build.VERSION.SDK_INT;
        if (i13 < 30 && inputConnection != null) {
            CharSequence text = textView.getText();
            if (i13 >= 30) {
                editorInfo.setInitialSurroundingSubText(text, 0);
                return;
            }
            text.getClass();
            if (i13 >= 30) {
                editorInfo.setInitialSurroundingSubText(text, 0);
                return;
            }
            int i14 = editorInfo.initialSelStart;
            int i15 = editorInfo.initialSelEnd;
            if (i14 > i15) {
                i10 = i15 + 0;
            } else {
                i10 = i14 + 0;
            }
            if (i14 > i15) {
                i11 = i14 - 0;
            } else {
                i11 = i15 + 0;
            }
            int length = text.length();
            if (i10 >= 0 && i11 <= length) {
                int i16 = editorInfo.inputType & 4095;
                if (i16 != 129 && i16 != 225 && i16 != 18) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    y0.a.a(editorInfo, null, 0, 0);
                    return;
                }
                if (length <= 2048) {
                    y0.a.a(editorInfo, text, i10, i11);
                    return;
                }
                int i17 = i11 - i10;
                if (i17 > 1024) {
                    i12 = 0;
                } else {
                    i12 = i17;
                }
                int i18 = 2048 - i12;
                int min = Math.min(text.length() - i11, i18 - Math.min(i10, (int) (i18 * 0.8d)));
                int min2 = Math.min(i10, i18 - min);
                int i19 = i10 - min2;
                if (Character.isLowSurrogate(text.charAt(i19))) {
                    i19++;
                    min2--;
                }
                if (Character.isHighSurrogate(text.charAt((i11 + min) - 1))) {
                    min--;
                }
                int i20 = min2 + i12 + min;
                if (i12 != i17) {
                    subSequence = TextUtils.concat(text.subSequence(i19, i19 + min2), text.subSequence(i11, min + i11));
                } else {
                    subSequence = text.subSequence(i19, i20 + i19);
                }
                int i21 = min2 + 0;
                y0.a.a(editorInfo, subSequence, i21, i12 + i21);
                return;
            }
            y0.a.a(editorInfo, null, 0, 0);
        }
    }

    public final void a(Drawable drawable, x0 x0Var) {
        if (drawable != null && x0Var != null) {
            i.e(drawable, x0Var, this.f2734a.getDrawableState());
        }
    }

    public final void b() {
        x0 x0Var = this.f2735b;
        TextView textView = this.f2734a;
        if (x0Var != null || this.f2736c != null || this.f2737d != null || this.f2738e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.f2735b);
            a(compoundDrawables[1], this.f2736c);
            a(compoundDrawables[2], this.f2737d);
            a(compoundDrawables[3], this.f2738e);
        }
        if (this.f2739f != null || this.f2740g != null) {
            Drawable[] a10 = b.a(textView);
            a(a10[0], this.f2739f);
            a(a10[2], this.f2740g);
        }
    }

    public final ColorStateList d() {
        x0 x0Var = this.h;
        if (x0Var != null) {
            return x0Var.f2750a;
        }
        return null;
    }

    public final PorterDuff.Mode e() {
        x0 x0Var = this.h;
        if (x0Var != null) {
            return x0Var.f2751b;
        }
        return null;
    }

    public final void f(AttributeSet attributeSet, int i10) {
        boolean z10;
        boolean z11;
        String str;
        String str2;
        float f10;
        float f11;
        float f12;
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        Drawable drawable4;
        Drawable drawable5;
        Drawable drawable6;
        int i11;
        int i12;
        int i13;
        int i14;
        int resourceId;
        int i15;
        TextView textView = this.f2734a;
        Context context = textView.getContext();
        i a10 = i.a();
        int[] iArr = mp.t.H;
        z0 m4 = z0.m(context, attributeSet, iArr, i10);
        v0.e0.l(textView, textView.getContext(), iArr, attributeSet, m4.f2766b, i10);
        int i16 = m4.i(0, -1);
        if (m4.l(3)) {
            this.f2735b = c(context, a10, m4.i(3, 0));
        }
        if (m4.l(1)) {
            this.f2736c = c(context, a10, m4.i(1, 0));
        }
        if (m4.l(4)) {
            this.f2737d = c(context, a10, m4.i(4, 0));
        }
        if (m4.l(2)) {
            this.f2738e = c(context, a10, m4.i(2, 0));
        }
        if (m4.l(5)) {
            this.f2739f = c(context, a10, m4.i(5, 0));
        }
        if (m4.l(6)) {
            this.f2740g = c(context, a10, m4.i(6, 0));
        }
        m4.n();
        boolean z12 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        int[] iArr2 = mp.t.X;
        if (i16 != -1) {
            z0 z0Var = new z0(context, context.obtainStyledAttributes(i16, iArr2));
            if (!z12 && z0Var.l(14)) {
                z10 = z0Var.a(14, false);
                z11 = true;
            } else {
                z10 = false;
                z11 = false;
            }
            k(context, z0Var);
            if (z0Var.l(15)) {
                str = z0Var.j(15);
                i15 = 13;
            } else {
                i15 = 13;
                str = null;
            }
            if (z0Var.l(i15)) {
                str2 = z0Var.j(i15);
            } else {
                str2 = null;
            }
            z0Var.n();
        } else {
            z10 = false;
            z11 = false;
            str = null;
            str2 = null;
        }
        z0 z0Var2 = new z0(context, context.obtainStyledAttributes(attributeSet, iArr2, i10, 0));
        if (!z12 && z0Var2.l(14)) {
            z10 = z0Var2.a(14, false);
            z11 = true;
        }
        if (z0Var2.l(15)) {
            str = z0Var2.j(15);
        }
        if (z0Var2.l(13)) {
            str2 = z0Var2.j(13);
        }
        String str3 = str2;
        if (z0Var2.l(0) && z0Var2.d(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        k(context, z0Var2);
        z0Var2.n();
        if (!z12 && z11) {
            textView.setAllCaps(z10);
        }
        Typeface typeface = this.f2744l;
        if (typeface != null) {
            if (this.f2743k == -1) {
                textView.setTypeface(typeface, this.f2742j);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (str3 != null) {
            d.d(textView, str3);
        }
        if (str != null) {
            c.b(textView, c.a(str));
        }
        int[] iArr3 = mp.t.I;
        z zVar = this.f2741i;
        Context context2 = zVar.f2764i;
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr3, i10, 0);
        TextView textView2 = zVar.h;
        v0.e0.l(textView2, textView2.getContext(), iArr3, attributeSet, obtainStyledAttributes, i10);
        if (obtainStyledAttributes.hasValue(5)) {
            zVar.f2757a = obtainStyledAttributes.getInt(5, 0);
        }
        if (obtainStyledAttributes.hasValue(4)) {
            f10 = obtainStyledAttributes.getDimension(4, -1.0f);
        } else {
            f10 = -1.0f;
        }
        if (obtainStyledAttributes.hasValue(2)) {
            f11 = obtainStyledAttributes.getDimension(2, -1.0f);
        } else {
            f11 = -1.0f;
        }
        if (obtainStyledAttributes.hasValue(1)) {
            f12 = obtainStyledAttributes.getDimension(1, -1.0f);
        } else {
            f12 = -1.0f;
        }
        if (obtainStyledAttributes.hasValue(3) && (resourceId = obtainStyledAttributes.getResourceId(3, 0)) > 0) {
            TypedArray obtainTypedArray = obtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            int length = obtainTypedArray.length();
            int[] iArr4 = new int[length];
            if (length > 0) {
                for (int i17 = 0; i17 < length; i17++) {
                    iArr4[i17] = obtainTypedArray.getDimensionPixelSize(i17, -1);
                }
                zVar.f2762f = z.a(iArr4);
                zVar.c();
            }
            obtainTypedArray.recycle();
        }
        obtainStyledAttributes.recycle();
        if (zVar.d()) {
            if (zVar.f2757a == 1) {
                if (!zVar.f2763g) {
                    DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                    if (f11 == -1.0f) {
                        i14 = 2;
                        f11 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                    } else {
                        i14 = 2;
                    }
                    if (f12 == -1.0f) {
                        f12 = TypedValue.applyDimension(i14, 112.0f, displayMetrics);
                    }
                    if (f10 == -1.0f) {
                        f10 = 1.0f;
                    }
                    zVar.e(f11, f12, f10);
                }
                zVar.b();
            }
        } else {
            zVar.f2757a = 0;
        }
        Method method = g1.f2575a;
        if (zVar.f2757a != 0) {
            int[] iArr5 = zVar.f2762f;
            if (iArr5.length > 0) {
                if (d.a(textView) != -1.0f) {
                    d.b(textView, Math.round(zVar.f2760d), Math.round(zVar.f2761e), Math.round(zVar.f2759c), 0);
                } else {
                    d.c(textView, iArr5, 0);
                }
            }
        }
        z0 z0Var3 = new z0(context, context.obtainStyledAttributes(attributeSet, iArr3));
        int i18 = z0Var3.i(8, -1);
        if (i18 != -1) {
            drawable = a10.b(context, i18);
        } else {
            drawable = null;
        }
        int i19 = z0Var3.i(13, -1);
        if (i19 != -1) {
            drawable2 = a10.b(context, i19);
        } else {
            drawable2 = null;
        }
        int i20 = z0Var3.i(9, -1);
        if (i20 != -1) {
            drawable3 = a10.b(context, i20);
        } else {
            drawable3 = null;
        }
        int i21 = z0Var3.i(6, -1);
        if (i21 != -1) {
            drawable4 = a10.b(context, i21);
        } else {
            drawable4 = null;
        }
        int i22 = z0Var3.i(10, -1);
        if (i22 != -1) {
            drawable5 = a10.b(context, i22);
        } else {
            drawable5 = null;
        }
        int i23 = z0Var3.i(7, -1);
        if (i23 != -1) {
            drawable6 = a10.b(context, i23);
        } else {
            drawable6 = null;
        }
        if (drawable5 == null && drawable6 == null) {
            if (drawable != null || drawable2 != null || drawable3 != null || drawable4 != null) {
                Drawable[] a11 = b.a(textView);
                Drawable drawable7 = a11[0];
                if (drawable7 == null && a11[2] == null) {
                    Drawable[] compoundDrawables = textView.getCompoundDrawables();
                    if (drawable == null) {
                        drawable = compoundDrawables[0];
                    }
                    if (drawable2 == null) {
                        drawable2 = compoundDrawables[1];
                    }
                    if (drawable3 == null) {
                        drawable3 = compoundDrawables[2];
                    }
                    if (drawable4 == null) {
                        drawable4 = compoundDrawables[3];
                    }
                    textView.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
                } else {
                    if (drawable2 == null) {
                        drawable2 = a11[1];
                    }
                    Drawable drawable8 = a11[2];
                    if (drawable4 == null) {
                        drawable4 = a11[3];
                    }
                    b.b(textView, drawable7, drawable2, drawable8, drawable4);
                }
            }
        } else {
            Drawable[] a12 = b.a(textView);
            if (drawable5 == null) {
                drawable5 = a12[0];
            }
            if (drawable2 == null) {
                drawable2 = a12[1];
            }
            if (drawable6 == null) {
                drawable6 = a12[2];
            }
            if (drawable4 == null) {
                drawable4 = a12[3];
            }
            b.b(textView, drawable5, drawable2, drawable6, drawable4);
        }
        if (z0Var3.l(11)) {
            j.c.f(textView, z0Var3.b(11));
        }
        if (z0Var3.l(12)) {
            i11 = -1;
            j.c.g(textView, g0.c(z0Var3.h(12, -1), null));
        } else {
            i11 = -1;
        }
        int d5 = z0Var3.d(15, i11);
        int d10 = z0Var3.d(18, i11);
        int d11 = z0Var3.d(19, i11);
        z0Var3.n();
        if (d5 != i11) {
            u0.g.b(d5);
            j.e.c(textView, d5);
        }
        if (d10 != i11) {
            u0.g.b(d10);
            Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
            if (j.a.a(textView)) {
                i13 = fontMetricsInt.bottom;
            } else {
                i13 = fontMetricsInt.descent;
            }
            if (d10 > Math.abs(i13)) {
                textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), d10 - i13);
            }
            i12 = -1;
        } else {
            i12 = i11;
        }
        if (d11 != i12) {
            u0.g.b(d11);
            if (d11 != textView.getPaint().getFontMetricsInt(null)) {
                textView.setLineSpacing(d11 - r1, 1.0f);
            }
        }
    }

    public final void g(Context context, int i10) {
        String j10;
        z0 z0Var = new z0(context, context.obtainStyledAttributes(i10, mp.t.X));
        boolean l10 = z0Var.l(14);
        TextView textView = this.f2734a;
        if (l10) {
            textView.setAllCaps(z0Var.a(14, false));
        }
        if (z0Var.l(0) && z0Var.d(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        k(context, z0Var);
        if (z0Var.l(13) && (j10 = z0Var.j(13)) != null) {
            d.d(textView, j10);
        }
        z0Var.n();
        Typeface typeface = this.f2744l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.f2742j);
        }
    }

    public final void i(ColorStateList colorStateList) {
        boolean z10;
        if (this.h == null) {
            this.h = new x0();
        }
        x0 x0Var = this.h;
        x0Var.f2750a = colorStateList;
        if (colorStateList != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        x0Var.f2753d = z10;
        this.f2735b = x0Var;
        this.f2736c = x0Var;
        this.f2737d = x0Var;
        this.f2738e = x0Var;
        this.f2739f = x0Var;
        this.f2740g = x0Var;
    }

    public final void j(PorterDuff.Mode mode) {
        boolean z10;
        if (this.h == null) {
            this.h = new x0();
        }
        x0 x0Var = this.h;
        x0Var.f2751b = mode;
        if (mode != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        x0Var.f2752c = z10;
        this.f2735b = x0Var;
        this.f2736c = x0Var;
        this.f2737d = x0Var;
        this.f2738e = x0Var;
        this.f2739f = x0Var;
        this.f2740g = x0Var;
    }

    public final void k(Context context, z0 z0Var) {
        String j10;
        boolean z10;
        boolean z11;
        this.f2742j = z0Var.h(2, this.f2742j);
        int h = z0Var.h(11, -1);
        this.f2743k = h;
        boolean z12 = false;
        if (h != -1) {
            this.f2742j = (this.f2742j & 2) | 0;
        }
        int i10 = 10;
        if (!z0Var.l(10) && !z0Var.l(12)) {
            if (z0Var.l(1)) {
                this.f2745m = false;
                int h10 = z0Var.h(1, 1);
                if (h10 != 1) {
                    if (h10 != 2) {
                        if (h10 == 3) {
                            this.f2744l = Typeface.MONOSPACE;
                            return;
                        }
                        return;
                    }
                    this.f2744l = Typeface.SERIF;
                    return;
                }
                this.f2744l = Typeface.SANS_SERIF;
                return;
            }
            return;
        }
        this.f2744l = null;
        if (z0Var.l(12)) {
            i10 = 12;
        }
        int i11 = this.f2743k;
        int i12 = this.f2742j;
        if (!context.isRestricted()) {
            try {
                Typeface g4 = z0Var.g(i10, this.f2742j, new a(i11, i12, new WeakReference(this.f2734a)));
                if (g4 != null) {
                    if (this.f2743k != -1) {
                        Typeface create = Typeface.create(g4, 0);
                        int i13 = this.f2743k;
                        if ((this.f2742j & 2) != 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        this.f2744l = e.a(create, i13, z11);
                    } else {
                        this.f2744l = g4;
                    }
                }
                if (this.f2744l == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                this.f2745m = z10;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f2744l == null && (j10 = z0Var.j(i10)) != null) {
            if (this.f2743k != -1) {
                Typeface create2 = Typeface.create(j10, 0);
                int i14 = this.f2743k;
                if ((this.f2742j & 2) != 0) {
                    z12 = true;
                }
                this.f2744l = e.a(create2, i14, z12);
                return;
            }
            this.f2744l = Typeface.create(j10, this.f2742j);
        }
    }

    /* compiled from: AppCompatTextHelper.java */
    /* loaded from: classes.dex */
    public class a extends f.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f2746a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f2747b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ WeakReference f2748c;

        public a(int i10, int i11, WeakReference weakReference) {
            this.f2746a = i10;
            this.f2747b = i11;
            this.f2748c = weakReference;
        }

        @Override // l0.f.e
        public final void d(@NonNull Typeface typeface) {
            boolean z10;
            int i10 = this.f2746a;
            if (i10 != -1) {
                if ((this.f2747b & 2) != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                typeface = e.a(typeface, i10, z10);
            }
            x xVar = x.this;
            if (xVar.f2745m) {
                xVar.f2744l = typeface;
                TextView textView = (TextView) this.f2748c.get();
                if (textView != null) {
                    WeakHashMap<View, v0.p0> weakHashMap = v0.e0.f32846a;
                    if (e0.g.b(textView)) {
                        textView.post(new y(textView, typeface, xVar.f2742j));
                    } else {
                        textView.setTypeface(typeface, xVar.f2742j);
                    }
                }
            }
        }

        @Override // l0.f.e
        public final void c(int i10) {
        }
    }
}
