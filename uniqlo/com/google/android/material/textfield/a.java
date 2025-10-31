package com.google.android.material.textfield;

import ag.x;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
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
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import jd.e;
import jd.k;
import jd.l;
import jd.m;
import jd.r;
import jd.s;
import v0.e0;
import v0.g;
import v0.p0;
import xc.j;
import xc.p;

/* compiled from: EndCompoundLayout.java */
/* loaded from: classes2.dex */
public final class a extends LinearLayout {
    public EditText A;
    public final AccessibilityManager B;
    public w0.d C;
    public final C0124a D;

    /* renamed from: a, reason: collision with root package name */
    public final TextInputLayout f9599a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final FrameLayout f9600b;

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final CheckableImageButton f9601c;

    /* renamed from: d, reason: collision with root package name */
    public ColorStateList f9602d;

    /* renamed from: e, reason: collision with root package name */
    public PorterDuff.Mode f9603e;

    /* renamed from: f, reason: collision with root package name */
    public View.OnLongClickListener f9604f;

    /* renamed from: i, reason: collision with root package name */
    @NonNull
    public final CheckableImageButton f9605i;

    /* renamed from: p, reason: collision with root package name */
    public final d f9606p;

    /* renamed from: q, reason: collision with root package name */
    public int f9607q;

    /* renamed from: r, reason: collision with root package name */
    public final LinkedHashSet<TextInputLayout.g> f9608r;

    /* renamed from: s, reason: collision with root package name */
    public ColorStateList f9609s;

    /* renamed from: t, reason: collision with root package name */
    public PorterDuff.Mode f9610t;
    public int u;

    /* renamed from: v, reason: collision with root package name */
    @NonNull
    public ImageView.ScaleType f9611v;

    /* renamed from: w, reason: collision with root package name */
    public View.OnLongClickListener f9612w;

    /* renamed from: x, reason: collision with root package name */
    public CharSequence f9613x;

    /* renamed from: y, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f9614y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f9615z;

    /* compiled from: EndCompoundLayout.java */
    /* renamed from: com.google.android.material.textfield.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0124a extends j {
        public C0124a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            a.this.b().a();
        }

        @Override // xc.j, android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            a.this.b().b();
        }
    }

    /* compiled from: EndCompoundLayout.java */
    /* loaded from: classes2.dex */
    public class b implements TextInputLayout.f {
        public b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.f
        public final void a(@NonNull TextInputLayout textInputLayout) {
            a aVar = a.this;
            if (aVar.A == textInputLayout.getEditText()) {
                return;
            }
            EditText editText = aVar.A;
            C0124a c0124a = aVar.D;
            if (editText != null) {
                editText.removeTextChangedListener(c0124a);
                if (aVar.A.getOnFocusChangeListener() == aVar.b().e()) {
                    aVar.A.setOnFocusChangeListener(null);
                }
            }
            EditText editText2 = textInputLayout.getEditText();
            aVar.A = editText2;
            if (editText2 != null) {
                editText2.addTextChangedListener(c0124a);
            }
            aVar.b().m(aVar.A);
            aVar.j(aVar.b());
        }
    }

    /* compiled from: EndCompoundLayout.java */
    /* loaded from: classes2.dex */
    public class c implements View.OnAttachStateChangeListener {
        public c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            AccessibilityManager accessibilityManager;
            a aVar = a.this;
            if (aVar.C != null && (accessibilityManager = aVar.B) != null) {
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                if (e0.g.b(aVar)) {
                    w0.c.a(accessibilityManager, aVar.C);
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            AccessibilityManager accessibilityManager;
            a aVar = a.this;
            w0.d dVar = aVar.C;
            if (dVar != null && (accessibilityManager = aVar.B) != null) {
                w0.c.b(accessibilityManager, dVar);
            }
        }
    }

    /* compiled from: EndCompoundLayout.java */
    /* loaded from: classes2.dex */
    public static class d {

