package com.google.android.material.textfield;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.d1;
import androidx.appcompat.widget.g0;
import androidx.appcompat.widget.i;
import androidx.appcompat.widget.z0;
import com.google.android.material.internal.CheckableImageButton;
import ed.g;
import ed.k;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;
import jd.f;
import jd.m;
import jd.n;
import jd.o;
import jd.q;
import jd.t;
import n0.a;
import t0.g;
import v0.e0;
import v0.p0;
import xc.p;
import y4.a0;
import yc.j;
import z0.j;

/* loaded from: classes2.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {
    public static final int[][] J0 = {new int[]{R.attr.state_pressed}, new int[0]};
    public boolean A;
    public int A0;
    public AppCompatTextView B;
    public boolean B0;
    public ColorStateList C;
    public final xc.b C0;
    public int D;
    public boolean D0;
    public y4.h E;
    public boolean E0;
    public y4.h F;
    public ValueAnimator F0;
    public ColorStateList G;
    public boolean G0;
    public ColorStateList H;
    public boolean H0;
    public ColorStateList I;
    public boolean I0;
    public ColorStateList J;
    public boolean K;
    public CharSequence L;
    public boolean M;
    public ed.g N;
    public ed.g O;
    public StateListDrawable P;
    public boolean Q;
    public ed.g R;
    public ed.g S;

    @NonNull
    public k T;
    public boolean U;
    public final int V;
    public int W;

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final FrameLayout f9552a;

    /* renamed from: a0, reason: collision with root package name */
    public int f9553a0;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final t f9554b;

    /* renamed from: b0, reason: collision with root package name */
    public int f9555b0;

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final com.google.android.material.textfield.a f9556c;

    /* renamed from: c0, reason: collision with root package name */
    public int f9557c0;

    /* renamed from: d, reason: collision with root package name */
    public EditText f9558d;

    /* renamed from: d0, reason: collision with root package name */
    public int f9559d0;

    /* renamed from: e, reason: collision with root package name */
    public CharSequence f9560e;
    public int e0;

    /* renamed from: f, reason: collision with root package name */
    public int f9561f;

    /* renamed from: f0, reason: collision with root package name */
    public int f9562f0;
    public final Rect g0;

    /* renamed from: h0, reason: collision with root package name */
    public final Rect f9563h0;

    /* renamed from: i, reason: collision with root package name */
    public int f9564i;

    /* renamed from: i0, reason: collision with root package name */
    public final RectF f9565i0;

    /* renamed from: j0, reason: collision with root package name */
    public Typeface f9566j0;

    /* renamed from: k0, reason: collision with root package name */
    public ColorDrawable f9567k0;

    /* renamed from: l0, reason: collision with root package name */
    public int f9568l0;

    /* renamed from: m0, reason: collision with root package name */
    public final LinkedHashSet<f> f9569m0;

    /* renamed from: n0, reason: collision with root package name */
    public ColorDrawable f9570n0;

    /* renamed from: o0, reason: collision with root package name */
    public int f9571o0;

    /* renamed from: p, reason: collision with root package name */
    public int f9572p;

    /* renamed from: p0, reason: collision with root package name */
    public Drawable f9573p0;

    /* renamed from: q, reason: collision with root package name */
    public int f9574q;

    /* renamed from: q0, reason: collision with root package name */
    public ColorStateList f9575q0;

    /* renamed from: r, reason: collision with root package name */
    public final n f9576r;

    /* renamed from: r0, reason: collision with root package name */
    public ColorStateList f9577r0;

    /* renamed from: s, reason: collision with root package name */
    public boolean f9578s;

    /* renamed from: s0, reason: collision with root package name */
    public int f9579s0;

    /* renamed from: t, reason: collision with root package name */
    public int f9580t;

    /* renamed from: t0, reason: collision with root package name */
    public int f9581t0;
    public boolean u;

    /* renamed from: u0, reason: collision with root package name */
    public int f9582u0;

    /* renamed from: v, reason: collision with root package name */
    @NonNull
    public e f9583v;

    /* renamed from: v0, reason: collision with root package name */
    public ColorStateList f9584v0;

    /* renamed from: w, reason: collision with root package name */
    public AppCompatTextView f9585w;

    /* renamed from: w0, reason: collision with root package name */
    public int f9586w0;

    /* renamed from: x, reason: collision with root package name */
    public int f9587x;

    /* renamed from: x0, reason: collision with root package name */
    public int f9588x0;

    /* renamed from: y, reason: collision with root package name */
    public int f9589y;

    /* renamed from: y0, reason: collision with root package name */
    public int f9590y0;

    /* renamed from: z, reason: collision with root package name */
    public CharSequence f9591z;

    /* renamed from: z0, reason: collision with root package name */
    public int f9592z0;

    /* loaded from: classes2.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            CheckableImageButton checkableImageButton = TextInputLayout.this.f9556c.f9605i;
            checkableImageButton.performClick();
            checkableImageButton.jumpDrawablesToCurrentState();
        }
    }

    /* loaded from: classes2.dex */
    public class c implements ValueAnimator.AnimatorUpdateListener {
        public c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            TextInputLayout.this.C0.p(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* loaded from: classes2.dex */
    public static class d extends v0.a {

        /* renamed from: d, reason: collision with root package name */
        public final TextInputLayout f9596d;

        public d(@NonNull TextInputLayout textInputLayout) {
            this.f9596d = textInputLayout;
        }

        @Override // v0.a
        public final void d(@NonNull w0.f fVar, @NonNull View view) {
            Editable editable;
            boolean z10;
            String str;
            View.AccessibilityDelegate accessibilityDelegate = this.f32828a;
            AccessibilityNodeInfo accessibilityNodeInfo = fVar.f33709a;
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            TextInputLayout textInputLayout = this.f9596d;
            EditText editText = textInputLayout.getEditText();
            if (editText != null) {
                editable = editText.getText();
            } else {
                editable = null;
            }
            CharSequence hint = textInputLayout.getHint();
            CharSequence error = textInputLayout.getError();
            CharSequence placeholderText = textInputLayout.getPlaceholderText();
            int counterMaxLength = textInputLayout.getCounterMaxLength();
            CharSequence counterOverflowDescription = textInputLayout.getCounterOverflowDescription();
            boolean z11 = !TextUtils.isEmpty(editable);
            boolean z12 = !TextUtils.isEmpty(hint);
            boolean z13 = !textInputLayout.B0;
            boolean z14 = !TextUtils.isEmpty(error);
            if (!z14 && TextUtils.isEmpty(counterOverflowDescription)) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z12) {
                str = hint.toString();
            } else {
                str = "";
            }
            t tVar = textInputLayout.f9554b;
            AppCompatTextView appCompatTextView = tVar.f17988b;
            if (appCompatTextView.getVisibility() == 0) {
                accessibilityNodeInfo.setLabelFor(appCompatTextView);
                accessibilityNodeInfo.setTraversalAfter(appCompatTextView);
            } else {
                accessibilityNodeInfo.setTraversalAfter(tVar.f17990d);
            }
            if (z11) {
                accessibilityNodeInfo.setText(editable);
            } else if (!TextUtils.isEmpty(str)) {
                accessibilityNodeInfo.setText(str);
                if (z13 && placeholderText != null) {
                    accessibilityNodeInfo.setText(str + ", " + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                accessibilityNodeInfo.setText(placeholderText);
            }
            if (!TextUtils.isEmpty(str)) {
                accessibilityNodeInfo.setHintText(str);
                accessibilityNodeInfo.setShowingHintText(true ^ z11);
            }
            if (editable == null || editable.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            accessibilityNodeInfo.setMaxTextLength(counterMaxLength);
            if (z10) {
                if (!z14) {
                    error = counterOverflowDescription;
                }
                accessibilityNodeInfo.setError(error);
            }
            AppCompatTextView appCompatTextView2 = textInputLayout.f9576r.f17964y;
            if (appCompatTextView2 != null) {
                accessibilityNodeInfo.setLabelFor(appCompatTextView2);
            }
            textInputLayout.f9556c.b().n(fVar);
        }

        @Override // v0.a
        public final void e(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            super.e(view, accessibilityEvent);
            this.f9596d.f9556c.b().o(accessibilityEvent);
        }
    }

    /* loaded from: classes2.dex */
    public interface e {
    }

    /* loaded from: classes2.dex */
    public interface f {
        void a(@NonNull TextInputLayout textInputLayout);
    }

    /* loaded from: classes2.dex */
    public interface g {
        void a();
    }

    /* loaded from: classes2.dex */
    public static class h extends f1.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* renamed from: c, reason: collision with root package name */
        public CharSequence f9597c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f9598d;

        /* loaded from: classes2.dex */
        public class a implements Parcelable.ClassLoaderCreator<h> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            @NonNull
            public final h createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            public final Object[] newArray(int i10) {
                return new h[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(@NonNull Parcel parcel) {
                return new h(parcel, null);
            }
        }

        public h(Parcelable parcelable) {
            super(parcelable);
        }

        @NonNull
        public final String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f9597c) + "}";
        }

        @Override // f1.a, android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel parcel, int i10) {
            parcel.writeParcelable(this.f13459a, i10);
            TextUtils.writeToParcel(this.f9597c, parcel, i10);
            parcel.writeInt(this.f9598d ? 1 : 0);
        }

        public h(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f9597c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f9598d = parcel.readInt() == 1;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v41, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v59 */
    public TextInputLayout(@NonNull Context context, AttributeSet attributeSet) {
        super(ld.a.a(context, attributeSet, com.uniqlo.sg.catalogue.R.attr.textInputStyle, 2132018223), attributeSet, com.uniqlo.sg.catalogue.R.attr.textInputStyle);
        ?? r42;
        this.f9561f = -1;
        this.f9564i = -1;
        this.f9572p = -1;
        this.f9574q = -1;
        this.f9576r = new n(this);
        this.f9583v = new a2.k(10);
        this.g0 = new Rect();
        this.f9563h0 = new Rect();
        this.f9565i0 = new RectF();
        this.f9569m0 = new LinkedHashSet<>();
        xc.b bVar = new xc.b(this);
        this.C0 = bVar;
        this.I0 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f9552a = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        LinearInterpolator linearInterpolator = ec.a.f12767a;
        bVar.W = linearInterpolator;
        bVar.i(false);
        bVar.V = linearInterpolator;
        bVar.i(false);
        bVar.l(8388659);
        int[] iArr = ac.g.T;
        xc.k.a(context2, attributeSet, com.uniqlo.sg.catalogue.R.attr.textInputStyle, 2132018223);
        xc.k.b(context2, attributeSet, iArr, com.uniqlo.sg.catalogue.R.attr.textInputStyle, 2132018223, 22, 20, 40, 45, 49);
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, com.uniqlo.sg.catalogue.R.attr.textInputStyle, 2132018223);
        z0 z0Var = new z0(context2, obtainStyledAttributes);
        t tVar = new t(this, z0Var);
        this.f9554b = tVar;
        this.K = z0Var.a(48, true);
        setHint(z0Var.k(4));
        this.E0 = z0Var.a(47, true);
        this.D0 = z0Var.a(42, true);
        if (z0Var.l(6)) {
            setMinEms(z0Var.h(6, -1));
        } else if (z0Var.l(3)) {
            setMinWidth(z0Var.d(3, -1));
        }
        if (z0Var.l(5)) {
            setMaxEms(z0Var.h(5, -1));
        } else if (z0Var.l(2)) {
            setMaxWidth(z0Var.d(2, -1));
        }
        this.T = new k(k.b(context2, attributeSet, com.uniqlo.sg.catalogue.R.attr.textInputStyle, 2132018223));
        this.V = context2.getResources().getDimensionPixelOffset(com.uniqlo.sg.catalogue.R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.f9553a0 = z0Var.c(9, 0);
        this.f9557c0 = z0Var.d(16, context2.getResources().getDimensionPixelSize(com.uniqlo.sg.catalogue.R.dimen.mtrl_textinput_box_stroke_width_default));
        this.f9559d0 = z0Var.d(17, context2.getResources().getDimensionPixelSize(com.uniqlo.sg.catalogue.R.dimen.mtrl_textinput_box_stroke_width_focused));
        this.f9555b0 = this.f9557c0;
        float dimension = obtainStyledAttributes.getDimension(13, -1.0f);
        float dimension2 = obtainStyledAttributes.getDimension(12, -1.0f);
        float dimension3 = obtainStyledAttributes.getDimension(10, -1.0f);
        float dimension4 = obtainStyledAttributes.getDimension(11, -1.0f);
        k kVar = this.T;
        kVar.getClass();
        k.a aVar = new k.a(kVar);
        if (dimension >= 0.0f) {
            aVar.e(dimension);
        }
        if (dimension2 >= 0.0f) {
            aVar.f(dimension2);
        }
        if (dimension3 >= 0.0f) {
            aVar.d(dimension3);
        }
        if (dimension4 >= 0.0f) {
            aVar.c(dimension4);
        }
        this.T = new k(aVar);
        ColorStateList b9 = bd.c.b(context2, z0Var, 7);
        if (b9 != null) {
            int defaultColor = b9.getDefaultColor();
            this.f9586w0 = defaultColor;
            this.f9562f0 = defaultColor;
            if (b9.isStateful()) {
                this.f9588x0 = b9.getColorForState(new int[]{-16842910}, -1);
                this.f9590y0 = b9.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.f9592z0 = b9.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.f9590y0 = this.f9586w0;
                ColorStateList colorStateList = j0.a.getColorStateList(context2, com.uniqlo.sg.catalogue.R.color.mtrl_filled_background_color);
                this.f9588x0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
                this.f9592z0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.f9562f0 = 0;
            this.f9586w0 = 0;
            this.f9588x0 = 0;
            this.f9590y0 = 0;
            this.f9592z0 = 0;
        }
        if (z0Var.l(1)) {
            ColorStateList b10 = z0Var.b(1);
            this.f9577r0 = b10;
            this.f9575q0 = b10;
        }
        ColorStateList b11 = bd.c.b(context2, z0Var, 14);
        this.f9582u0 = obtainStyledAttributes.getColor(14, 0);
        this.f9579s0 = j0.a.getColor(context2, com.uniqlo.sg.catalogue.R.color.mtrl_textinput_default_box_stroke_color);
        this.A0 = j0.a.getColor(context2, com.uniqlo.sg.catalogue.R.color.mtrl_textinput_disabled_color);
        this.f9581t0 = j0.a.getColor(context2, com.uniqlo.sg.catalogue.R.color.mtrl_textinput_hovered_box_stroke_color);
        if (b11 != null) {
            setBoxStrokeColorStateList(b11);
        }
        if (z0Var.l(15)) {
            setBoxStrokeErrorColor(bd.c.b(context2, z0Var, 15));
        }
        if (z0Var.i(49, -1) != -1) {
            r42 = 0;
            setHintTextAppearance(z0Var.i(49, 0));
        } else {
            r42 = 0;
        }
        this.I = z0Var.b(24);
        this.J = z0Var.b(25);
        int i10 = z0Var.i(40, r42);
        CharSequence k10 = z0Var.k(35);
        int h10 = z0Var.h(34, 1);
        boolean a10 = z0Var.a(36, r42);
        int i11 = z0Var.i(45, r42);
        boolean a11 = z0Var.a(44, r42);
        CharSequence k11 = z0Var.k(43);
        int i12 = z0Var.i(57, r42);
        CharSequence k12 = z0Var.k(56);
        boolean a12 = z0Var.a(18, r42);
        setCounterMaxLength(z0Var.h(19, -1));
        this.f9589y = z0Var.i(22, 0);
        this.f9587x = z0Var.i(20, 0);
        setBoxBackgroundMode(z0Var.h(8, 0));
        setErrorContentDescription(k10);
        setErrorAccessibilityLiveRegion(h10);
        setCounterOverflowTextAppearance(this.f9587x);
        setHelperTextTextAppearance(i11);
        setErrorTextAppearance(i10);
        setCounterTextAppearance(this.f9589y);
        setPlaceholderText(k12);
        setPlaceholderTextAppearance(i12);
        if (z0Var.l(41)) {
            setErrorTextColor(z0Var.b(41));
        }
        if (z0Var.l(46)) {
            setHelperTextColor(z0Var.b(46));
        }
        if (z0Var.l(50)) {
            setHintTextColor(z0Var.b(50));
        }
        if (z0Var.l(23)) {
            setCounterTextColor(z0Var.b(23));
        }
        if (z0Var.l(21)) {
            setCounterOverflowTextColor(z0Var.b(21));
        }
        if (z0Var.l(58)) {
            setPlaceholderTextColor(z0Var.b(58));
        }
        com.google.android.material.textfield.a aVar2 = new com.google.android.material.textfield.a(this, z0Var);
        this.f9556c = aVar2;
        boolean a13 = z0Var.a(0, true);
        z0Var.n();
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        e0.d.s(this, 2);
        e0.l.l(this, 1);
        frameLayout.addView(tVar);
        frameLayout.addView(aVar2);
        addView(frameLayout);
        setEnabled(a13);
        setHelperTextEnabled(a11);
        setErrorEnabled(a10);
        setCounterEnabled(a12);
        setHelperText(k11);
    }

    private Drawable getEditTextBoxBackground() {
        boolean z10;
        int i10;
        EditText editText = this.f9558d;
        if (editText instanceof AutoCompleteTextView) {
            if (editText.getInputType() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                int b9 = rc.a.b(this.f9558d, com.uniqlo.sg.catalogue.R.attr.colorControlHighlight);
                int i11 = this.W;
                int[][] iArr = J0;
                if (i11 == 2) {
                    Context context = getContext();
                    ed.g gVar = this.N;
                    TypedValue c10 = bd.b.c(com.uniqlo.sg.catalogue.R.attr.colorSurface, context, "TextInputLayout");
                    int i12 = c10.resourceId;
                    if (i12 != 0) {
                        i10 = j0.a.getColor(context, i12);
                    } else {
                        i10 = c10.data;
                    }
                    ed.g gVar2 = new ed.g(gVar.f12790a.f12808a);
                    int d5 = rc.a.d(0.1f, b9, i10);
                    gVar2.k(new ColorStateList(iArr, new int[]{d5, 0}));
                    gVar2.setTint(i10);
                    ColorStateList colorStateList = new ColorStateList(iArr, new int[]{d5, i10});
                    ed.g gVar3 = new ed.g(gVar.f12790a.f12808a);
                    gVar3.setTint(-1);
                    return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, gVar2, gVar3), gVar});
                }
                if (i11 == 1) {
                    ed.g gVar4 = this.N;
                    int i13 = this.f9562f0;
                    return new RippleDrawable(new ColorStateList(iArr, new int[]{rc.a.d(0.1f, b9, i13), i13}), gVar4, gVar4);
                }
                return null;
            }
        }
        return this.N;
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.P == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.P = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.P.addState(new int[0], f(false));
        }
        return this.P;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.O == null) {
            this.O = f(true);
        }
        return this.O;
    }

    public static void k(@NonNull ViewGroup viewGroup, boolean z10) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            childAt.setEnabled(z10);
            if (childAt instanceof ViewGroup) {
                k((ViewGroup) childAt, z10);
            }
        }
    }

    private void setEditText(EditText editText) {
        if (this.f9558d == null) {
            if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
                Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
            }
            this.f9558d = editText;
            int i10 = this.f9561f;
            if (i10 != -1) {
                setMinEms(i10);
            } else {
                setMinWidth(this.f9572p);
            }
            int i11 = this.f9564i;
            if (i11 != -1) {
                setMaxEms(i11);
            } else {
                setMaxWidth(this.f9574q);
            }
            this.Q = false;
            i();
            setTextInputAccessibilityDelegate(new d(this));
            Typeface typeface = this.f9558d.getTypeface();
            xc.b bVar = this.C0;
            boolean m4 = bVar.m(typeface);
            boolean o10 = bVar.o(typeface);
            if (m4 || o10) {
                bVar.i(false);
            }
            float textSize = this.f9558d.getTextSize();
            if (bVar.f35266l != textSize) {
                bVar.f35266l = textSize;
                bVar.i(false);
            }
            int i12 = Build.VERSION.SDK_INT;
            float letterSpacing = this.f9558d.getLetterSpacing();
            if (bVar.g0 != letterSpacing) {
                bVar.g0 = letterSpacing;
                bVar.i(false);
            }
            int gravity = this.f9558d.getGravity();
            bVar.l((gravity & (-113)) | 48);
            if (bVar.f35262j != gravity) {
                bVar.f35262j = gravity;
                bVar.i(false);
            }
            this.f9558d.addTextChangedListener(new a());
            if (this.f9575q0 == null) {
                this.f9575q0 = this.f9558d.getHintTextColors();
            }
            if (this.K) {
                if (TextUtils.isEmpty(this.L)) {
                    CharSequence hint = this.f9558d.getHint();
                    this.f9560e = hint;
                    setHint(hint);
                    this.f9558d.setHint((CharSequence) null);
                }
                this.M = true;
            }
            if (i12 >= 29) {
                p();
            }
            if (this.f9585w != null) {
                n(this.f9558d.getText());
            }
            r();
            this.f9576r.b();
            this.f9554b.bringToFront();
            com.google.android.material.textfield.a aVar = this.f9556c;
            aVar.bringToFront();
            Iterator<f> it = this.f9569m0.iterator();
            while (it.hasNext()) {
                it.next().a(this);
            }
            aVar.m();
            if (!isEnabled()) {
                editText.setEnabled(false);
            }
            u(false, true);
            return;
        }
        throw new IllegalArgumentException("We already have an EditText, can only have one");
    }

    private void setHintInternal(CharSequence charSequence) {
        if (!TextUtils.equals(charSequence, this.L)) {
            this.L = charSequence;
            xc.b bVar = this.C0;
            if (charSequence == null || !TextUtils.equals(bVar.G, charSequence)) {
                bVar.G = charSequence;
                bVar.H = null;
                Bitmap bitmap = bVar.K;
                if (bitmap != null) {
                    bitmap.recycle();
                    bVar.K = null;
                }
                bVar.i(false);
            }
            if (!this.B0) {
                j();
            }
        }
    }

    private void setPlaceholderTextEnabled(boolean z10) {
        if (this.A == z10) {
            return;
        }
        if (z10) {
            AppCompatTextView appCompatTextView = this.B;
            if (appCompatTextView != null) {
                this.f9552a.addView(appCompatTextView);
                this.B.setVisibility(0);
            }
        } else {
            AppCompatTextView appCompatTextView2 = this.B;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setVisibility(8);
            }
            this.B = null;
        }
        this.A = z10;
    }

    public final void a(float f10) {
        xc.b bVar = this.C0;
        if (bVar.f35249b == f10) {
            return;
        }
        if (this.F0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.F0 = valueAnimator;
            valueAnimator.setInterpolator(j.d(getContext(), com.uniqlo.sg.catalogue.R.attr.motionEasingEmphasizedInterpolator, ec.a.f12768b));
            this.F0.setDuration(j.c(getContext(), com.uniqlo.sg.catalogue.R.attr.motionDurationMedium4, 167));
            this.F0.addUpdateListener(new c());
        }
        this.F0.setFloatValues(bVar.f35249b, f10);
        this.F0.start();
    }

    @Override // android.view.ViewGroup
    public final void addView(@NonNull View view, int i10, @NonNull ViewGroup.LayoutParams layoutParams) {
        if (view instanceof EditText) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
            layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
            FrameLayout frameLayout = this.f9552a;
            frameLayout.addView(view, layoutParams2);
            frameLayout.setLayoutParams(layoutParams);
            t();
            setEditText((EditText) view);
            return;
        }
        super.addView(view, i10, layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        boolean z10;
        ed.g gVar;
        ColorStateList valueOf;
        boolean z11;
        ed.g gVar2 = this.N;
        if (gVar2 == null) {
            return;
        }
        k kVar = gVar2.f12790a.f12808a;
        k kVar2 = this.T;
        if (kVar != kVar2) {
            gVar2.setShapeAppearanceModel(kVar2);
        }
        boolean z12 = false;
        if (this.W == 2) {
            if (this.f9555b0 > -1 && this.e0 != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                z10 = true;
                if (z10) {
                    ed.g gVar3 = this.N;
                    float f10 = this.f9555b0;
                    int i10 = this.e0;
                    gVar3.f12790a.f12817k = f10;
                    gVar3.invalidateSelf();
                    ColorStateList valueOf2 = ColorStateList.valueOf(i10);
                    g.b bVar = gVar3.f12790a;
                    if (bVar.f12811d != valueOf2) {
                        bVar.f12811d = valueOf2;
                        gVar3.onStateChange(gVar3.getState());
                    }
                }
                int i11 = this.f9562f0;
                if (this.W == 1) {
                    i11 = m0.a.b(this.f9562f0, rc.a.a(getContext(), com.uniqlo.sg.catalogue.R.attr.colorSurface, 0));
                }
                this.f9562f0 = i11;
                this.N.k(ColorStateList.valueOf(i11));
                gVar = this.R;
                if (gVar != null && this.S != null) {
                    if (this.f9555b0 > -1 && this.e0 != 0) {
                        z12 = true;
                    }
                    if (z12) {
                        if (this.f9558d.isFocused()) {
                            valueOf = ColorStateList.valueOf(this.f9579s0);
                        } else {
                            valueOf = ColorStateList.valueOf(this.e0);
                        }
                        gVar.k(valueOf);
                        this.S.k(ColorStateList.valueOf(this.e0));
                    }
                    invalidate();
                }
                s();
            }
        }
        z10 = false;
        if (z10) {
        }
        int i112 = this.f9562f0;
        if (this.W == 1) {
        }
        this.f9562f0 = i112;
        this.N.k(ColorStateList.valueOf(i112));
        gVar = this.R;
        if (gVar != null) {
            if (this.f9555b0 > -1) {
                z12 = true;
            }
            if (z12) {
            }
            invalidate();
        }
        s();
    }

    public final int c() {
        float e10;
        if (!this.K) {
            return 0;
        }
        int i10 = this.W;
        xc.b bVar = this.C0;
        if (i10 != 0) {
            if (i10 != 2) {
                return 0;
            }
            e10 = bVar.e() / 2.0f;
        } else {
            e10 = bVar.e();
        }
        return (int) e10;
    }

    public final y4.h d() {
        y4.h hVar = new y4.h();
        hVar.f36630c = j.c(getContext(), com.uniqlo.sg.catalogue.R.attr.motionDurationShort2, 87);
        hVar.f36631d = j.d(getContext(), com.uniqlo.sg.catalogue.R.attr.motionEasingLinearInterpolator, ec.a.f12767a);
        return hVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideAutofillStructure(@NonNull ViewStructure viewStructure, int i10) {
        EditText editText = this.f9558d;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i10);
            return;
        }
        if (this.f9560e != null) {
            boolean z10 = this.M;
            this.M = false;
            CharSequence hint = editText.getHint();
            this.f9558d.setHint(this.f9560e);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i10);
                return;
            } finally {
                this.f9558d.setHint(hint);
                this.M = z10;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i10);
        onProvideAutofillVirtualStructure(viewStructure, i10);
        FrameLayout frameLayout = this.f9552a;
        viewStructure.setChildCount(frameLayout.getChildCount());
        for (int i11 = 0; i11 < frameLayout.getChildCount(); i11++) {
            View childAt = frameLayout.getChildAt(i11);
            ViewStructure newChild = viewStructure.newChild(i11);
            childAt.dispatchProvideAutofillStructure(newChild, i10);
            if (childAt == this.f9558d) {
                newChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(@NonNull SparseArray<Parcelable> sparseArray) {
        this.H0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.H0 = false;
    }

    @Override // android.view.View
    public final void draw(@NonNull Canvas canvas) {
        ed.g gVar;
        super.draw(canvas);
        boolean z10 = this.K;
        xc.b bVar = this.C0;
        if (z10) {
            bVar.d(canvas);
        }
        if (this.S != null && (gVar = this.R) != null) {
            gVar.draw(canvas);
            if (this.f9558d.isFocused()) {
                Rect bounds = this.S.getBounds();
                Rect bounds2 = this.R.getBounds();
                float f10 = bVar.f35249b;
                int centerX = bounds2.centerX();
                bounds.left = ec.a.b(f10, centerX, bounds2.left);
                bounds.right = ec.a.b(f10, centerX, bounds2.right);
                this.S.draw(canvas);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        boolean z10;
        if (this.G0) {
            return;
        }
        boolean z11 = true;
        this.G0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        xc.b bVar = this.C0;
        if (bVar != null) {
            z10 = bVar.r(drawableState) | false;
        } else {
            z10 = false;
        }
        if (this.f9558d != null) {
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            if (!e0.g.c(this) || !isEnabled()) {
                z11 = false;
            }
            u(z11, false);
        }
        r();
        x();
        if (z10) {
            invalidate();
        }
        this.G0 = false;
    }

    public final boolean e() {
        if (this.K && !TextUtils.isEmpty(this.L) && (this.N instanceof jd.f)) {
            return true;
        }
        return false;
    }

    public final ed.g f(boolean z10) {
        float f10;
        float dimensionPixelOffset;
        ColorStateList colorStateList;
        int i10;
        float dimensionPixelOffset2 = getResources().getDimensionPixelOffset(com.uniqlo.sg.catalogue.R.dimen.mtrl_shape_corner_size_small_component);
        if (z10) {
            f10 = dimensionPixelOffset2;
        } else {
            f10 = 0.0f;
        }
        EditText editText = this.f9558d;
        if (editText instanceof q) {
            dimensionPixelOffset = ((q) editText).getPopupElevation();
        } else {
            dimensionPixelOffset = getResources().getDimensionPixelOffset(com.uniqlo.sg.catalogue.R.dimen.m3_comp_outlined_autocomplete_menu_container_elevation);
        }
        int dimensionPixelOffset3 = getResources().getDimensionPixelOffset(com.uniqlo.sg.catalogue.R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        k.a aVar = new k.a();
        aVar.e(f10);
        aVar.f(f10);
        aVar.c(dimensionPixelOffset2);
        aVar.d(dimensionPixelOffset2);
        k kVar = new k(aVar);
        EditText editText2 = this.f9558d;
        if (editText2 instanceof q) {
            colorStateList = ((q) editText2).getDropDownBackgroundTintList();
        } else {
            colorStateList = null;
        }
        Context context = getContext();
        if (colorStateList == null) {
            Paint paint = ed.g.F;
            TypedValue c10 = bd.b.c(com.uniqlo.sg.catalogue.R.attr.colorSurface, context, ed.g.class.getSimpleName());
            int i11 = c10.resourceId;
            if (i11 != 0) {
                i10 = j0.a.getColor(context, i11);
            } else {
                i10 = c10.data;
            }
            colorStateList = ColorStateList.valueOf(i10);
        }
        ed.g gVar = new ed.g();
        gVar.i(context);
        gVar.k(colorStateList);
        gVar.j(dimensionPixelOffset);
        gVar.setShapeAppearanceModel(kVar);
        g.b bVar = gVar.f12790a;
        if (bVar.h == null) {
            bVar.h = new Rect();
        }
        gVar.f12790a.h.set(0, dimensionPixelOffset3, 0, dimensionPixelOffset3);
        gVar.invalidateSelf();
        return gVar;
    }

    public final int g(int i10, boolean z10) {
        int compoundPaddingLeft;
        if (!z10 && getPrefixText() != null) {
            compoundPaddingLeft = this.f9554b.a();
        } else if (z10 && getSuffixText() != null) {
            compoundPaddingLeft = this.f9556c.c();
        } else {
            compoundPaddingLeft = this.f9558d.getCompoundPaddingLeft();
        }
        return compoundPaddingLeft + i10;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f9558d;
        if (editText != null) {
            return c() + getPaddingTop() + editText.getBaseline();
        }
        return super.getBaseline();
    }

    @NonNull
    public ed.g getBoxBackground() {
        int i10 = this.W;
        if (i10 != 1 && i10 != 2) {
            throw new IllegalStateException();
        }
        return this.N;
    }

    public int getBoxBackgroundColor() {
        return this.f9562f0;
    }

    public int getBoxBackgroundMode() {
        return this.W;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.f9553a0;
    }

    public float getBoxCornerRadiusBottomEnd() {
        boolean b9 = p.b(this);
        RectF rectF = this.f9565i0;
        if (b9) {
            return this.T.h.a(rectF);
        }
        return this.T.f12836g.a(rectF);
    }

    public float getBoxCornerRadiusBottomStart() {
        boolean b9 = p.b(this);
        RectF rectF = this.f9565i0;
        if (b9) {
            return this.T.f12836g.a(rectF);
        }
        return this.T.h.a(rectF);
    }

    public float getBoxCornerRadiusTopEnd() {
        boolean b9 = p.b(this);
        RectF rectF = this.f9565i0;
        if (b9) {
            return this.T.f12834e.a(rectF);
        }
        return this.T.f12835f.a(rectF);
    }

    public float getBoxCornerRadiusTopStart() {
        boolean b9 = p.b(this);
        RectF rectF = this.f9565i0;
        if (b9) {
            return this.T.f12835f.a(rectF);
        }
        return this.T.f12834e.a(rectF);
    }

    public int getBoxStrokeColor() {
        return this.f9582u0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f9584v0;
    }

    public int getBoxStrokeWidth() {
        return this.f9557c0;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f9559d0;
    }

    public int getCounterMaxLength() {
        return this.f9580t;
    }

    public CharSequence getCounterOverflowDescription() {
        AppCompatTextView appCompatTextView;
        if (this.f9578s && this.u && (appCompatTextView = this.f9585w) != null) {
            return appCompatTextView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.H;
    }

    public ColorStateList getCounterTextColor() {
        return this.G;
    }

    public ColorStateList getCursorColor() {
        return this.I;
    }

    public ColorStateList getCursorErrorColor() {
        return this.J;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f9575q0;
    }

    public EditText getEditText() {
        return this.f9558d;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f9556c.f9605i.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.f9556c.f9605i.getDrawable();
    }

    public int getEndIconMinSize() {
        return this.f9556c.u;
    }

    public int getEndIconMode() {
        return this.f9556c.f9607q;
    }

    @NonNull
    public ImageView.ScaleType getEndIconScaleType() {
        return this.f9556c.f9611v;
    }

    @NonNull
    public CheckableImageButton getEndIconView() {
        return this.f9556c.f9605i;
    }

    public CharSequence getError() {
        n nVar = this.f9576r;
        if (nVar.f17957q) {
            return nVar.f17956p;
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.f9576r.f17960t;
    }

    public CharSequence getErrorContentDescription() {
        return this.f9576r.f17959s;
    }

    public int getErrorCurrentTextColors() {
        AppCompatTextView appCompatTextView = this.f9576r.f17958r;
        if (appCompatTextView != null) {
            return appCompatTextView.getCurrentTextColor();
        }
        return -1;
    }

    public Drawable getErrorIconDrawable() {
        return this.f9556c.f9601c.getDrawable();
    }

    public CharSequence getHelperText() {
        n nVar = this.f9576r;
        if (nVar.f17963x) {
            return nVar.f17962w;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        AppCompatTextView appCompatTextView = this.f9576r.f17964y;
        if (appCompatTextView != null) {
            return appCompatTextView.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.K) {
            return this.L;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.C0.e();
    }

    public final int getHintCurrentCollapsedTextColor() {
        xc.b bVar = this.C0;
        return bVar.f(bVar.f35272o);
    }

    public ColorStateList getHintTextColor() {
        return this.f9577r0;
    }

    @NonNull
    public e getLengthCounter() {
        return this.f9583v;
    }

    public int getMaxEms() {
        return this.f9564i;
    }

    public int getMaxWidth() {
        return this.f9574q;
    }

    public int getMinEms() {
        return this.f9561f;
    }

    public int getMinWidth() {
        return this.f9572p;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f9556c.f9605i.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f9556c.f9605i.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.A) {
            return this.f9591z;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.D;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.C;
    }

    public CharSequence getPrefixText() {
        return this.f9554b.f17989c;
    }

    public ColorStateList getPrefixTextColor() {
        return this.f9554b.f17988b.getTextColors();
    }

    @NonNull
    public TextView getPrefixTextView() {
        return this.f9554b.f17988b;
    }

    @NonNull
    public k getShapeAppearanceModel() {
        return this.T;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f9554b.f17990d.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.f9554b.f17990d.getDrawable();
    }

    public int getStartIconMinSize() {
        return this.f9554b.f17993i;
    }

    @NonNull
    public ImageView.ScaleType getStartIconScaleType() {
        return this.f9554b.f17994p;
    }

    public CharSequence getSuffixText() {
        return this.f9556c.f9613x;
    }

    public ColorStateList getSuffixTextColor() {
        return this.f9556c.f9614y.getTextColors();
    }

    @NonNull
    public TextView getSuffixTextView() {
        return this.f9556c.f9614y;
    }

    public Typeface getTypeface() {
        return this.f9566j0;
    }

    public final int h(int i10, boolean z10) {
        int compoundPaddingRight;
        if (!z10 && getSuffixText() != null) {
            compoundPaddingRight = this.f9556c.c();
        } else if (z10 && getPrefixText() != null) {
            compoundPaddingRight = this.f9554b.a();
        } else {
            compoundPaddingRight = this.f9558d.getCompoundPaddingRight();
        }
        return i10 - compoundPaddingRight;
    }

    public final void i() {
        boolean z10;
        int i10 = this.W;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    if (this.K && !(this.N instanceof jd.f)) {
                        k kVar = this.T;
                        int i11 = jd.f.H;
                        if (kVar == null) {
                            kVar = new k();
                        }
                        this.N = new f.b(new f.a(kVar, new RectF()));
                    } else {
                        this.N = new ed.g(this.T);
                    }
                    this.R = null;
                    this.S = null;
                } else {
                    throw new IllegalArgumentException(a0.f.k(new StringBuilder(), this.W, " is illegal; only @BoxBackgroundMode constants are supported."));
                }
            } else {
                this.N = new ed.g(this.T);
                this.R = new ed.g();
                this.S = new ed.g();
            }
        } else {
            this.N = null;
            this.R = null;
            this.S = null;
        }
        s();
        x();
        boolean z11 = false;
        if (this.W == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                this.f9553a0 = getResources().getDimensionPixelSize(com.uniqlo.sg.catalogue.R.dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (bd.c.d(getContext())) {
                this.f9553a0 = getResources().getDimensionPixelSize(com.uniqlo.sg.catalogue.R.dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
        if (this.f9558d != null && this.W == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                z11 = true;
            }
            if (z11) {
                EditText editText = this.f9558d;
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                e0.e.k(editText, e0.e.f(editText), getResources().getDimensionPixelSize(com.uniqlo.sg.catalogue.R.dimen.material_filled_edittext_font_2_0_padding_top), e0.e.e(this.f9558d), getResources().getDimensionPixelSize(com.uniqlo.sg.catalogue.R.dimen.material_filled_edittext_font_2_0_padding_bottom));
            } else if (bd.c.d(getContext())) {
                EditText editText2 = this.f9558d;
                WeakHashMap<View, p0> weakHashMap2 = e0.f32846a;
                e0.e.k(editText2, e0.e.f(editText2), getResources().getDimensionPixelSize(com.uniqlo.sg.catalogue.R.dimen.material_filled_edittext_font_1_3_padding_top), e0.e.e(this.f9558d), getResources().getDimensionPixelSize(com.uniqlo.sg.catalogue.R.dimen.material_filled_edittext_font_1_3_padding_bottom));
            }
        }
        if (this.W != 0) {
            t();
        }
        EditText editText3 = this.f9558d;
        if (editText3 instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText3;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i12 = this.W;
                if (i12 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i12 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    public final void j() {
        float f10;
        float f11;
        float f12;
        RectF rectF;
        float f13;
        int i10;
        int i11;
        if (!e()) {
            return;
        }
        int width = this.f9558d.getWidth();
        int gravity = this.f9558d.getGravity();
        xc.b bVar = this.C0;
        boolean b9 = bVar.b(bVar.G);
        bVar.I = b9;
        Rect rect = bVar.h;
        if (gravity != 17 && (gravity & 7) != 1) {
            if ((gravity & 8388613) != 8388613 && (gravity & 5) != 5) {
                if (b9) {
                    f10 = rect.right;
                    f11 = bVar.f35263j0;
                } else {
                    i11 = rect.left;
                    f12 = i11;
                }
            } else if (b9) {
                i11 = rect.left;
                f12 = i11;
            } else {
                f10 = rect.right;
                f11 = bVar.f35263j0;
            }
            float max = Math.max(f12, rect.left);
            rectF = this.f9565i0;
            rectF.left = max;
            rectF.top = rect.top;
            if (gravity == 17 && (gravity & 7) != 1) {
                if ((gravity & 8388613) != 8388613 && (gravity & 5) != 5) {
                    if (bVar.I) {
                        i10 = rect.right;
                        f13 = i10;
                    } else {
                        f13 = bVar.f35263j0 + max;
                    }
                } else if (bVar.I) {
                    f13 = bVar.f35263j0 + max;
                } else {
                    i10 = rect.right;
                    f13 = i10;
                }
            } else {
                f13 = (width / 2.0f) + (bVar.f35263j0 / 2.0f);
            }
            rectF.right = Math.min(f13, rect.right);
            rectF.bottom = bVar.e() + rect.top;
            if (rectF.width() <= 0.0f && rectF.height() > 0.0f) {
                float f14 = rectF.left;
                float f15 = this.V;
                rectF.left = f14 - f15;
                rectF.right += f15;
                rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.f9555b0);
                jd.f fVar = (jd.f) this.N;
                fVar.getClass();
                fVar.o(rectF.left, rectF.top, rectF.right, rectF.bottom);
                return;
            }
        }
        f10 = width / 2.0f;
        f11 = bVar.f35263j0 / 2.0f;
        f12 = f10 - f11;
        float max2 = Math.max(f12, rect.left);
        rectF = this.f9565i0;
        rectF.left = max2;
        rectF.top = rect.top;
        if (gravity == 17) {
        }
        f13 = (width / 2.0f) + (bVar.f35263j0 / 2.0f);
        rectF.right = Math.min(f13, rect.right);
        rectF.bottom = bVar.e() + rect.top;
        if (rectF.width() <= 0.0f) {
        }
    }

    public final void l(@NonNull TextView textView, int i10) {
        boolean z10 = true;
        try {
            textView.setTextAppearance(i10);
            if (textView.getTextColors().getDefaultColor() != -65281) {
                z10 = false;
            }
        } catch (Exception unused) {
        }
        if (z10) {
            textView.setTextAppearance(2132017787);
            textView.setTextColor(j0.a.getColor(getContext(), com.uniqlo.sg.catalogue.R.color.design_error));
        }
    }

    public final boolean m() {
        n nVar = this.f9576r;
        if (nVar.f17955o == 1 && nVar.f17958r != null && !TextUtils.isEmpty(nVar.f17956p)) {
            return true;
        }
        return false;
    }

    public final void n(Editable editable) {
        int i10;
        boolean z10;
        int i11;
        boolean z11;
        t0.a aVar;
        ((a2.k) this.f9583v).getClass();
        if (editable != null) {
            i10 = editable.length();
        } else {
            i10 = 0;
        }
        boolean z12 = this.u;
        int i12 = this.f9580t;
        String str = null;
        if (i12 == -1) {
            this.f9585w.setText(String.valueOf(i10));
            this.f9585w.setContentDescription(null);
            this.u = false;
        } else {
            if (i10 > i12) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.u = z10;
            Context context = getContext();
            AppCompatTextView appCompatTextView = this.f9585w;
            int i13 = this.f9580t;
            if (this.u) {
                i11 = com.uniqlo.sg.catalogue.R.string.character_counter_overflowed_content_description;
            } else {
                i11 = com.uniqlo.sg.catalogue.R.string.character_counter_content_description;
            }
            appCompatTextView.setContentDescription(context.getString(i11, Integer.valueOf(i10), Integer.valueOf(i13)));
            if (z12 != this.u) {
                o();
            }
            String str2 = t0.a.f31380d;
            Locale locale = Locale.getDefault();
            int i14 = t0.g.f31403a;
            if (g.a.a(locale) == 1) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                aVar = t0.a.f31383g;
            } else {
                aVar = t0.a.f31382f;
            }
            AppCompatTextView appCompatTextView2 = this.f9585w;
            String string = getContext().getString(com.uniqlo.sg.catalogue.R.string.character_counter_pattern, Integer.valueOf(i10), Integer.valueOf(this.f9580t));
            if (string == null) {
                aVar.getClass();
            } else {
                str = aVar.c(string, aVar.f31386c).toString();
            }
            appCompatTextView2.setText(str);
        }
        if (this.f9558d != null && z12 != this.u) {
            u(false, false);
            x();
            r();
        }
    }

    public final void o() {
        int i10;
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        AppCompatTextView appCompatTextView = this.f9585w;
        if (appCompatTextView != null) {
            if (this.u) {
                i10 = this.f9587x;
            } else {
                i10 = this.f9589y;
            }
            l(appCompatTextView, i10);
            if (!this.u && (colorStateList2 = this.G) != null) {
                this.f9585w.setTextColor(colorStateList2);
            }
            if (this.u && (colorStateList = this.H) != null) {
                this.f9585w.setTextColor(colorStateList);
            }
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.C0.h(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int max;
        com.google.android.material.textfield.a aVar = this.f9556c;
        aVar.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        boolean z10 = false;
        this.I0 = false;
        if (this.f9558d != null && this.f9558d.getMeasuredHeight() < (max = Math.max(aVar.getMeasuredHeight(), this.f9554b.getMeasuredHeight()))) {
            this.f9558d.setMinimumHeight(max);
            z10 = true;
        }
        boolean q10 = q();
        if (z10 || q10) {
            this.f9558d.post(new d1(this, 17));
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean z11;
        boolean z12;
        int compoundPaddingTop;
        boolean z13;
        int compoundPaddingBottom;
        boolean z14;
        super.onLayout(z10, i10, i11, i12, i13);
        EditText editText = this.f9558d;
        if (editText != null) {
            Rect rect = this.g0;
            xc.c.a(this, editText, rect);
            ed.g gVar = this.R;
            if (gVar != null) {
                int i14 = rect.bottom;
                gVar.setBounds(rect.left, i14 - this.f9557c0, rect.right, i14);
            }
            ed.g gVar2 = this.S;
            if (gVar2 != null) {
                int i15 = rect.bottom;
                gVar2.setBounds(rect.left, i15 - this.f9559d0, rect.right, i15);
            }
            if (this.K) {
                float textSize = this.f9558d.getTextSize();
                xc.b bVar = this.C0;
                if (bVar.f35266l != textSize) {
                    bVar.f35266l = textSize;
                    bVar.i(false);
                }
                int gravity = this.f9558d.getGravity();
                bVar.l((gravity & (-113)) | 48);
                if (bVar.f35262j != gravity) {
                    bVar.f35262j = gravity;
                    bVar.i(false);
                }
                if (this.f9558d != null) {
                    boolean b9 = p.b(this);
                    int i16 = rect.bottom;
                    Rect rect2 = this.f9563h0;
                    rect2.bottom = i16;
                    int i17 = this.W;
                    if (i17 != 1) {
                        if (i17 != 2) {
                            rect2.left = g(rect.left, b9);
                            rect2.top = getPaddingTop();
                            rect2.right = h(rect.right, b9);
                        } else {
                            rect2.left = this.f9558d.getPaddingLeft() + rect.left;
                            rect2.top = rect.top - c();
                            rect2.right = rect.right - this.f9558d.getPaddingRight();
                        }
                    } else {
                        rect2.left = g(rect.left, b9);
                        rect2.top = rect.top + this.f9553a0;
                        rect2.right = h(rect.right, b9);
                    }
                    int i18 = rect2.left;
                    int i19 = rect2.top;
                    int i20 = rect2.right;
                    int i21 = rect2.bottom;
                    Rect rect3 = bVar.h;
                    if (rect3.left == i18 && rect3.top == i19 && rect3.right == i20 && rect3.bottom == i21) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (!z11) {
                        rect3.set(i18, i19, i20, i21);
                        bVar.S = true;
                    }
                    if (this.f9558d != null) {
                        TextPaint textPaint = bVar.U;
                        textPaint.setTextSize(bVar.f35266l);
                        textPaint.setTypeface(bVar.f35285z);
                        textPaint.setLetterSpacing(bVar.g0);
                        float f10 = -textPaint.ascent();
                        rect2.left = this.f9558d.getCompoundPaddingLeft() + rect.left;
                        if (this.W == 1 && this.f9558d.getMinLines() <= 1) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            compoundPaddingTop = (int) (rect.centerY() - (f10 / 2.0f));
                        } else {
                            compoundPaddingTop = rect.top + this.f9558d.getCompoundPaddingTop();
                        }
                        rect2.top = compoundPaddingTop;
                        rect2.right = rect.right - this.f9558d.getCompoundPaddingRight();
                        if (this.W == 1 && this.f9558d.getMinLines() <= 1) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (z13) {
                            compoundPaddingBottom = (int) (rect2.top + f10);
                        } else {
                            compoundPaddingBottom = rect.bottom - this.f9558d.getCompoundPaddingBottom();
                        }
                        rect2.bottom = compoundPaddingBottom;
                        int i22 = rect2.left;
                        int i23 = rect2.top;
                        int i24 = rect2.right;
                        Rect rect4 = bVar.f35258g;
                        if (rect4.left == i22 && rect4.top == i23 && rect4.right == i24 && rect4.bottom == compoundPaddingBottom) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        if (!z14) {
                            rect4.set(i22, i23, i24, compoundPaddingBottom);
                            bVar.S = true;
                        }
                        bVar.i(false);
                        if (e() && !this.B0) {
                            j();
                            return;
                        }
                        return;
                    }
                    throw new IllegalStateException();
                }
                throw new IllegalStateException();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        EditText editText;
        super.onMeasure(i10, i11);
        boolean z10 = this.I0;
        com.google.android.material.textfield.a aVar = this.f9556c;
        if (!z10) {
            aVar.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.I0 = true;
        }
        if (this.B != null && (editText = this.f9558d) != null) {
            this.B.setGravity(editText.getGravity());
            this.B.setPadding(this.f9558d.getCompoundPaddingLeft(), this.f9558d.getCompoundPaddingTop(), this.f9558d.getCompoundPaddingRight(), this.f9558d.getCompoundPaddingBottom());
        }
        aVar.m();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.f13459a);
        setError(hVar.f9597c);
        if (hVar.f9598d) {
            post(new b());
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        boolean z10 = true;
        if (i10 != 1) {
            z10 = false;
        }
        if (z10 != this.U) {
            ed.c cVar = this.T.f12834e;
            RectF rectF = this.f9565i0;
            float a10 = cVar.a(rectF);
            float a11 = this.T.f12835f.a(rectF);
            float a12 = this.T.h.a(rectF);
            float a13 = this.T.f12836g.a(rectF);
            k kVar = this.T;
            ed.d dVar = kVar.f12830a;
            k.a aVar = new k.a();
            ed.d dVar2 = kVar.f12831b;
            aVar.f12841a = dVar2;
            float b9 = k.a.b(dVar2);
            if (b9 != -1.0f) {
                aVar.e(b9);
            }
            aVar.f12842b = dVar;
            float b10 = k.a.b(dVar);
            if (b10 != -1.0f) {
                aVar.f(b10);
            }
            ed.d dVar3 = kVar.f12832c;
            aVar.f12844d = dVar3;
            float b11 = k.a.b(dVar3);
            if (b11 != -1.0f) {
                aVar.c(b11);
            }
            ed.d dVar4 = kVar.f12833d;
            aVar.f12843c = dVar4;
            float b12 = k.a.b(dVar4);
            if (b12 != -1.0f) {
                aVar.d(b12);
            }
            aVar.e(a11);
            aVar.f(a10);
            aVar.c(a13);
            aVar.d(a12);
            k kVar2 = new k(aVar);
            this.U = z10;
            setShapeAppearanceModel(kVar2);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        boolean z10;
        h hVar = new h(super.onSaveInstanceState());
        if (m()) {
            hVar.f9597c = getError();
        }
        com.google.android.material.textfield.a aVar = this.f9556c;
        boolean z11 = true;
        if (aVar.f9607q != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10 || !aVar.f9605i.isChecked()) {
            z11 = false;
        }
        hVar.f9598d = z11;
        return hVar;
    }

    public final void p() {
        Drawable textCursorDrawable;
        Drawable textCursorDrawable2;
        boolean z10;
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.I;
        if (colorStateList2 == null) {
            Context context = getContext();
            TypedValue a10 = bd.b.a(context, com.uniqlo.sg.catalogue.R.attr.colorControlActivated);
            if (a10 != null) {
                int i10 = a10.resourceId;
                if (i10 != 0) {
                    colorStateList2 = j0.a.getColorStateList(context, i10);
                } else {
                    int i11 = a10.data;
                    if (i11 != 0) {
                        colorStateList2 = ColorStateList.valueOf(i11);
                    }
                }
            }
            colorStateList2 = null;
        }
        EditText editText = this.f9558d;
        if (editText != null) {
            textCursorDrawable = editText.getTextCursorDrawable();
            if (textCursorDrawable != null) {
                textCursorDrawable2 = this.f9558d.getTextCursorDrawable();
                Drawable mutate = textCursorDrawable2.mutate();
                if (!m() && (this.f9585w == null || !this.u)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10 && (colorStateList = this.J) != null) {
                    colorStateList2 = colorStateList;
                }
                a.b.h(mutate, colorStateList2);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0093, code lost:
    
        if (r3.d() != false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0097, code lost:
    
        if (r3.f9613x != null) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean q() {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        if (this.f9558d == null) {
            return false;
        }
        Drawable startIconDrawable = getStartIconDrawable();
        boolean z15 = true;
        t tVar = this.f9554b;
        if ((startIconDrawable != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) && tVar.getMeasuredWidth() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        CheckableImageButton checkableImageButton = null;
        if (z10) {
            int measuredWidth = tVar.getMeasuredWidth() - this.f9558d.getPaddingLeft();
            if (this.f9567k0 == null || this.f9568l0 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.f9567k0 = colorDrawable;
                this.f9568l0 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] a10 = j.b.a(this.f9558d);
            Drawable drawable = a10[0];
            ColorDrawable colorDrawable2 = this.f9567k0;
            if (drawable != colorDrawable2) {
                j.b.e(this.f9558d, colorDrawable2, a10[1], a10[2], a10[3]);
                z11 = true;
            }
            z11 = false;
        } else {
            if (this.f9567k0 != null) {
                Drawable[] a11 = j.b.a(this.f9558d);
                j.b.e(this.f9558d, null, a11[1], a11[2], a11[3]);
                this.f9567k0 = null;
                z11 = true;
            }
            z11 = false;
        }
        com.google.android.material.textfield.a aVar = this.f9556c;
        if (!aVar.e()) {
            if (aVar.f9607q != 0) {
                z14 = true;
            } else {
                z14 = false;
            }
            if (z14) {
            }
        }
        if (aVar.getMeasuredWidth() > 0) {
            z12 = true;
            if (!z12) {
                int measuredWidth2 = aVar.f9614y.getMeasuredWidth() - this.f9558d.getPaddingRight();
                if (aVar.e()) {
                    checkableImageButton = aVar.f9601c;
                } else {
                    if (aVar.f9607q != 0) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (z13 && aVar.d()) {
                        checkableImageButton = aVar.f9605i;
                    }
                }
                if (checkableImageButton != null) {
                    measuredWidth2 = v0.g.c((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()) + checkableImageButton.getMeasuredWidth() + measuredWidth2;
                }
                Drawable[] a12 = j.b.a(this.f9558d);
                ColorDrawable colorDrawable3 = this.f9570n0;
                if (colorDrawable3 != null && this.f9571o0 != measuredWidth2) {
                    this.f9571o0 = measuredWidth2;
                    colorDrawable3.setBounds(0, 0, measuredWidth2, 1);
                    j.b.e(this.f9558d, a12[0], a12[1], this.f9570n0, a12[3]);
                } else {
                    if (colorDrawable3 == null) {
                        ColorDrawable colorDrawable4 = new ColorDrawable();
                        this.f9570n0 = colorDrawable4;
                        this.f9571o0 = measuredWidth2;
                        colorDrawable4.setBounds(0, 0, measuredWidth2, 1);
                    }
                    Drawable drawable2 = a12[2];
                    ColorDrawable colorDrawable5 = this.f9570n0;
                    if (drawable2 != colorDrawable5) {
                        this.f9573p0 = drawable2;
                        j.b.e(this.f9558d, a12[0], a12[1], colorDrawable5, a12[3]);
                    } else {
                        z15 = z11;
                    }
                }
            } else if (this.f9570n0 != null) {
                Drawable[] a13 = j.b.a(this.f9558d);
                if (a13[2] == this.f9570n0) {
                    j.b.e(this.f9558d, a13[0], a13[1], this.f9573p0, a13[3]);
                } else {
                    z15 = z11;
                }
                this.f9570n0 = null;
            } else {
                return z11;
            }
            return z15;
        }
        z12 = false;
        if (!z12) {
        }
        return z15;
    }

    public final void r() {
        Drawable background;
        AppCompatTextView appCompatTextView;
        EditText editText = this.f9558d;
        if (editText == null || this.W != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        int[] iArr = g0.f2566a;
        Drawable mutate = background.mutate();
        if (m()) {
            mutate.setColorFilter(i.c(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.u && (appCompatTextView = this.f9585w) != null) {
            mutate.setColorFilter(i.c(appCompatTextView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            mutate.clearColorFilter();
            this.f9558d.refreshDrawableState();
        }
    }

    public final void s() {
        EditText editText = this.f9558d;
        if (editText != null && this.N != null) {
            if ((this.Q || editText.getBackground() == null) && this.W != 0) {
                Drawable editTextBoxBackground = getEditTextBoxBackground();
                EditText editText2 = this.f9558d;
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                e0.d.q(editText2, editTextBoxBackground);
                this.Q = true;
            }
        }
    }

    public void setBoxBackgroundColor(int i10) {
        if (this.f9562f0 != i10) {
            this.f9562f0 = i10;
            this.f9586w0 = i10;
            this.f9590y0 = i10;
            this.f9592z0 = i10;
            b();
        }
    }

    public void setBoxBackgroundColorResource(int i10) {
        setBoxBackgroundColor(j0.a.getColor(getContext(), i10));
    }

    public void setBoxBackgroundColorStateList(@NonNull ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f9586w0 = defaultColor;
        this.f9562f0 = defaultColor;
        this.f9588x0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f9590y0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.f9592z0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        b();
    }

    public void setBoxBackgroundMode(int i10) {
        if (i10 == this.W) {
            return;
        }
        this.W = i10;
        if (this.f9558d != null) {
            i();
        }
    }

    public void setBoxCollapsedPaddingTop(int i10) {
        this.f9553a0 = i10;
    }

    public void setBoxCornerFamily(int i10) {
        k kVar = this.T;
        kVar.getClass();
        k.a aVar = new k.a(kVar);
        ed.c cVar = this.T.f12834e;
        ed.d a10 = ed.h.a(i10);
        aVar.f12841a = a10;
        float b9 = k.a.b(a10);
        if (b9 != -1.0f) {
            aVar.e(b9);
        }
        aVar.f12845e = cVar;
        ed.c cVar2 = this.T.f12835f;
        ed.d a11 = ed.h.a(i10);
        aVar.f12842b = a11;
        float b10 = k.a.b(a11);
        if (b10 != -1.0f) {
            aVar.f(b10);
        }
        aVar.f12846f = cVar2;
        ed.c cVar3 = this.T.h;
        ed.d a12 = ed.h.a(i10);
        aVar.f12844d = a12;
        float b11 = k.a.b(a12);
        if (b11 != -1.0f) {
            aVar.c(b11);
        }
        aVar.h = cVar3;
        ed.c cVar4 = this.T.f12836g;
        ed.d a13 = ed.h.a(i10);
        aVar.f12843c = a13;
        float b12 = k.a.b(a13);
        if (b12 != -1.0f) {
            aVar.d(b12);
        }
        aVar.f12847g = cVar4;
        this.T = new k(aVar);
        b();
    }

    public void setBoxStrokeColor(int i10) {
        if (this.f9582u0 != i10) {
            this.f9582u0 = i10;
            x();
        }
    }

    public void setBoxStrokeColorStateList(@NonNull ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f9579s0 = colorStateList.getDefaultColor();
            this.A0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f9581t0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.f9582u0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.f9582u0 != colorStateList.getDefaultColor()) {
            this.f9582u0 = colorStateList.getDefaultColor();
        }
        x();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f9584v0 != colorStateList) {
            this.f9584v0 = colorStateList;
            x();
        }
    }

    public void setBoxStrokeWidth(int i10) {
        this.f9557c0 = i10;
        x();
    }

    public void setBoxStrokeWidthFocused(int i10) {
        this.f9559d0 = i10;
        x();
    }

    public void setBoxStrokeWidthFocusedResource(int i10) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i10));
    }

    public void setBoxStrokeWidthResource(int i10) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i10));
    }

    public void setCounterEnabled(boolean z10) {
        if (this.f9578s != z10) {
            Editable editable = null;
            n nVar = this.f9576r;
            if (z10) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null);
                this.f9585w = appCompatTextView;
                appCompatTextView.setId(com.uniqlo.sg.catalogue.R.id.textinput_counter);
                Typeface typeface = this.f9566j0;
                if (typeface != null) {
                    this.f9585w.setTypeface(typeface);
                }
                this.f9585w.setMaxLines(1);
                nVar.a(this.f9585w, 2);
                v0.g.h((ViewGroup.MarginLayoutParams) this.f9585w.getLayoutParams(), getResources().getDimensionPixelOffset(com.uniqlo.sg.catalogue.R.dimen.mtrl_textinput_counter_margin_start));
                o();
                if (this.f9585w != null) {
                    EditText editText = this.f9558d;
                    if (editText != null) {
                        editable = editText.getText();
                    }
                    n(editable);
                }
            } else {
                nVar.g(this.f9585w, 2);
                this.f9585w = null;
            }
            this.f9578s = z10;
        }
    }

    public void setCounterMaxLength(int i10) {
        Editable text;
        if (this.f9580t != i10) {
            if (i10 > 0) {
                this.f9580t = i10;
            } else {
                this.f9580t = -1;
            }
            if (this.f9578s && this.f9585w != null) {
                EditText editText = this.f9558d;
                if (editText == null) {
                    text = null;
                } else {
                    text = editText.getText();
                }
                n(text);
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i10) {
        if (this.f9587x != i10) {
            this.f9587x = i10;
            o();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.H != colorStateList) {
            this.H = colorStateList;
            o();
        }
    }

    public void setCounterTextAppearance(int i10) {
        if (this.f9589y != i10) {
            this.f9589y = i10;
            o();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.G != colorStateList) {
            this.G = colorStateList;
            o();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) {
        if (this.I != colorStateList) {
            this.I = colorStateList;
            p();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) {
        boolean z10;
        if (this.J != colorStateList) {
            this.J = colorStateList;
            if (!m() && (this.f9585w == null || !this.u)) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                p();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f9575q0 = colorStateList;
        this.f9577r0 = colorStateList;
        if (this.f9558d != null) {
            u(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        k(this, z10);
        super.setEnabled(z10);
    }

    public void setEndIconActivated(boolean z10) {
        this.f9556c.f9605i.setActivated(z10);
    }

    public void setEndIconCheckable(boolean z10) {
        this.f9556c.f9605i.setCheckable(z10);
    }

    public void setEndIconContentDescription(int i10) {
        com.google.android.material.textfield.a aVar = this.f9556c;
        CharSequence text = i10 != 0 ? aVar.getResources().getText(i10) : null;
        CheckableImageButton checkableImageButton = aVar.f9605i;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
    }

    public void setEndIconDrawable(int i10) {
        com.google.android.material.textfield.a aVar = this.f9556c;
        Drawable a10 = i10 != 0 ? j.a.a(aVar.getContext(), i10) : null;
        CheckableImageButton checkableImageButton = aVar.f9605i;
        checkableImageButton.setImageDrawable(a10);
        if (a10 != null) {
            ColorStateList colorStateList = aVar.f9609s;
            PorterDuff.Mode mode = aVar.f9610t;
            TextInputLayout textInputLayout = aVar.f9599a;
            m.a(textInputLayout, checkableImageButton, colorStateList, mode);
            m.c(textInputLayout, checkableImageButton, aVar.f9609s);
        }
    }

    public void setEndIconMinSize(int i10) {
        com.google.android.material.textfield.a aVar = this.f9556c;
        if (i10 >= 0) {
            if (i10 != aVar.u) {
                aVar.u = i10;
                CheckableImageButton checkableImageButton = aVar.f9605i;
                checkableImageButton.setMinimumWidth(i10);
                checkableImageButton.setMinimumHeight(i10);
                CheckableImageButton checkableImageButton2 = aVar.f9601c;
                checkableImageButton2.setMinimumWidth(i10);
                checkableImageButton2.setMinimumHeight(i10);
                return;
            }
            return;
        }
        aVar.getClass();
        throw new IllegalArgumentException("endIconSize cannot be less than 0");
    }

    public void setEndIconMode(int i10) {
        this.f9556c.g(i10);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        com.google.android.material.textfield.a aVar = this.f9556c;
        View.OnLongClickListener onLongClickListener = aVar.f9612w;
        CheckableImageButton checkableImageButton = aVar.f9605i;
        checkableImageButton.setOnClickListener(onClickListener);
        m.d(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        com.google.android.material.textfield.a aVar = this.f9556c;
        aVar.f9612w = onLongClickListener;
        CheckableImageButton checkableImageButton = aVar.f9605i;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        m.d(checkableImageButton, onLongClickListener);
    }

    public void setEndIconScaleType(@NonNull ImageView.ScaleType scaleType) {
        com.google.android.material.textfield.a aVar = this.f9556c;
        aVar.f9611v = scaleType;
        aVar.f9605i.setScaleType(scaleType);
        aVar.f9601c.setScaleType(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        com.google.android.material.textfield.a aVar = this.f9556c;
        if (aVar.f9609s != colorStateList) {
            aVar.f9609s = colorStateList;
            m.a(aVar.f9599a, aVar.f9605i, colorStateList, aVar.f9610t);
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        com.google.android.material.textfield.a aVar = this.f9556c;
        if (aVar.f9610t != mode) {
            aVar.f9610t = mode;
            m.a(aVar.f9599a, aVar.f9605i, aVar.f9609s, mode);
        }
    }

    public void setEndIconVisible(boolean z10) {
        this.f9556c.h(z10);
    }

    public void setError(CharSequence charSequence) {
        n nVar = this.f9576r;
        if (!nVar.f17957q) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (!TextUtils.isEmpty(charSequence)) {
            nVar.c();
            nVar.f17956p = charSequence;
            nVar.f17958r.setText(charSequence);
            int i10 = nVar.f17954n;
            if (i10 != 1) {
                nVar.f17955o = 1;
            }
            nVar.i(i10, nVar.f17955o, nVar.h(nVar.f17958r, charSequence));
            return;
        }
        nVar.f();
    }

    public void setErrorAccessibilityLiveRegion(int i10) {
        n nVar = this.f9576r;
        nVar.f17960t = i10;
        AppCompatTextView appCompatTextView = nVar.f17958r;
        if (appCompatTextView != null) {
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            e0.g.f(appCompatTextView, i10);
        }
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        n nVar = this.f9576r;
        nVar.f17959s = charSequence;
        AppCompatTextView appCompatTextView = nVar.f17958r;
        if (appCompatTextView != null) {
            appCompatTextView.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z10) {
        n nVar = this.f9576r;
        if (nVar.f17957q != z10) {
            nVar.c();
            TextInputLayout textInputLayout = nVar.h;
            if (z10) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(nVar.f17948g, null);
                nVar.f17958r = appCompatTextView;
                appCompatTextView.setId(com.uniqlo.sg.catalogue.R.id.textinput_error);
                nVar.f17958r.setTextAlignment(5);
                Typeface typeface = nVar.B;
                if (typeface != null) {
                    nVar.f17958r.setTypeface(typeface);
                }
                int i10 = nVar.u;
                nVar.u = i10;
                AppCompatTextView appCompatTextView2 = nVar.f17958r;
                if (appCompatTextView2 != null) {
                    textInputLayout.l(appCompatTextView2, i10);
                }
                ColorStateList colorStateList = nVar.f17961v;
                nVar.f17961v = colorStateList;
                AppCompatTextView appCompatTextView3 = nVar.f17958r;
                if (appCompatTextView3 != null && colorStateList != null) {
                    appCompatTextView3.setTextColor(colorStateList);
                }
                CharSequence charSequence = nVar.f17959s;
                nVar.f17959s = charSequence;
                AppCompatTextView appCompatTextView4 = nVar.f17958r;
                if (appCompatTextView4 != null) {
                    appCompatTextView4.setContentDescription(charSequence);
                }
                int i11 = nVar.f17960t;
                nVar.f17960t = i11;
                AppCompatTextView appCompatTextView5 = nVar.f17958r;
                if (appCompatTextView5 != null) {
                    WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                    e0.g.f(appCompatTextView5, i11);
                }
                nVar.f17958r.setVisibility(4);
                nVar.a(nVar.f17958r, 0);
            } else {
                nVar.f();
                nVar.g(nVar.f17958r, 0);
                nVar.f17958r = null;
                textInputLayout.r();
                textInputLayout.x();
            }
            nVar.f17957q = z10;
        }
    }

    public void setErrorIconDrawable(int i10) {
        com.google.android.material.textfield.a aVar = this.f9556c;
        aVar.i(i10 != 0 ? j.a.a(aVar.getContext(), i10) : null);
        m.c(aVar.f9599a, aVar.f9601c, aVar.f9602d);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        com.google.android.material.textfield.a aVar = this.f9556c;
        CheckableImageButton checkableImageButton = aVar.f9601c;
        View.OnLongClickListener onLongClickListener = aVar.f9604f;
        checkableImageButton.setOnClickListener(onClickListener);
        m.d(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        com.google.android.material.textfield.a aVar = this.f9556c;
        aVar.f9604f = onLongClickListener;
        CheckableImageButton checkableImageButton = aVar.f9601c;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        m.d(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        com.google.android.material.textfield.a aVar = this.f9556c;
        if (aVar.f9602d != colorStateList) {
            aVar.f9602d = colorStateList;
            m.a(aVar.f9599a, aVar.f9601c, colorStateList, aVar.f9603e);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        com.google.android.material.textfield.a aVar = this.f9556c;
        if (aVar.f9603e != mode) {
            aVar.f9603e = mode;
            m.a(aVar.f9599a, aVar.f9601c, aVar.f9602d, mode);
        }
    }

    public void setErrorTextAppearance(int i10) {
        n nVar = this.f9576r;
        nVar.u = i10;
        AppCompatTextView appCompatTextView = nVar.f17958r;
        if (appCompatTextView != null) {
            nVar.h.l(appCompatTextView, i10);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        n nVar = this.f9576r;
        nVar.f17961v = colorStateList;
        AppCompatTextView appCompatTextView = nVar.f17958r;
        if (appCompatTextView != null && colorStateList != null) {
            appCompatTextView.setTextColor(colorStateList);
        }
    }

    public void setExpandedHintEnabled(boolean z10) {
        if (this.D0 != z10) {
            this.D0 = z10;
            u(false, false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        n nVar = this.f9576r;
        if (isEmpty) {
            if (nVar.f17963x) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!nVar.f17963x) {
            setHelperTextEnabled(true);
        }
        nVar.c();
        nVar.f17962w = charSequence;
        nVar.f17964y.setText(charSequence);
        int i10 = nVar.f17954n;
        if (i10 != 2) {
            nVar.f17955o = 2;
        }
        nVar.i(i10, nVar.f17955o, nVar.h(nVar.f17964y, charSequence));
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        n nVar = this.f9576r;
        nVar.A = colorStateList;
        AppCompatTextView appCompatTextView = nVar.f17964y;
        if (appCompatTextView != null && colorStateList != null) {
            appCompatTextView.setTextColor(colorStateList);
        }
    }

    public void setHelperTextEnabled(boolean z10) {
        n nVar = this.f9576r;
        if (nVar.f17963x != z10) {
            nVar.c();
            if (z10) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(nVar.f17948g, null);
                nVar.f17964y = appCompatTextView;
                appCompatTextView.setId(com.uniqlo.sg.catalogue.R.id.textinput_helper_text);
                nVar.f17964y.setTextAlignment(5);
                Typeface typeface = nVar.B;
                if (typeface != null) {
                    nVar.f17964y.setTypeface(typeface);
                }
                nVar.f17964y.setVisibility(4);
                AppCompatTextView appCompatTextView2 = nVar.f17964y;
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                e0.g.f(appCompatTextView2, 1);
                int i10 = nVar.f17965z;
                nVar.f17965z = i10;
                AppCompatTextView appCompatTextView3 = nVar.f17964y;
                if (appCompatTextView3 != null) {
                    appCompatTextView3.setTextAppearance(i10);
                }
                ColorStateList colorStateList = nVar.A;
                nVar.A = colorStateList;
                AppCompatTextView appCompatTextView4 = nVar.f17964y;
                if (appCompatTextView4 != null && colorStateList != null) {
                    appCompatTextView4.setTextColor(colorStateList);
                }
                nVar.a(nVar.f17964y, 1);
                nVar.f17964y.setAccessibilityDelegate(new o(nVar));
            } else {
                nVar.c();
                int i11 = nVar.f17954n;
                if (i11 == 2) {
                    nVar.f17955o = 0;
                }
                nVar.i(i11, nVar.f17955o, nVar.h(nVar.f17964y, ""));
                nVar.g(nVar.f17964y, 1);
                nVar.f17964y = null;
                TextInputLayout textInputLayout = nVar.h;
                textInputLayout.r();
                textInputLayout.x();
            }
            nVar.f17963x = z10;
        }
    }

    public void setHelperTextTextAppearance(int i10) {
        n nVar = this.f9576r;
        nVar.f17965z = i10;
        AppCompatTextView appCompatTextView = nVar.f17964y;
        if (appCompatTextView != null) {
            appCompatTextView.setTextAppearance(i10);
        }
    }

    public void setHint(CharSequence charSequence) {
        if (this.K) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z10) {
        this.E0 = z10;
    }

    public void setHintEnabled(boolean z10) {
        if (z10 != this.K) {
            this.K = z10;
            if (!z10) {
                this.M = false;
                if (!TextUtils.isEmpty(this.L) && TextUtils.isEmpty(this.f9558d.getHint())) {
                    this.f9558d.setHint(this.L);
                }
                setHintInternal(null);
            } else {
                CharSequence hint = this.f9558d.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.L)) {
                        setHint(hint);
                    }
                    this.f9558d.setHint((CharSequence) null);
                }
                this.M = true;
            }
            if (this.f9558d != null) {
                t();
            }
        }
    }

    public void setHintTextAppearance(int i10) {
        xc.b bVar = this.C0;
        bVar.k(i10);
        this.f9577r0 = bVar.f35272o;
        if (this.f9558d != null) {
            u(false, false);
            t();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f9577r0 != colorStateList) {
            if (this.f9575q0 == null) {
                xc.b bVar = this.C0;
                if (bVar.f35272o != colorStateList) {
                    bVar.f35272o = colorStateList;
                    bVar.i(false);
                }
            }
            this.f9577r0 = colorStateList;
            if (this.f9558d != null) {
                u(false, false);
            }
        }
    }

    public void setLengthCounter(@NonNull e eVar) {
        this.f9583v = eVar;
    }

    public void setMaxEms(int i10) {
        this.f9564i = i10;
        EditText editText = this.f9558d;
        if (editText != null && i10 != -1) {
            editText.setMaxEms(i10);
        }
    }

    public void setMaxWidth(int i10) {
        this.f9574q = i10;
        EditText editText = this.f9558d;
        if (editText != null && i10 != -1) {
            editText.setMaxWidth(i10);
        }
    }

    public void setMaxWidthResource(int i10) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i10));
    }

    public void setMinEms(int i10) {
        this.f9561f = i10;
        EditText editText = this.f9558d;
        if (editText != null && i10 != -1) {
            editText.setMinEms(i10);
        }
    }

    public void setMinWidth(int i10) {
        this.f9572p = i10;
        EditText editText = this.f9558d;
        if (editText != null && i10 != -1) {
            editText.setMinWidth(i10);
        }
    }

    public void setMinWidthResource(int i10) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i10));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i10) {
        com.google.android.material.textfield.a aVar = this.f9556c;
        aVar.f9605i.setContentDescription(i10 != 0 ? aVar.getResources().getText(i10) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i10) {
        com.google.android.material.textfield.a aVar = this.f9556c;
        aVar.f9605i.setImageDrawable(i10 != 0 ? j.a.a(aVar.getContext(), i10) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z10) {
        com.google.android.material.textfield.a aVar = this.f9556c;
        if (z10 && aVar.f9607q != 1) {
            aVar.g(1);
        } else if (!z10) {
            aVar.g(0);
        } else {
            aVar.getClass();
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        com.google.android.material.textfield.a aVar = this.f9556c;
        aVar.f9609s = colorStateList;
        m.a(aVar.f9599a, aVar.f9605i, colorStateList, aVar.f9610t);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        com.google.android.material.textfield.a aVar = this.f9556c;
        aVar.f9610t = mode;
        m.a(aVar.f9599a, aVar.f9605i, aVar.f9609s, mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        Editable editable = null;
        if (this.B == null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null);
            this.B = appCompatTextView;
            appCompatTextView.setId(com.uniqlo.sg.catalogue.R.id.textinput_placeholder);
            AppCompatTextView appCompatTextView2 = this.B;
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            e0.d.s(appCompatTextView2, 2);
            y4.h d5 = d();
            this.E = d5;
            d5.f36629b = 67L;
            this.F = d();
            setPlaceholderTextAppearance(this.D);
            setPlaceholderTextColor(this.C);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.A) {
                setPlaceholderTextEnabled(true);
            }
            this.f9591z = charSequence;
        }
        EditText editText = this.f9558d;
        if (editText != null) {
            editable = editText.getText();
        }
        v(editable);
    }

    public void setPlaceholderTextAppearance(int i10) {
        this.D = i10;
        AppCompatTextView appCompatTextView = this.B;
        if (appCompatTextView != null) {
            appCompatTextView.setTextAppearance(i10);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.C != colorStateList) {
            this.C = colorStateList;
            AppCompatTextView appCompatTextView = this.B;
            if (appCompatTextView != null && colorStateList != null) {
                appCompatTextView.setTextColor(colorStateList);
            }
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        CharSequence charSequence2;
        t tVar = this.f9554b;
        tVar.getClass();
        if (TextUtils.isEmpty(charSequence)) {
            charSequence2 = null;
        } else {
            charSequence2 = charSequence;
        }
        tVar.f17989c = charSequence2;
        tVar.f17988b.setText(charSequence);
        tVar.e();
    }

    public void setPrefixTextAppearance(int i10) {
        this.f9554b.f17988b.setTextAppearance(i10);
    }

    public void setPrefixTextColor(@NonNull ColorStateList colorStateList) {
        this.f9554b.f17988b.setTextColor(colorStateList);
    }

    public void setShapeAppearanceModel(@NonNull k kVar) {
        ed.g gVar = this.N;
        if (gVar != null && gVar.f12790a.f12808a != kVar) {
            this.T = kVar;
            b();
        }
    }

    public void setStartIconCheckable(boolean z10) {
        this.f9554b.f17990d.setCheckable(z10);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f9554b.f17990d;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(int i10) {
        setStartIconDrawable(i10 != 0 ? j.a.a(getContext(), i10) : null);
    }

    public void setStartIconMinSize(int i10) {
        t tVar = this.f9554b;
        if (i10 >= 0) {
            if (i10 != tVar.f17993i) {
                tVar.f17993i = i10;
                CheckableImageButton checkableImageButton = tVar.f17990d;
                checkableImageButton.setMinimumWidth(i10);
                checkableImageButton.setMinimumHeight(i10);
                return;
            }
            return;
        }
        tVar.getClass();
        throw new IllegalArgumentException("startIconSize cannot be less than 0");
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        t tVar = this.f9554b;
        View.OnLongClickListener onLongClickListener = tVar.f17995q;
        CheckableImageButton checkableImageButton = tVar.f17990d;
        checkableImageButton.setOnClickListener(onClickListener);
        m.d(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        t tVar = this.f9554b;
        tVar.f17995q = onLongClickListener;
        CheckableImageButton checkableImageButton = tVar.f17990d;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        m.d(checkableImageButton, onLongClickListener);
    }

    public void setStartIconScaleType(@NonNull ImageView.ScaleType scaleType) {
        t tVar = this.f9554b;
        tVar.f17994p = scaleType;
        tVar.f17990d.setScaleType(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        t tVar = this.f9554b;
        if (tVar.f17991e != colorStateList) {
            tVar.f17991e = colorStateList;
            m.a(tVar.f17987a, tVar.f17990d, colorStateList, tVar.f17992f);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        t tVar = this.f9554b;
        if (tVar.f17992f != mode) {
            tVar.f17992f = mode;
            m.a(tVar.f17987a, tVar.f17990d, tVar.f17991e, mode);
        }
    }

    public void setStartIconVisible(boolean z10) {
        this.f9554b.c(z10);
    }

    public void setSuffixText(CharSequence charSequence) {
        CharSequence charSequence2;
        com.google.android.material.textfield.a aVar = this.f9556c;
        aVar.getClass();
        if (TextUtils.isEmpty(charSequence)) {
            charSequence2 = null;
        } else {
            charSequence2 = charSequence;
        }
        aVar.f9613x = charSequence2;
        aVar.f9614y.setText(charSequence);
        aVar.n();
    }

    public void setSuffixTextAppearance(int i10) {
        this.f9556c.f9614y.setTextAppearance(i10);
    }

    public void setSuffixTextColor(@NonNull ColorStateList colorStateList) {
        this.f9556c.f9614y.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(d dVar) {
        EditText editText = this.f9558d;
        if (editText != null) {
            e0.m(editText, dVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f9566j0) {
            this.f9566j0 = typeface;
            xc.b bVar = this.C0;
            boolean m4 = bVar.m(typeface);
            boolean o10 = bVar.o(typeface);
            if (m4 || o10) {
                bVar.i(false);
            }
            n nVar = this.f9576r;
            if (typeface != nVar.B) {
                nVar.B = typeface;
                AppCompatTextView appCompatTextView = nVar.f17958r;
                if (appCompatTextView != null) {
                    appCompatTextView.setTypeface(typeface);
                }
                AppCompatTextView appCompatTextView2 = nVar.f17964y;
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setTypeface(typeface);
                }
            }
            AppCompatTextView appCompatTextView3 = this.f9585w;
            if (appCompatTextView3 != null) {
                appCompatTextView3.setTypeface(typeface);
            }
        }
    }

    public final void t() {
        if (this.W != 1) {
            FrameLayout frameLayout = this.f9552a;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int c10 = c();
            if (c10 != layoutParams.topMargin) {
                layoutParams.topMargin = c10;
                frameLayout.requestLayout();
            }
        }
    }

    public final void u(boolean z10, boolean z11) {
        boolean z12;
        boolean z13;
        ColorStateList colorStateList;
        AppCompatTextView appCompatTextView;
        ColorStateList colorStateList2;
        int i10;
        boolean isEnabled = isEnabled();
        EditText editText = this.f9558d;
        if (editText != null && !TextUtils.isEmpty(editText.getText())) {
            z12 = true;
        } else {
            z12 = false;
        }
        EditText editText2 = this.f9558d;
        if (editText2 != null && editText2.hasFocus()) {
            z13 = true;
        } else {
            z13 = false;
        }
        ColorStateList colorStateList3 = this.f9575q0;
        xc.b bVar = this.C0;
        if (colorStateList3 != null) {
            bVar.j(colorStateList3);
        }
        Editable editable = null;
        if (!isEnabled) {
            ColorStateList colorStateList4 = this.f9575q0;
            if (colorStateList4 != null) {
                i10 = colorStateList4.getColorForState(new int[]{-16842910}, this.A0);
            } else {
                i10 = this.A0;
            }
            bVar.j(ColorStateList.valueOf(i10));
        } else if (m()) {
            AppCompatTextView appCompatTextView2 = this.f9576r.f17958r;
            if (appCompatTextView2 != null) {
                colorStateList2 = appCompatTextView2.getTextColors();
            } else {
                colorStateList2 = null;
            }
            bVar.j(colorStateList2);
        } else if (this.u && (appCompatTextView = this.f9585w) != null) {
            bVar.j(appCompatTextView.getTextColors());
        } else if (z13 && (colorStateList = this.f9577r0) != null && bVar.f35272o != colorStateList) {
            bVar.f35272o = colorStateList;
            bVar.i(false);
        }
        com.google.android.material.textfield.a aVar = this.f9556c;
        t tVar = this.f9554b;
        if (!z12 && this.D0 && (!isEnabled() || !z13)) {
            if (z11 || !this.B0) {
                ValueAnimator valueAnimator = this.F0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.F0.cancel();
                }
                if (z10 && this.E0) {
                    a(0.0f);
                } else {
                    bVar.p(0.0f);
                }
                if (e() && (!((jd.f) this.N).G.f17919v.isEmpty()) && e()) {
                    ((jd.f) this.N).o(0.0f, 0.0f, 0.0f, 0.0f);
                }
                this.B0 = true;
                AppCompatTextView appCompatTextView3 = this.B;
                if (appCompatTextView3 != null && this.A) {
                    appCompatTextView3.setText((CharSequence) null);
                    a0.a(this.f9552a, this.F);
                    this.B.setVisibility(4);
                }
                tVar.f17996r = true;
                tVar.e();
                aVar.f9615z = true;
                aVar.n();
                return;
            }
            return;
        }
        if (z11 || this.B0) {
            ValueAnimator valueAnimator2 = this.F0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.F0.cancel();
            }
            if (z10 && this.E0) {
                a(1.0f);
            } else {
                bVar.p(1.0f);
            }
            this.B0 = false;
            if (e()) {
                j();
            }
            EditText editText3 = this.f9558d;
            if (editText3 != null) {
                editable = editText3.getText();
            }
            v(editable);
            tVar.f17996r = false;
            tVar.e();
            aVar.f9615z = false;
            aVar.n();
        }
    }

    public final void v(Editable editable) {
        int i10;
        ((a2.k) this.f9583v).getClass();
        if (editable != null) {
            i10 = editable.length();
        } else {
            i10 = 0;
        }
        FrameLayout frameLayout = this.f9552a;
        if (i10 == 0 && !this.B0) {
            if (this.B != null && this.A && !TextUtils.isEmpty(this.f9591z)) {
                this.B.setText(this.f9591z);
                a0.a(frameLayout, this.E);
                this.B.setVisibility(0);
                this.B.bringToFront();
                announceForAccessibility(this.f9591z);
                return;
            }
            return;
        }
        AppCompatTextView appCompatTextView = this.B;
        if (appCompatTextView != null && this.A) {
            appCompatTextView.setText((CharSequence) null);
            a0.a(frameLayout, this.F);
            this.B.setVisibility(4);
        }
    }

    public final void w(boolean z10, boolean z11) {
        int defaultColor = this.f9584v0.getDefaultColor();
        int colorForState = this.f9584v0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f9584v0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z10) {
            this.e0 = colorForState2;
        } else if (z11) {
            this.e0 = colorForState;
        } else {
            this.e0 = defaultColor;
        }
    }

    public final void x() {
        boolean z10;
        AppCompatTextView appCompatTextView;
        EditText editText;
        EditText editText2;
        if (this.N != null && this.W != 0) {
            boolean z11 = false;
            if (!isFocused() && ((editText2 = this.f9558d) == null || !editText2.hasFocus())) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (isHovered() || ((editText = this.f9558d) != null && editText.isHovered())) {
                z11 = true;
            }
            if (!isEnabled()) {
                this.e0 = this.A0;
            } else if (m()) {
                if (this.f9584v0 != null) {
                    w(z10, z11);
                } else {
                    this.e0 = getErrorCurrentTextColors();
                }
            } else if (this.u && (appCompatTextView = this.f9585w) != null) {
                if (this.f9584v0 != null) {
                    w(z10, z11);
                } else {
                    this.e0 = appCompatTextView.getCurrentTextColor();
                }
            } else if (z10) {
                this.e0 = this.f9582u0;
            } else if (z11) {
                this.e0 = this.f9581t0;
            } else {
                this.e0 = this.f9579s0;
            }
            if (Build.VERSION.SDK_INT >= 29) {
                p();
            }
            com.google.android.material.textfield.a aVar = this.f9556c;
            aVar.l();
            CheckableImageButton checkableImageButton = aVar.f9601c;
            ColorStateList colorStateList = aVar.f9602d;
            TextInputLayout textInputLayout = aVar.f9599a;
            m.c(textInputLayout, checkableImageButton, colorStateList);
            ColorStateList colorStateList2 = aVar.f9609s;
            CheckableImageButton checkableImageButton2 = aVar.f9605i;
            m.c(textInputLayout, checkableImageButton2, colorStateList2);
            if (aVar.b() instanceof jd.k) {
                if (textInputLayout.m() && checkableImageButton2.getDrawable() != null) {
                    Drawable mutate = checkableImageButton2.getDrawable().mutate();
                    a.b.g(mutate, textInputLayout.getErrorCurrentTextColors());
                    checkableImageButton2.setImageDrawable(mutate);
                } else {
                    m.a(textInputLayout, checkableImageButton2, aVar.f9609s, aVar.f9610t);
                }
            }
            t tVar = this.f9554b;
            m.c(tVar.f17987a, tVar.f17990d, tVar.f17991e);
            if (this.W == 2) {
                int i10 = this.f9555b0;
                if (z10 && isEnabled()) {
                    this.f9555b0 = this.f9559d0;
                } else {
                    this.f9555b0 = this.f9557c0;
                }
                if (this.f9555b0 != i10 && e() && !this.B0) {
                    if (e()) {
                        ((jd.f) this.N).o(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    j();
                }
            }
            if (this.W == 1) {
                if (!isEnabled()) {
                    this.f9562f0 = this.f9588x0;
                } else if (z11 && !z10) {
                    this.f9562f0 = this.f9592z0;
                } else if (z10) {
                    this.f9562f0 = this.f9590y0;
                } else {
                    this.f9562f0 = this.f9586w0;
                }
            }
            b();
        }
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f9554b.b(drawable);
    }

    public void setHint(int i10) {
        setHint(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setStartIconContentDescription(int i10) {
        setStartIconContentDescription(i10 != 0 ? getResources().getText(i10) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f9556c.f9605i.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f9556c.f9605i.setImageDrawable(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f9556c.i(drawable);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f9556c.f9605i;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(Drawable drawable) {
        com.google.android.material.textfield.a aVar = this.f9556c;
        CheckableImageButton checkableImageButton = aVar.f9605i;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = aVar.f9609s;
            PorterDuff.Mode mode = aVar.f9610t;
            TextInputLayout textInputLayout = aVar.f9599a;
            m.a(textInputLayout, checkableImageButton, colorStateList, mode);
            m.c(textInputLayout, checkableImageButton, aVar.f9609s);
        }
    }

    /* loaded from: classes2.dex */
    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(@NonNull Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.u(!textInputLayout.H0, false);
            if (textInputLayout.f9578s) {
                textInputLayout.n(editable);
            }
            if (textInputLayout.A) {
                textInputLayout.v(editable);
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
