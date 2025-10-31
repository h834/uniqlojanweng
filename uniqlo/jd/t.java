package jd;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.z0;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.uniqlo.sg.catalogue.R;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;

/* compiled from: StartCompoundLayout.java */
/* loaded from: classes2.dex */
public final class t extends LinearLayout {

    /* renamed from: a, reason: collision with root package name */
    public final TextInputLayout f17987a;

    /* renamed from: b, reason: collision with root package name */
    public final AppCompatTextView f17988b;

    /* renamed from: c, reason: collision with root package name */
    public CharSequence f17989c;

    /* renamed from: d, reason: collision with root package name */
    public final CheckableImageButton f17990d;

    /* renamed from: e, reason: collision with root package name */
    public ColorStateList f17991e;

    /* renamed from: f, reason: collision with root package name */
    public PorterDuff.Mode f17992f;

    /* renamed from: i, reason: collision with root package name */
    public int f17993i;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public ImageView.ScaleType f17994p;

    /* renamed from: q, reason: collision with root package name */
    public View.OnLongClickListener f17995q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f17996r;

    public t(TextInputLayout textInputLayout, z0 z0Var) {
        super(textInputLayout.getContext());
        CharSequence k10;
        this.f17987a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_start_icon, (ViewGroup) this, false);
        this.f17990d = checkableImageButton;
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null);
        this.f17988b = appCompatTextView;
        if (bd.c.d(getContext())) {
            v0.g.g((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        View.OnLongClickListener onLongClickListener = this.f17995q;
        checkableImageButton.setOnClickListener(null);
        m.d(checkableImageButton, onLongClickListener);
        this.f17995q = null;
        checkableImageButton.setOnLongClickListener(null);
        m.d(checkableImageButton, null);
        if (z0Var.l(69)) {
            this.f17991e = bd.c.b(getContext(), z0Var, 69);
        }
        if (z0Var.l(70)) {
            this.f17992f = xc.p.c(z0Var.h(70, -1), null);
        }
        if (z0Var.l(66)) {
            b(z0Var.e(66));
            if (z0Var.l(65) && checkableImageButton.getContentDescription() != (k10 = z0Var.k(65))) {
                checkableImageButton.setContentDescription(k10);
            }
            checkableImageButton.setCheckable(z0Var.a(64, true));
        }
        int d5 = z0Var.d(67, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (d5 >= 0) {
            if (d5 != this.f17993i) {
                this.f17993i = d5;
                checkableImageButton.setMinimumWidth(d5);
                checkableImageButton.setMinimumHeight(d5);
            }
            if (z0Var.l(68)) {
                ImageView.ScaleType b9 = m.b(z0Var.h(68, -1));
                this.f17994p = b9;
                checkableImageButton.setScaleType(b9);
            }
            appCompatTextView.setVisibility(8);
            appCompatTextView.setId(R.id.textinput_prefix_text);
            appCompatTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            e0.g.f(appCompatTextView, 1);
            appCompatTextView.setTextAppearance(z0Var.i(60, 0));
            if (z0Var.l(61)) {
                appCompatTextView.setTextColor(z0Var.b(61));
            }
            CharSequence k11 = z0Var.k(59);
            this.f17989c = TextUtils.isEmpty(k11) ? null : k11;
            appCompatTextView.setText(k11);
            e();
            addView(checkableImageButton);
            addView(appCompatTextView);
            return;
        }
        throw new IllegalArgumentException("startIconSize cannot be less than 0");
    }

    public final int a() {
        boolean z10;
        CheckableImageButton checkableImageButton = this.f17990d;
        int i10 = 0;
        if (checkableImageButton.getVisibility() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i10 = v0.g.b((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()) + checkableImageButton.getMeasuredWidth();
        }
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        return e0.e.f(this.f17988b) + e0.e.f(this) + i10;
    }

    public final void b(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f17990d;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = this.f17991e;
            PorterDuff.Mode mode = this.f17992f;
            TextInputLayout textInputLayout = this.f17987a;
            m.a(textInputLayout, checkableImageButton, colorStateList, mode);
            c(true);
            m.c(textInputLayout, checkableImageButton, this.f17991e);
            return;
        }
        c(false);
        View.OnLongClickListener onLongClickListener = this.f17995q;
        checkableImageButton.setOnClickListener(null);
        m.d(checkableImageButton, onLongClickListener);
        this.f17995q = null;
        checkableImageButton.setOnLongClickListener(null);
        m.d(checkableImageButton, null);
        if (checkableImageButton.getContentDescription() != null) {
            checkableImageButton.setContentDescription(null);
        }
    }

    public final void c(boolean z10) {
        boolean z11;
        CheckableImageButton checkableImageButton = this.f17990d;
        int i10 = 0;
        if (checkableImageButton.getVisibility() == 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11 != z10) {
            if (!z10) {
                i10 = 8;
            }
            checkableImageButton.setVisibility(i10);
            d();
            e();
        }
    }

    public final void d() {
        boolean z10;
        EditText editText = this.f17987a.f9558d;
        if (editText == null) {
            return;
        }
        int i10 = 0;
        if (this.f17990d.getVisibility() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            i10 = e0.e.f(editText);
        }
        int compoundPaddingTop = editText.getCompoundPaddingTop();
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int compoundPaddingBottom = editText.getCompoundPaddingBottom();
        WeakHashMap<View, p0> weakHashMap2 = e0.f32846a;
        e0.e.k(this.f17988b, i10, compoundPaddingTop, dimensionPixelSize, compoundPaddingBottom);
    }

    public final void e() {
        int i10;
        boolean z10;
        int i11 = 8;
        if (this.f17989c != null && !this.f17996r) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        if (this.f17990d.getVisibility() != 0 && i10 != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            i11 = 0;
        }
        setVisibility(i11);
        this.f17988b.setVisibility(i10);
        this.f17987a.q();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        d();
    }
}