        /* renamed from: a, reason: collision with root package name */
        public final SparseArray<l> f9619a = new SparseArray<>();

        /* renamed from: b, reason: collision with root package name */
        public final a f9620b;

        /* renamed from: c, reason: collision with root package name */
        public final int f9621c;

        /* renamed from: d, reason: collision with root package name */
        public final int f9622d;

        public d(a aVar, z0 z0Var) {
            this.f9620b = aVar;
            this.f9621c = z0Var.i(28, 0);
            this.f9622d = z0Var.i(52, 0);
        }
    }

    public a(TextInputLayout textInputLayout, z0 z0Var) {
        super(textInputLayout.getContext());
        CharSequence k10;
        this.f9607q = 0;
        this.f9608r = new LinkedHashSet<>();
        this.D = new C0124a();
        b bVar = new b();
        this.B = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f9599a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f9600b = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater from = LayoutInflater.from(getContext());
        CheckableImageButton a10 = a(this, from, R.id.text_input_error_icon);
        this.f9601c = a10;
        CheckableImageButton a11 = a(frameLayout, from, R.id.text_input_end_icon);
        this.f9605i = a11;
        this.f9606p = new d(this, z0Var);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null);
        this.f9614y = appCompatTextView;
        if (z0Var.l(38)) {
            this.f9602d = bd.c.b(getContext(), z0Var, 38);
        }
        if (z0Var.l(39)) {
            this.f9603e = p.c(z0Var.h(39, -1), null);
        }
        if (z0Var.l(37)) {
            i(z0Var.e(37));
        }
        a10.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        e0.d.s(a10, 2);
        a10.setClickable(false);
        a10.setPressable(false);
        a10.setFocusable(false);
        if (!z0Var.l(53)) {
            if (z0Var.l(32)) {
                this.f9609s = bd.c.b(getContext(), z0Var, 32);
            }
            if (z0Var.l(33)) {
                this.f9610t = p.c(z0Var.h(33, -1), null);
            }
        }
        if (z0Var.l(30)) {
            g(z0Var.h(30, 0));
            if (z0Var.l(27) && a11.getContentDescription() != (k10 = z0Var.k(27))) {
                a11.setContentDescription(k10);
            }
            a11.setCheckable(z0Var.a(26, true));
        } else if (z0Var.l(53)) {
            if (z0Var.l(54)) {
                this.f9609s = bd.c.b(getContext(), z0Var, 54);
            }
            if (z0Var.l(55)) {
                this.f9610t = p.c(z0Var.h(55, -1), null);
            }
            g(z0Var.a(53, false) ? 1 : 0);
            CharSequence k11 = z0Var.k(51);
            if (a11.getContentDescription() != k11) {
                a11.setContentDescription(k11);
            }
        }
        int d5 = z0Var.d(29, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (d5 >= 0) {
            if (d5 != this.u) {
                this.u = d5;
                a11.setMinimumWidth(d5);
                a11.setMinimumHeight(d5);
                a10.setMinimumWidth(d5);
                a10.setMinimumHeight(d5);
            }
            if (z0Var.l(31)) {
                ImageView.ScaleType b9 = m.b(z0Var.h(31, -1));
                this.f9611v = b9;
                a11.setScaleType(b9);
                a10.setScaleType(b9);
            }
            appCompatTextView.setVisibility(8);
            appCompatTextView.setId(R.id.textinput_suffix_text);
            appCompatTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
            e0.g.f(appCompatTextView, 1);
            appCompatTextView.setTextAppearance(z0Var.i(72, 0));
            if (z0Var.l(73)) {
                appCompatTextView.setTextColor(z0Var.b(73));
            }
            CharSequence k12 = z0Var.k(71);
            this.f9613x = TextUtils.isEmpty(k12) ? null : k12;
            appCompatTextView.setText(k12);
            n();
            frameLayout.addView(a11);
            addView(appCompatTextView);
            addView(frameLayout);
            addView(a10);
            textInputLayout.f9569m0.add(bVar);
            if (textInputLayout.f9558d != null) {
                bVar.a(textInputLayout);
            }
            addOnAttachStateChangeListener(new c());
            return;
        }
        throw new IllegalArgumentException("endIconSize cannot be less than 0");
    }

