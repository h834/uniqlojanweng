package com.google.android.material.button;

import ac.g;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import ed.h;
import ed.o;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import n0.a;
import v0.e0;
import v0.p0;
import xc.k;
import xc.p;
import z0.j;

/* loaded from: classes2.dex */
public class MaterialButton extends AppCompatButton implements Checkable, o {

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final kc.a f9091d;

    /* renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinkedHashSet<a> f9092e;

    /* renamed from: f, reason: collision with root package name */
    public b f9093f;

    /* renamed from: i, reason: collision with root package name */
    public PorterDuff.Mode f9094i;

    /* renamed from: p, reason: collision with root package name */
    public ColorStateList f9095p;

    /* renamed from: q, reason: collision with root package name */
    public Drawable f9096q;

    /* renamed from: r, reason: collision with root package name */
    public String f9097r;

    /* renamed from: s, reason: collision with root package name */
    public int f9098s;

    /* renamed from: t, reason: collision with root package name */
    public int f9099t;
    public int u;

    /* renamed from: v, reason: collision with root package name */
    public int f9100v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f9101w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f9102x;

    /* renamed from: y, reason: collision with root package name */
    public int f9103y;

    /* renamed from: z, reason: collision with root package name */
    public static final int[] f9090z = {R.attr.state_checkable};
    public static final int[] A = {R.attr.state_checked};

    /* loaded from: classes2.dex */
    public interface a {
        void a();
    }

    /* loaded from: classes2.dex */
    public interface b {
    }

    /* loaded from: classes2.dex */
    public static class c extends f1.a {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* renamed from: c, reason: collision with root package name */
        public boolean f9104c;

        /* loaded from: classes2.dex */
        public class a implements Parcelable.ClassLoaderCreator<c> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            @NonNull
            public final c createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new c(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            public final Object[] newArray(int i10) {
                return new c[i10];
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            public final Object createFromParcel(@NonNull Parcel parcel) {
                return new c(parcel, null);
            }
        }

        public c(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // f1.a, android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel parcel, int i10) {
            parcel.writeParcelable(this.f13459a, i10);
            parcel.writeInt(this.f9104c ? 1 : 0);
        }

        public c(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                c.class.getClassLoader();
            }
            this.f9104c = parcel.readInt() == 1;
        }
    }

