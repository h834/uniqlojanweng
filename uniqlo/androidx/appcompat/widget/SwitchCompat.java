package androidx.appcompat.widget;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.Property;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.emoji2.text.d;
import com.facebook.stetho.websocket.CloseCodes;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import n0.a;
import v0.e0;

/* loaded from: classes.dex */
public class SwitchCompat extends CompoundButton {

    /* renamed from: c0, reason: collision with root package name */
    public static final a f2434c0 = new a();

    /* renamed from: d0, reason: collision with root package name */
    public static final int[] f2435d0 = {R.attr.state_checked};
    public boolean A;
    public int B;
    public final int C;
    public float D;
    public float E;
    public final VelocityTracker F;
    public final int G;
    public float H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public boolean P;
    public final TextPaint Q;
    public ColorStateList R;
    public StaticLayout S;
    public StaticLayout T;
    public l.a U;
    public ObjectAnimator V;

    @NonNull
    public l W;

    /* renamed from: a, reason: collision with root package name */
    public Drawable f2436a;

    /* renamed from: a0, reason: collision with root package name */
    public c f2437a0;

    /* renamed from: b, reason: collision with root package name */
    public ColorStateList f2438b;

    /* renamed from: b0, reason: collision with root package name */
    public final Rect f2439b0;

    /* renamed from: c, reason: collision with root package name */
    public PorterDuff.Mode f2440c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f2441d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f2442e;

    /* renamed from: f, reason: collision with root package name */
    public Drawable f2443f;

    /* renamed from: i, reason: collision with root package name */
    public ColorStateList f2444i;

    /* renamed from: p, reason: collision with root package name */
    public PorterDuff.Mode f2445p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f2446q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f2447r;

    /* renamed from: s, reason: collision with root package name */
    public int f2448s;

    /* renamed from: t, reason: collision with root package name */
    public int f2449t;
    public int u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f2450v;

    /* renamed from: w, reason: collision with root package name */
    public CharSequence f2451w;

    /* renamed from: x, reason: collision with root package name */
    public CharSequence f2452x;

    /* renamed from: y, reason: collision with root package name */
    public CharSequence f2453y;

    /* renamed from: z, reason: collision with root package name */
    public CharSequence f2454z;

    /* loaded from: classes.dex */
    public class a extends Property<SwitchCompat, Float> {
        public a() {
            super(Float.class, "thumbPos");
        }

        @Override // android.util.Property
        public final Float get(SwitchCompat switchCompat) {
            return Float.valueOf(switchCompat.H);
        }

        @Override // android.util.Property
        public final void set(SwitchCompat switchCompat, Float f10) {
            switchCompat.setThumbPosition(f10.floatValue());
        }
    }

    /* loaded from: classes.dex */
    public static class b {
        public static void a(ObjectAnimator objectAnimator, boolean z10) {
            objectAnimator.setAutoCancel(z10);
        }
    }

    /* loaded from: classes.dex */
    public static class c extends d.e {

        /* renamed from: a, reason: collision with root package name */
        public final WeakReference f2455a;

        public c(SwitchCompat switchCompat) {
            this.f2455a = new WeakReference(switchCompat);
        }

        @Override // androidx.emoji2.text.d.e
        public final void a() {
            SwitchCompat switchCompat = (SwitchCompat) this.f2455a.get();
            if (switchCompat != null) {
                switchCompat.d();
            }
        }

        @Override // androidx.emoji2.text.d.e
        public final void b() {
            SwitchCompat switchCompat = (SwitchCompat) this.f2455a.get();
            if (switchCompat != null) {
                switchCompat.d();
            }
        }
    }