    public final CheckableImageButton a(ViewGroup viewGroup, LayoutInflater layoutInflater, int i10) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(R.layout.design_text_input_end_icon, viewGroup, false);
        checkableImageButton.setId(i10);
        if (bd.c.d(getContext())) {
            g.h((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        return checkableImageButton;
    }

    public final l b() {
        l eVar;
        int i10 = this.f9607q;
        d dVar = this.f9606p;
        SparseArray<l> sparseArray = dVar.f9619a;
        l lVar = sparseArray.get(i10);
        if (lVar == null) {
            a aVar = dVar.f9620b;
            if (i10 != -1) {
                if (i10 != 0) {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            if (i10 == 3) {
                                eVar = new k(aVar);
                            } else {
                                throw new IllegalArgumentException(x.f("Invalid end icon mode: ", i10));
                            }
                        } else {
                            eVar = new jd.d(aVar);
                        }
                    } else {
                        lVar = new s(aVar, dVar.f9622d);
                        sparseArray.append(i10, lVar);
                    }
                } else {
                    eVar = new r(aVar);
                }
            } else {
                eVar = new e(aVar);
            }
            lVar = eVar;
            sparseArray.append(i10, lVar);
        }
        return lVar;
    }

    public final int c() {
        int c10;
        if (!d() && !e()) {
            c10 = 0;
        } else {
            CheckableImageButton checkableImageButton = this.f9605i;
            c10 = g.c((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()) + checkableImageButton.getMeasuredWidth();
        }
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        return e0.e.e(this.f9614y) + e0.e.e(this) + c10;
    }

    public final boolean d() {
        if (this.f9600b.getVisibility() == 0 && this.f9605i.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final boolean e() {
        if (this.f9601c.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void f(boolean z10) {
        boolean z11;
        boolean isActivated;
        boolean isChecked;
        l b9 = b();
        boolean k10 = b9.k();
        CheckableImageButton checkableImageButton = this.f9605i;
        boolean z12 = true;
        if (k10 && (isChecked = checkableImageButton.isChecked()) != b9.l()) {
            checkableImageButton.setChecked(!isChecked);
            z11 = true;
        } else {
            z11 = false;
        }
        if ((b9 instanceof k) && (isActivated = checkableImageButton.isActivated()) != b9.j()) {
            checkableImageButton.setActivated(!isActivated);
        } else {
            z12 = z11;
        }
        if (z10 || z12) {
            m.c(this.f9599a, checkableImageButton, this.f9609s);
        }
    }

    public final void g(int i10) {
        boolean z10;
        Drawable drawable;
        if (this.f9607q == i10) {
            return;
        }
        l b9 = b();
        w0.d dVar = this.C;
        AccessibilityManager accessibilityManager = this.B;
        if (dVar != null && accessibilityManager != null) {
            w0.c.b(accessibilityManager, dVar);
        }
        CharSequence charSequence = null;
        this.C = null;
        b9.s();
        this.f9607q = i10;
        Iterator<TextInputLayout.g> it = this.f9608r.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        if (i10 != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        h(z10);
        l b10 = b();
        int i11 = this.f9606p.f9621c;
        if (i11 == 0) {
            i11 = b10.d();
        }
        if (i11 != 0) {
            drawable = j.a.a(getContext(), i11);
        } else {
            drawable = null;
        }
        CheckableImageButton checkableImageButton = this.f9605i;
        checkableImageButton.setImageDrawable(drawable);
        TextInputLayout textInputLayout = this.f9599a;
        if (drawable != null) {
            m.a(textInputLayout, checkableImageButton, this.f9609s, this.f9610t);
            m.c(textInputLayout, checkableImageButton, this.f9609s);
        }
        int c10 = b10.c();
        if (c10 != 0) {
            charSequence = getResources().getText(c10);
        }
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
        checkableImageButton.setCheckable(b10.k());
        if (b10.i(textInputLayout.getBoxBackgroundMode())) {
            b10.r();
            w0.d h = b10.h();
            this.C = h;
            if (h != null && accessibilityManager != null) {
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                if (e0.g.b(this)) {
                    w0.c.a(accessibilityManager, this.C);
                }
            }
            View.OnClickListener f10 = b10.f();
            View.OnLongClickListener onLongClickListener = this.f9612w;
            checkableImageButton.setOnClickListener(f10);
            m.d(checkableImageButton, onLongClickListener);
            EditText editText = this.A;
            if (editText != null) {
                b10.m(editText);
                j(b10);
            }
            m.a(textInputLayout, checkableImageButton, this.f9609s, this.f9610t);
            f(true);
            return;
        }
        throw new IllegalStateException("The current box background mode " + textInputLayout.getBoxBackgroundMode() + " is not supported by the end icon mode " + i10);
    }

    public final void h(boolean z10) {
        int i10;
        if (d() != z10) {
            if (z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            this.f9605i.setVisibility(i10);
            k();
            m();
            this.f9599a.q();
        }
    }

    public final void i(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f9601c;
        checkableImageButton.setImageDrawable(drawable);
        l();
        m.a(this.f9599a, checkableImageButton, this.f9602d, this.f9603e);
    }

    public final void j(l lVar) {
        if (this.A == null) {
            return;
        }
        if (lVar.e() != null) {
            this.A.setOnFocusChangeListener(lVar.e());
        }
        if (lVar.g() != null) {
            this.f9605i.setOnFocusChangeListener(lVar.g());
        }
    }

    public final void k() {
        int i10;
        boolean z10;
        boolean z11;
        int i11 = 8;
        if (this.f9605i.getVisibility() == 0 && !e()) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        this.f9600b.setVisibility(i10);
        if (this.f9613x != null && !this.f9615z) {
            z10 = false;
        } else {
            z10 = 8;
        }
        if (!d() && !e() && z10) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (z11) {
            i11 = 0;
        }
        setVisibility(i11);
    }

    public final void l() {
        boolean z10;
        int i10;
        CheckableImageButton checkableImageButton = this.f9601c;
        Drawable drawable = checkableImageButton.getDrawable();
        boolean z11 = true;
        TextInputLayout textInputLayout = this.f9599a;
        if (drawable != null && textInputLayout.f9576r.f17957q && textInputLayout.m()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        checkableImageButton.setVisibility(i10);
        k();
        m();
        if (this.f9607q == 0) {
            z11 = false;
        }
        if (!z11) {
            textInputLayout.q();
        }
    }

    public final void m() {
        int i10;
        TextInputLayout textInputLayout = this.f9599a;
        if (textInputLayout.f9558d == null) {
            return;
        }
        if (!d() && !e()) {
            EditText editText = textInputLayout.f9558d;
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            i10 = e0.e.e(editText);
        } else {
            i10 = 0;
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int paddingTop = textInputLayout.f9558d.getPaddingTop();
        int paddingBottom = textInputLayout.f9558d.getPaddingBottom();
        WeakHashMap<View, p0> weakHashMap2 = e0.f32846a;
        e0.e.k(this.f9614y, dimensionPixelSize, paddingTop, i10, paddingBottom);
    }

    public final void n() {
        int i10;
        AppCompatTextView appCompatTextView = this.f9614y;
        int visibility = appCompatTextView.getVisibility();
        boolean z10 = false;
        if (this.f9613x != null && !this.f9615z) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        if (visibility != i10) {
            l b9 = b();
            if (i10 == 0) {
                z10 = true;
            }
            b9.p(z10);
        }
        k();
        appCompatTextView.setVisibility(i10);
        this.f9599a.q();
    }
}