    public MaterialButton(@NonNull Context context, AttributeSet attributeSet) {
        super(ld.a.a(context, attributeSet, com.uniqlo.sg.catalogue.R.attr.materialButtonStyle, 2132018409), attributeSet, com.uniqlo.sg.catalogue.R.attr.materialButtonStyle);
        this.f9092e = new LinkedHashSet<>();
        this.f9101w = false;
        this.f9102x = false;
        Context context2 = getContext();
        TypedArray d5 = k.d(context2, attributeSet, g.A, com.uniqlo.sg.catalogue.R.attr.materialButtonStyle, 2132018409, new int[0]);
        this.f9100v = d5.getDimensionPixelSize(12, 0);
        this.f9094i = p.c(d5.getInt(15, -1), PorterDuff.Mode.SRC_IN);
        this.f9095p = bd.c.a(getContext(), d5, 14);
        this.f9096q = bd.c.c(getContext(), d5, 10);
        this.f9103y = d5.getInteger(11, 1);
        this.f9098s = d5.getDimensionPixelSize(13, 0);
        kc.a aVar = new kc.a(this, new ed.k(ed.k.b(context2, attributeSet, com.uniqlo.sg.catalogue.R.attr.materialButtonStyle, 2132018409)));
        this.f9091d = aVar;
        aVar.f20820c = d5.getDimensionPixelOffset(1, 0);
        aVar.f20821d = d5.getDimensionPixelOffset(2, 0);
        aVar.f20822e = d5.getDimensionPixelOffset(3, 0);
        aVar.f20823f = d5.getDimensionPixelOffset(4, 0);
        if (d5.hasValue(8)) {
            int dimensionPixelSize = d5.getDimensionPixelSize(8, -1);
            aVar.f20824g = dimensionPixelSize;
            aVar.c(aVar.f20819b.e(dimensionPixelSize));
            aVar.f20832p = true;
        }
        aVar.h = d5.getDimensionPixelSize(20, 0);
        aVar.f20825i = p.c(d5.getInt(7, -1), PorterDuff.Mode.SRC_IN);
        aVar.f20826j = bd.c.a(getContext(), d5, 6);
        aVar.f20827k = bd.c.a(getContext(), d5, 19);
        aVar.f20828l = bd.c.a(getContext(), d5, 16);
        aVar.f20833q = d5.getBoolean(5, false);
        aVar.f20836t = d5.getDimensionPixelSize(9, 0);
        aVar.f20834r = d5.getBoolean(21, true);
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        int f10 = e0.e.f(this);
        int paddingTop = getPaddingTop();
        int e10 = e0.e.e(this);
        int paddingBottom = getPaddingBottom();
        if (d5.hasValue(0)) {
            aVar.f20831o = true;
            setSupportBackgroundTintList(aVar.f20826j);
            setSupportBackgroundTintMode(aVar.f20825i);
        } else {
            aVar.e();
        }
        e0.e.k(this, f10 + aVar.f20820c, paddingTop + aVar.f20822e, e10 + aVar.f20821d, paddingBottom + aVar.f20823f);
        d5.recycle();
        setCompoundDrawablePadding(this.f9100v);
        c(this.f9096q != null);
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        if (textAlignment != 1) {
            if (textAlignment != 6 && textAlignment != 3) {
                if (textAlignment != 4) {
                    return Layout.Alignment.ALIGN_NORMAL;
                }
                return Layout.Alignment.ALIGN_CENTER;
            }
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return getGravityTextAlignment();
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        if (gravity != 1) {
            if (gravity != 5 && gravity != 8388613) {
                return Layout.Alignment.ALIGN_NORMAL;
            }
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String charSequence = getText().toString();
        if (getTransformationMethod() != null) {
            charSequence = getTransformationMethod().getTransformation(charSequence, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(charSequence, 0, charSequence.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float f10 = 0.0f;
        for (int i10 = 0; i10 < lineCount; i10++) {
            f10 = Math.max(f10, getLayout().getLineWidth(i10));
        }
        return (int) Math.ceil(f10);
    }

    public final boolean a() {
        kc.a aVar = this.f9091d;
        if (aVar != null && !aVar.f20831o) {
            return true;
        }
        return false;
    }

    public final void b() {
        boolean z10;
        boolean z11;
        int i10 = this.f9103y;
        boolean z12 = false;
        if (i10 != 1 && i10 != 2) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            j.b.e(this, this.f9096q, null, null, null);
            return;
        }
        if (i10 != 3 && i10 != 4) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (z11) {
            j.b.e(this, null, null, this.f9096q, null);
            return;
        }
        if (i10 == 16 || i10 == 32) {
            z12 = true;
        }
        if (z12) {
            j.b.e(this, null, this.f9096q, null, null);
        }
    }

    public final void c(boolean z10) {
        boolean z11;
        boolean z12;
        boolean z13;
        Drawable drawable = this.f9096q;
        boolean z14 = true;
        if (drawable != null) {
            Drawable mutate = drawable.mutate();
            this.f9096q = mutate;
            a.b.h(mutate, this.f9095p);
            PorterDuff.Mode mode = this.f9094i;
            if (mode != null) {
                a.b.i(this.f9096q, mode);
            }
            int i10 = this.f9098s;
            if (i10 == 0) {
                i10 = this.f9096q.getIntrinsicWidth();
            }
            int i11 = this.f9098s;
            if (i11 == 0) {
                i11 = this.f9096q.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f9096q;
            int i12 = this.f9099t;
            int i13 = this.u;
            drawable2.setBounds(i12, i13, i10 + i12, i11 + i13);
            this.f9096q.setVisible(true, z10);
        }
        if (z10) {
            b();
            return;
        }
        Drawable[] a10 = j.b.a(this);
        Drawable drawable3 = a10[0];
        Drawable drawable4 = a10[1];
        Drawable drawable5 = a10[2];
        int i14 = this.f9103y;
        if (i14 != 1 && i14 != 2) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (!z11 || drawable3 == this.f9096q) {
            if (i14 != 3 && i14 != 4) {
                z12 = false;
            } else {
                z12 = true;
            }
            if (!z12 || drawable5 == this.f9096q) {
                if (i14 != 16 && i14 != 32) {
                    z13 = false;
                } else {
                    z13 = true;
                }
                if (!z13 || drawable4 == this.f9096q) {
                    z14 = false;
                }
            }
        }
        if (z14) {
            b();
        }
    }

    public final void d(int i10, int i11) {
        boolean z10;
        boolean z11;
        boolean z12;
        if (this.f9096q != null && getLayout() != null) {
            int i12 = this.f9103y;
            boolean z13 = true;
            if (i12 != 1 && i12 != 2) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10) {
                if (i12 != 3 && i12 != 4) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                if (!z12) {
                    if (i12 != 16 && i12 != 32) {
                        z13 = false;
                    }
                    if (z13) {
                        this.f9099t = 0;
                        if (i12 == 16) {
                            this.u = 0;
                            c(false);
                            return;
                        }
                        int i13 = this.f9098s;
                        if (i13 == 0) {
                            i13 = this.f9096q.getIntrinsicHeight();
                        }
                        int max = Math.max(0, (((((i11 - getTextHeight()) - getPaddingTop()) - i13) - this.f9100v) - getPaddingBottom()) / 2);
                        if (this.u != max) {
                            this.u = max;
                            c(false);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            this.u = 0;
            Layout.Alignment actualTextAlignment = getActualTextAlignment();
            int i14 = this.f9103y;
            if (i14 != 1 && i14 != 3 && ((i14 != 2 || actualTextAlignment != Layout.Alignment.ALIGN_NORMAL) && (i14 != 4 || actualTextAlignment != Layout.Alignment.ALIGN_OPPOSITE))) {
                int i15 = this.f9098s;
                if (i15 == 0) {
                    i15 = this.f9096q.getIntrinsicWidth();
                }
                int textLayoutWidth = i10 - getTextLayoutWidth();
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                int e10 = (((textLayoutWidth - e0.e.e(this)) - i15) - this.f9100v) - e0.e.f(this);
                if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
                    e10 /= 2;
                }
                if (e0.e.d(this) == 1) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (this.f9103y != 4) {
                    z13 = false;
                }
                if (z11 != z13) {
                    e10 = -e10;
                }
                if (this.f9099t != e10) {
                    this.f9099t = e10;
                    c(false);
                    return;
                }
                return;
            }
            this.f9099t = 0;
            c(false);
        }
    }

    @NonNull
    public String getA11yClassName() {
        boolean z10;
        Class cls;
        if (!TextUtils.isEmpty(this.f9097r)) {
            return this.f9097r;
        }
        kc.a aVar = this.f9091d;
        if (aVar != null && aVar.f20833q) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            cls = CompoundButton.class;
        } else {
            cls = Button.class;
        }
        return cls.getName();
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (a()) {
            return this.f9091d.f20824g;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f9096q;
    }

    public int getIconGravity() {
        return this.f9103y;
    }

    public int getIconPadding() {
        return this.f9100v;
    }

    public int getIconSize() {
        return this.f9098s;
    }

    public ColorStateList getIconTint() {
        return this.f9095p;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f9094i;
    }

    public int getInsetBottom() {
        return this.f9091d.f20823f;
    }

    public int getInsetTop() {
        return this.f9091d.f20822e;
    }

    public ColorStateList getRippleColor() {
        if (a()) {
            return this.f9091d.f20828l;
        }
        return null;
    }

    @NonNull
    public ed.k getShapeAppearanceModel() {
        if (a()) {
            return this.f9091d.f20819b;
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (a()) {
            return this.f9091d.f20827k;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (a()) {
            return this.f9091d.h;
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public ColorStateList getSupportBackgroundTintList() {
        if (a()) {
            return this.f9091d.f20826j;
        }
        return super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        if (a()) {
            return this.f9091d.f20825i;
        }
        return super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f9101w;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (a()) {
            h.d(this, this.f9091d.b(false));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        boolean z10;
        int[] onCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        kc.a aVar = this.f9091d;
        if (aVar != null && aVar.f20833q) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            View.mergeDrawableStates(onCreateDrawableState, f9090z);
        }
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, A);
        }
        return onCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z10;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        kc.a aVar = this.f9091d;
        if (aVar != null && aVar.f20833q) {
            z10 = true;
        } else {
            z10 = false;
        }
        accessibilityNodeInfo.setCheckable(z10);
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        c cVar = (c) parcelable;
        super.onRestoreInstanceState(cVar.f13459a);
        setChecked(cVar.f9104c);
    }

    @Override // android.widget.TextView, android.view.View
    @NonNull
    public final Parcelable onSaveInstanceState() {
        c cVar = new c(super.onSaveInstanceState());
        cVar.f9104c = this.f9101w;
        return cVar;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (this.f9091d.f20834r) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f9096q != null) {
            if (this.f9096q.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void setA11yClassName(String str) {
        this.f9097r = str;
    }

    @Override // android.view.View
    public void setBackground(@NonNull Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        if (a()) {
            kc.a aVar = this.f9091d;
            if (aVar.b(false) != null) {
                aVar.b(false).setTint(i10);
                return;
            }
            return;
        }
        super.setBackgroundColor(i10);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(@NonNull Drawable drawable) {
        if (a()) {
            if (drawable != getBackground()) {
                Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
                kc.a aVar = this.f9091d;
                aVar.f20831o = true;
                ColorStateList colorStateList = aVar.f20826j;
                MaterialButton materialButton = aVar.f20818a;
                materialButton.setSupportBackgroundTintList(colorStateList);
                materialButton.setSupportBackgroundTintMode(aVar.f20825i);
                super.setBackgroundDrawable(drawable);
                return;
            }
            getBackground().setState(drawable.getState());
            return;
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(int i10) {
        Drawable drawable;
        if (i10 != 0) {
            drawable = j.a.a(getContext(), i10);
        } else {
            drawable = null;
        }
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z10) {
        if (a()) {
            this.f9091d.f20833q = z10;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        boolean z11;
        kc.a aVar = this.f9091d;
        if (aVar != null && aVar.f20833q) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11 && isEnabled() && this.f9101w != z10) {
            this.f9101w = z10;
            refreshDrawableState();
            if (getParent() instanceof MaterialButtonToggleGroup) {
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) getParent();
                boolean z12 = this.f9101w;
                if (!materialButtonToggleGroup.f9111f) {
                    materialButtonToggleGroup.b(getId(), z12);
                }
            }
            if (this.f9102x) {
                return;
            }
            this.f9102x = true;
            Iterator<a> it = this.f9092e.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
            this.f9102x = false;
        }
    }

    public void setCornerRadius(int i10) {
        if (a()) {
            kc.a aVar = this.f9091d;
            if (!aVar.f20832p || aVar.f20824g != i10) {
                aVar.f20824g = i10;
                aVar.f20832p = true;
                aVar.c(aVar.f20819b.e(i10));
            }
        }
    }

    public void setCornerRadiusResource(int i10) {
        if (a()) {
            setCornerRadius(getResources().getDimensionPixelSize(i10));
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        if (a()) {
            this.f9091d.b(false).j(f10);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f9096q != drawable) {
            this.f9096q = drawable;
            c(true);
            d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i10) {
        if (this.f9103y != i10) {
            this.f9103y = i10;
            d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i10) {
        if (this.f9100v != i10) {
            this.f9100v = i10;
            setCompoundDrawablePadding(i10);
        }
    }

    public void setIconResource(int i10) {
        Drawable drawable;
        if (i10 != 0) {
            drawable = j.a.a(getContext(), i10);
        } else {
            drawable = null;
        }
        setIcon(drawable);
    }

    public void setIconSize(int i10) {
        if (i10 >= 0) {
            if (this.f9098s != i10) {
                this.f9098s = i10;
                c(true);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("iconSize cannot be less than 0");
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f9095p != colorStateList) {
            this.f9095p = colorStateList;
            c(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f9094i != mode) {
            this.f9094i = mode;
            c(false);
        }
    }

    public void setIconTintResource(int i10) {
        setIconTint(j0.a.getColorStateList(getContext(), i10));
    }

    public void setInsetBottom(int i10) {
        kc.a aVar = this.f9091d;
        aVar.d(aVar.f20822e, i10);
    }

    public void setInsetTop(int i10) {
        kc.a aVar = this.f9091d;
        aVar.d(i10, aVar.f20823f);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(b bVar) {
        this.f9093f = bVar;
    }

    @Override // android.view.View
    public void setPressed(boolean z10) {
        b bVar = this.f9093f;
        if (bVar != null) {
            MaterialButtonToggleGroup.this.invalidate();
        }
        super.setPressed(z10);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (a()) {
            kc.a aVar = this.f9091d;
            if (aVar.f20828l != colorStateList) {
                aVar.f20828l = colorStateList;
                MaterialButton materialButton = aVar.f20818a;
                if (materialButton.getBackground() instanceof RippleDrawable) {
                    ((RippleDrawable) materialButton.getBackground()).setColor(cd.a.c(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i10) {
        if (a()) {
            setRippleColor(j0.a.getColorStateList(getContext(), i10));
        }
    }

    @Override // ed.o
    public void setShapeAppearanceModel(@NonNull ed.k kVar) {
        if (a()) {
            this.f9091d.c(kVar);
            return;
        }
        throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
    }

    public void setShouldDrawSurfaceColorStroke(boolean z10) {
        if (a()) {
            kc.a aVar = this.f9091d;
            aVar.f20830n = z10;
            aVar.f();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (a()) {
            kc.a aVar = this.f9091d;
            if (aVar.f20827k != colorStateList) {
                aVar.f20827k = colorStateList;
                aVar.f();
            }
        }
    }

    public void setStrokeColorResource(int i10) {
        if (a()) {
            setStrokeColor(j0.a.getColorStateList(getContext(), i10));
        }
    }

    public void setStrokeWidth(int i10) {
        if (a()) {
            kc.a aVar = this.f9091d;
            if (aVar.h != i10) {
                aVar.h = i10;
                aVar.f();
            }
        }
    }

    public void setStrokeWidthResource(int i10) {
        if (a()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i10));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (a()) {
            kc.a aVar = this.f9091d;
            if (aVar.f20826j != colorStateList) {
                aVar.f20826j = colorStateList;
                if (aVar.b(false) != null) {
                    a.b.h(aVar.b(false), aVar.f20826j);
                    return;
                }
                return;
            }
            return;
        }
        super.setSupportBackgroundTintList(colorStateList);
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (a()) {
            kc.a aVar = this.f9091d;
            if (aVar.f20825i != mode) {
                aVar.f20825i = mode;
                if (aVar.b(false) != null && aVar.f20825i != null) {
                    a.b.i(aVar.b(false), aVar.f20825i);
                    return;
                }
                return;
            }
            return;
        }
        super.setSupportBackgroundTintMode(mode);
    }

    @Override // android.view.View
    public void setTextAlignment(int i10) {
        super.setTextAlignment(i10);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z10) {
        this.f9091d.f20834r = z10;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f9101w);
    }
}