    public SwitchCompat(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.uniqlo.sg.catalogue.R.attr.switchStyle);
        Typeface typeface;
        Typeface create;
        int i10;
        int resourceId;
        this.f2438b = null;
        this.f2440c = null;
        this.f2441d = false;
        this.f2442e = false;
        this.f2444i = null;
        this.f2445p = null;
        this.f2446q = false;
        this.f2447r = false;
        this.F = VelocityTracker.obtain();
        this.P = true;
        this.f2439b0 = new Rect();
        u0.a(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.Q = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        int[] iArr = mp.t.W;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, com.uniqlo.sg.catalogue.R.attr.switchStyle, 0);
        z0 z0Var = new z0(context, obtainStyledAttributes);
        v0.e0.l(this, context, iArr, attributeSet, obtainStyledAttributes, com.uniqlo.sg.catalogue.R.attr.switchStyle);
        Drawable e10 = z0Var.e(2);
        this.f2436a = e10;
        if (e10 != null) {
            e10.setCallback(this);
        }
        Drawable e11 = z0Var.e(11);
        this.f2443f = e11;
        if (e11 != null) {
            e11.setCallback(this);
        }
        setTextOnInternal(z0Var.k(0));
        setTextOffInternal(z0Var.k(1));
        this.A = z0Var.a(3, true);
        this.f2448s = z0Var.d(8, 0);
        this.f2449t = z0Var.d(5, 0);
        this.u = z0Var.d(6, 0);
        this.f2450v = z0Var.a(4, false);
        ColorStateList b9 = z0Var.b(9);
        if (b9 != null) {
            this.f2438b = b9;
            this.f2441d = true;
        }
        PorterDuff.Mode c10 = g0.c(z0Var.h(10, -1), null);
        if (this.f2440c != c10) {
            this.f2440c = c10;
            this.f2442e = true;
        }
        if (this.f2441d || this.f2442e) {
            a();
        }
        ColorStateList b10 = z0Var.b(12);
        if (b10 != null) {
            this.f2444i = b10;
            this.f2446q = true;
        }
        PorterDuff.Mode c11 = g0.c(z0Var.h(13, -1), null);
        if (this.f2445p != c11) {
            this.f2445p = c11;
            this.f2447r = true;
        }
        if (this.f2446q || this.f2447r) {
            b();
        }
        int i11 = z0Var.i(7, 0);
        if (i11 != 0) {
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(i11, mp.t.X);
            ColorStateList colorStateList = (!obtainStyledAttributes2.hasValue(3) || (resourceId = obtainStyledAttributes2.getResourceId(3, 0)) == 0 || (colorStateList = j0.a.getColorStateList(context, resourceId)) == null) ? obtainStyledAttributes2.getColorStateList(3) : colorStateList;
            if (colorStateList != null) {
                this.R = colorStateList;
            } else {
                this.R = getTextColors();
            }
            int dimensionPixelSize = obtainStyledAttributes2.getDimensionPixelSize(0, 0);
            if (dimensionPixelSize != 0) {
                float f10 = dimensionPixelSize;
                if (f10 != textPaint.getTextSize()) {
                    textPaint.setTextSize(f10);
                    requestLayout();
                }
            }
            int i12 = obtainStyledAttributes2.getInt(1, -1);
            int i13 = obtainStyledAttributes2.getInt(2, -1);
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 != 3) {
                        typeface = null;
                    } else {
                        typeface = Typeface.MONOSPACE;
                    }
                } else {
                    typeface = Typeface.SERIF;
                }
            } else {
                typeface = Typeface.SANS_SERIF;
            }
            if (i13 > 0) {
                if (typeface == null) {
                    create = Typeface.defaultFromStyle(i13);
                } else {
                    create = Typeface.create(typeface, i13);
                }
                setSwitchTypeface(create);
                if (create != null) {
                    i10 = create.getStyle();
                } else {
                    i10 = 0;
                }
                int i14 = (~i10) & i13;
                textPaint.setFakeBoldText((i14 & 1) != 0);
                textPaint.setTextSkewX((i14 & 2) != 0 ? -0.25f : 0.0f);
            } else {
                textPaint.setFakeBoldText(false);
                textPaint.setTextSkewX(0.0f);
                setSwitchTypeface(typeface);
            }
            if (obtainStyledAttributes2.getBoolean(14, false)) {
                this.U = new l.a(getContext());
            } else {
                this.U = null;
            }
            setTextOnInternal(this.f2451w);
            setTextOffInternal(this.f2453y);
            obtainStyledAttributes2.recycle();
        }
        new x(this).f(attributeSet, com.uniqlo.sg.catalogue.R.attr.switchStyle);
        z0Var.n();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.C = viewConfiguration.getScaledTouchSlop();
        this.G = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().b(attributeSet, com.uniqlo.sg.catalogue.R.attr.switchStyle);
        refreshDrawableState();
        setChecked(isChecked());
    }

    @NonNull
    private l getEmojiTextViewHelper() {
        if (this.W == null) {
            this.W = new l(this);
        }
        return this.W;
    }

    private boolean getTargetCheckedState() {
        if (this.H > 0.5f) {
            return true;
        }
        return false;
    }

    private int getThumbOffset() {
        float f10;
        if (g1.a(this)) {
            f10 = 1.0f - this.H;
        } else {
            f10 = this.H;
        }
        return (int) ((f10 * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Rect rect;
        Drawable drawable = this.f2443f;
        if (drawable != null) {
            Rect rect2 = this.f2439b0;
            drawable.getPadding(rect2);
            Drawable drawable2 = this.f2436a;
            if (drawable2 != null) {
                rect = g0.b(drawable2);
            } else {
                rect = g0.f2568c;
            }
            return ((((this.I - this.K) - rect2.left) - rect2.right) - rect.left) - rect.right;
        }
        return 0;
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.f2453y = charSequence;
        l emojiTextViewHelper = getEmojiTextViewHelper();
        TransformationMethod e10 = emojiTextViewHelper.f2630b.f26965a.e(this.U);
        if (e10 != null) {
            charSequence = e10.getTransformation(charSequence, this);
        }
        this.f2454z = charSequence;
        this.T = null;
        if (this.A) {
            e();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.f2451w = charSequence;
        l emojiTextViewHelper = getEmojiTextViewHelper();
        TransformationMethod e10 = emojiTextViewHelper.f2630b.f26965a.e(this.U);
        if (e10 != null) {
            charSequence = e10.getTransformation(charSequence, this);
        }
        this.f2452x = charSequence;
        this.S = null;
        if (this.A) {
            e();
        }
    }

    public final void a() {
        Drawable drawable = this.f2436a;
        if (drawable != null) {
            if (this.f2441d || this.f2442e) {
                Drawable mutate = drawable.mutate();
                this.f2436a = mutate;
                if (this.f2441d) {
                    a.b.h(mutate, this.f2438b);
                }
                if (this.f2442e) {
                    a.b.i(this.f2436a, this.f2440c);
                }
                if (this.f2436a.isStateful()) {
                    this.f2436a.setState(getDrawableState());
                }
            }
        }
    }

    public final void b() {
        Drawable drawable = this.f2443f;
        if (drawable != null) {
            if (this.f2446q || this.f2447r) {
                Drawable mutate = drawable.mutate();
                this.f2443f = mutate;
                if (this.f2446q) {
                    a.b.h(mutate, this.f2444i);
                }
                if (this.f2447r) {
                    a.b.i(this.f2443f, this.f2445p);
                }
                if (this.f2443f.isStateful()) {
                    this.f2443f.setState(getDrawableState());
                }
            }
        }
    }

    public final StaticLayout c(CharSequence charSequence) {
        int i10;
        TextPaint textPaint = this.Q;
        if (charSequence != null) {
            i10 = (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint));
        } else {
            i10 = 0;
        }
        return new StaticLayout(charSequence, textPaint, i10, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    public final void d() {
        setTextOnInternal(this.f2451w);
        setTextOffInternal(this.f2453y);
        requestLayout();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Rect rect;
        int i10;
        int i11;
        int i12 = this.L;
        int i13 = this.M;
        int i14 = this.N;
        int i15 = this.O;
        int thumbOffset = getThumbOffset() + i12;
        Drawable drawable = this.f2436a;
        if (drawable != null) {
            rect = g0.b(drawable);
        } else {
            rect = g0.f2568c;
        }
        Drawable drawable2 = this.f2443f;
        Rect rect2 = this.f2439b0;
        if (drawable2 != null) {
            drawable2.getPadding(rect2);
            int i16 = rect2.left;
            thumbOffset += i16;
            if (rect != null) {
                int i17 = rect.left;
                if (i17 > i16) {
                    i12 += i17 - i16;
                }
                int i18 = rect.top;
                int i19 = rect2.top;
                if (i18 > i19) {
                    i10 = (i18 - i19) + i13;
                } else {
                    i10 = i13;
                }
                int i20 = rect.right;
                int i21 = rect2.right;
                if (i20 > i21) {
                    i14 -= i20 - i21;
                }
                int i22 = rect.bottom;
                int i23 = rect2.bottom;
                if (i22 > i23) {
                    i11 = i15 - (i22 - i23);
                    this.f2443f.setBounds(i12, i10, i14, i11);
                }
            } else {
                i10 = i13;
            }
            i11 = i15;
            this.f2443f.setBounds(i12, i10, i14, i11);
        }
        Drawable drawable3 = this.f2436a;
        if (drawable3 != null) {
            drawable3.getPadding(rect2);
            int i24 = thumbOffset - rect2.left;
            int i25 = thumbOffset + this.K + rect2.right;
            this.f2436a.setBounds(i24, i13, i25, i15);
            Drawable background = getBackground();
            if (background != null) {
                a.b.f(background, i24, i13, i25, i15);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableHotspotChanged(float f10, float f11) {
        super.drawableHotspotChanged(f10, f11);
        Drawable drawable = this.f2436a;
        if (drawable != null) {
            a.b.e(drawable, f10, f11);
        }
        Drawable drawable2 = this.f2443f;
        if (drawable2 != null) {
            a.b.e(drawable2, f10, f11);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f2436a;
        boolean z10 = false;
        if (drawable != null && drawable.isStateful()) {
            z10 = false | drawable.setState(drawableState);
        }
        Drawable drawable2 = this.f2443f;
        if (drawable2 != null && drawable2.isStateful()) {
            z10 |= drawable2.setState(drawableState);
        }
        if (z10) {
            invalidate();
        }
    }

    public final void e() {
        boolean z10;
        if (this.f2437a0 == null && this.W.f2630b.f26965a.b()) {
            if (androidx.emoji2.text.d.f3251j != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                androidx.emoji2.text.d a10 = androidx.emoji2.text.d.a();
                int b9 = a10.b();
                if (b9 == 3 || b9 == 0) {
                    c cVar = new c(this);
                    this.f2437a0 = cVar;
                    a10.g(cVar);
                }
            }
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!g1.a(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.I;
        if (!TextUtils.isEmpty(getText())) {
            return compoundPaddingLeft + this.u;
        }
        return compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (g1.a(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.I;
        if (!TextUtils.isEmpty(getText())) {
            return compoundPaddingRight + this.u;
        }
        return compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return z0.j.a(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.A;
    }

    public boolean getSplitTrack() {
        return this.f2450v;
    }

    public int getSwitchMinWidth() {
        return this.f2449t;
    }

    public int getSwitchPadding() {
        return this.u;
    }

    public CharSequence getTextOff() {
        return this.f2453y;
    }

    public CharSequence getTextOn() {
        return this.f2451w;
    }

    public Drawable getThumbDrawable() {
        return this.f2436a;
    }

    public final float getThumbPosition() {
        return this.H;
    }

    public int getThumbTextPadding() {
        return this.f2448s;
    }

    public ColorStateList getThumbTintList() {
        return this.f2438b;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f2440c;
    }

    public Drawable getTrackDrawable() {
        return this.f2443f;
    }

    public ColorStateList getTrackTintList() {
        return this.f2444i;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f2445p;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f2436a;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f2443f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.V;
        if (objectAnimator != null && objectAnimator.isStarted()) {
            this.V.end();
            this.V = null;
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f2435d0);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        StaticLayout staticLayout;
        int width;
        super.onDraw(canvas);
        Drawable drawable = this.f2443f;
        Rect rect = this.f2439b0;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i10 = this.M;
        int i11 = this.O;
        int i12 = i10 + rect.top;
        int i13 = i11 - rect.bottom;
        Drawable drawable2 = this.f2436a;
        if (drawable != null) {
            if (this.f2450v && drawable2 != null) {
                Rect b9 = g0.b(drawable2);
                drawable2.copyBounds(rect);
                rect.left += b9.left;
                rect.right -= b9.right;
                int save = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(save);
            } else {
                drawable.draw(canvas);
            }
        }
        int save2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        if (getTargetCheckedState()) {
            staticLayout = this.S;
        } else {
            staticLayout = this.T;
        }
        if (staticLayout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.R;
            TextPaint textPaint = this.Q;
            if (colorStateList != null) {
                textPaint.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            textPaint.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (staticLayout.getWidth() / 2), ((i12 + i13) / 2) - (staticLayout.getHeight() / 2));
            staticLayout.draw(canvas);
        }
        canvas.restoreToCount(save2);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            if (isChecked()) {
                charSequence = this.f2451w;
            } else {
                charSequence = this.f2453y;
            }
            if (!TextUtils.isEmpty(charSequence)) {
                CharSequence text = accessibilityNodeInfo.getText();
                if (TextUtils.isEmpty(text)) {
                    accessibilityNodeInfo.setText(charSequence);
                    return;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(text);
                sb2.append(' ');
                sb2.append(charSequence);
                accessibilityNodeInfo.setText(sb2);
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14;
        int width;
        int i15;
        int i16;
        int i17;
        super.onLayout(z10, i10, i11, i12, i13);
        int i18 = 0;
        if (this.f2436a != null) {
            Drawable drawable = this.f2443f;
            Rect rect = this.f2439b0;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect b9 = g0.b(this.f2436a);
            i14 = Math.max(0, b9.left - rect.left);
            i18 = Math.max(0, b9.right - rect.right);
        } else {
            i14 = 0;
        }
        if (g1.a(this)) {
            i15 = getPaddingLeft() + i14;
            width = ((this.I + i15) - i14) - i18;
        } else {
            width = (getWidth() - getPaddingRight()) - i18;
            i15 = (width - this.I) + i14 + i18;
        }
        int gravity = getGravity() & 112;
        if (gravity != 16) {
            if (gravity != 80) {
                i17 = getPaddingTop();
                i16 = this.J + i17;
            } else {
                i16 = getHeight() - getPaddingBottom();
                i17 = i16 - this.J;
            }
        } else {
            int height = ((getHeight() + getPaddingTop()) - getPaddingBottom()) / 2;
            int i19 = this.J;
            int i20 = height - (i19 / 2);
            i16 = i19 + i20;
            i17 = i20;
        }
        this.L = i15;
        this.M = i17;
        this.O = i16;
        this.N = width;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        if (this.A) {
            if (this.S == null) {
                this.S = c(this.f2452x);
            }
            if (this.T == null) {
                this.T = c(this.f2454z);
            }
        }
        Drawable drawable = this.f2436a;
        int i16 = 0;
        Rect rect = this.f2439b0;
        if (drawable != null) {
            drawable.getPadding(rect);
            i12 = (this.f2436a.getIntrinsicWidth() - rect.left) - rect.right;
            i13 = this.f2436a.getIntrinsicHeight();
        } else {
            i12 = 0;
            i13 = 0;
        }
        if (this.A) {
            i14 = (this.f2448s * 2) + Math.max(this.S.getWidth(), this.T.getWidth());
        } else {
            i14 = 0;
        }
        this.K = Math.max(i14, i12);
        Drawable drawable2 = this.f2443f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            i16 = this.f2443f.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int i17 = rect.left;
        int i18 = rect.right;
        Drawable drawable3 = this.f2436a;
        if (drawable3 != null) {
            Rect b9 = g0.b(drawable3);
            i17 = Math.max(i17, b9.left);
            i18 = Math.max(i18, b9.right);
        }
        if (this.P) {
            i15 = Math.max(this.f2449t, (this.K * 2) + i17 + i18);
        } else {
            i15 = this.f2449t;
        }
        int max = Math.max(i16, i13);
        this.I = i15;
        this.J = max;
        super.onMeasure(i10, i11);
        if (getMeasuredHeight() < max) {
            setMeasuredDimension(getMeasuredWidthAndState(), max);
        }
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        CharSequence charSequence;
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        if (isChecked()) {
            charSequence = this.f2451w;
        } else {
            charSequence = this.f2453y;
        }
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0016, code lost:
    
        if (r1 != 3) goto L84;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        boolean z11;
        float f10;
        VelocityTracker velocityTracker = this.F;
        velocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int i10 = this.C;
        boolean z12 = false;
        if (actionMasked != 0) {
            float f11 = 0.0f;
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int i11 = this.B;
                    if (i11 != 1) {
                        if (i11 == 2) {
                            float x10 = motionEvent.getX();
                            int thumbScrollRange = getThumbScrollRange();
                            float f12 = x10 - this.D;
                            if (thumbScrollRange != 0) {
                                f10 = f12 / thumbScrollRange;
                            } else if (f12 > 0.0f) {
                                f10 = 1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (g1.a(this)) {
                                f10 = -f10;
                            }
                            float f13 = this.H;
                            float f14 = f10 + f13;
                            if (f14 >= 0.0f) {
                                if (f14 > 1.0f) {
                                    f11 = 1.0f;
                                } else {
                                    f11 = f14;
                                }
                            }
                            if (f11 != f13) {
                                this.D = x10;
                                setThumbPosition(f11);
                            }
                            return true;
                        }
                    } else {
                        float x11 = motionEvent.getX();
                        float y10 = motionEvent.getY();
                        if (Math.abs(x11 - this.D) > i10 || Math.abs(y10 - this.E) > i10) {
                            this.B = 2;
                            getParent().requestDisallowInterceptTouchEvent(true);
                            this.D = x11;
                            this.E = y10;
                            return true;
                        }
                    }
                }
            }
            if (this.B == 2) {
                this.B = 0;
                if (motionEvent.getAction() == 1 && isEnabled()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean isChecked = isChecked();
                if (z10) {
                    velocityTracker.computeCurrentVelocity(CloseCodes.NORMAL_CLOSURE);
                    float xVelocity = velocityTracker.getXVelocity();
                    if (Math.abs(xVelocity) > this.G) {
                        if (!g1.a(this) ? xVelocity > 0.0f : xVelocity < 0.0f) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                    } else {
                        z11 = getTargetCheckedState();
                    }
                } else {
                    z11 = isChecked;
                }
                if (z11 != isChecked) {
                    playSoundEffect(0);
                }
                setChecked(z11);
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(3);
                super.onTouchEvent(obtain);
                obtain.recycle();
                super.onTouchEvent(motionEvent);
                return true;
            }
            this.B = 0;
            velocityTracker.clear();
        } else {
            float x12 = motionEvent.getX();
            float y11 = motionEvent.getY();
            if (isEnabled()) {
                if (this.f2436a != null) {
                    int thumbOffset = getThumbOffset();
                    Drawable drawable = this.f2436a;
                    Rect rect = this.f2439b0;
                    drawable.getPadding(rect);
                    int i12 = this.M - i10;
                    int i13 = (this.L + thumbOffset) - i10;
                    int i14 = this.K + i13 + rect.left + rect.right + i10;
                    int i15 = this.O + i10;
                    if (x12 > i13 && x12 < i14 && y11 > i12 && y11 < i15) {
                        z12 = true;
                    }
                }
                if (z12) {
                    this.B = 1;
                    this.D = x12;
                    this.E = y11;
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().c(z10);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        super.setChecked(z10);
        boolean isChecked = isChecked();
        if (isChecked) {
            if (Build.VERSION.SDK_INT >= 30) {
                Object obj = this.f2451w;
                if (obj == null) {
                    obj = getResources().getString(com.uniqlo.sg.catalogue.R.string.abc_capital_on);
                }
                WeakHashMap<View, v0.p0> weakHashMap = v0.e0.f32846a;
                new v0.c0().e(this, obj);
            }
        } else if (Build.VERSION.SDK_INT >= 30) {
            Object obj2 = this.f2453y;
            if (obj2 == null) {
                obj2 = getResources().getString(com.uniqlo.sg.catalogue.R.string.abc_capital_off);
            }
            WeakHashMap<View, v0.p0> weakHashMap2 = v0.e0.f32846a;
            new v0.c0().e(this, obj2);
        }
        float f10 = 1.0f;
        if (getWindowToken() != null) {
            WeakHashMap<View, v0.p0> weakHashMap3 = v0.e0.f32846a;
            if (e0.g.c(this)) {
                if (!isChecked) {
                    f10 = 0.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f2434c0, f10);
                this.V = ofFloat;
                ofFloat.setDuration(250L);
                b.a(this.V, true);
                this.V.start();
                return;
            }
        }
        ObjectAnimator objectAnimator = this.V;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        if (!isChecked) {
            f10 = 0.0f;
        }
        setThumbPosition(f10);
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().d(z10);
        setTextOnInternal(this.f2451w);
        setTextOffInternal(this.f2453y);
        requestLayout();
    }

    public final void setEnforceSwitchWidth(boolean z10) {
        this.P = z10;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(@NonNull InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setShowText(boolean z10) {
        if (this.A != z10) {
            this.A = z10;
            requestLayout();
            if (z10) {
                e();
            }
        }
    }

    public void setSplitTrack(boolean z10) {
        this.f2450v = z10;
        invalidate();
    }

    public void setSwitchMinWidth(int i10) {
        this.f2449t = i10;
        requestLayout();
    }

    public void setSwitchPadding(int i10) {
        this.u = i10;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        TextPaint textPaint = this.Q;
        if ((textPaint.getTypeface() != null && !textPaint.getTypeface().equals(typeface)) || (textPaint.getTypeface() == null && typeface != null)) {
            textPaint.setTypeface(typeface);
            requestLayout();
            invalidate();
        }
    }

    public void setTextOff(CharSequence charSequence) {
        setTextOffInternal(charSequence);
        requestLayout();
        if (!isChecked() && Build.VERSION.SDK_INT >= 30) {
            Object obj = this.f2453y;
            if (obj == null) {
                obj = getResources().getString(com.uniqlo.sg.catalogue.R.string.abc_capital_off);
            }
            WeakHashMap<View, v0.p0> weakHashMap = v0.e0.f32846a;
            new v0.c0().e(this, obj);
        }
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (isChecked() && Build.VERSION.SDK_INT >= 30) {
            Object obj = this.f2451w;
            if (obj == null) {
                obj = getResources().getString(com.uniqlo.sg.catalogue.R.string.abc_capital_on);
            }
            WeakHashMap<View, v0.p0> weakHashMap = v0.e0.f32846a;
            new v0.c0().e(this, obj);
        }
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f2436a;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f2436a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f10) {
        this.H = f10;
        invalidate();
    }

    public void setThumbResource(int i10) {
        setThumbDrawable(j.a.a(getContext(), i10));
    }

    public void setThumbTextPadding(int i10) {
        this.f2448s = i10;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f2438b = colorStateList;
        this.f2441d = true;
        a();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f2440c = mode;
        this.f2442e = true;
        a();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f2443f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f2443f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i10) {
        setTrackDrawable(j.a.a(getContext(), i10));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f2444i = colorStateList;
        this.f2446q = true;
        b();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f2445p = mode;
        this.f2447r = true;
        b();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.f2436a && drawable != this.f2443f) {
            return false;
        }
        return true;
    }
}
