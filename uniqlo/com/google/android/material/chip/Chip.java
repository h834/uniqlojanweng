package com.google.android.material.chip;

import ac.g;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatCheckBox;
import bd.c;
import bd.d;
import com.facebook.stetho.websocket.CloseCodes;
import com.google.android.gms.common.api.a;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.a;
import ec.h;
import ed.o;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.WeakHashMap;
import n0.a;
import t0.g;
import v0.e0;
import v0.p0;
import w0.f;
import xc.i;
import xc.k;
import xc.p;

/* loaded from: classes2.dex */
public class Chip extends AppCompatCheckBox implements a.InterfaceC0118a, o, Checkable {
    public static final Rect E = new Rect();
    public static final int[] F = {R.attr.state_selected};
    public static final int[] G = {R.attr.state_checkable};
    public boolean A;
    public final Rect B;
    public final RectF C;
    public final a D;

    /* renamed from: e, reason: collision with root package name */
    public com.google.android.material.chip.a f9160e;

    /* renamed from: f, reason: collision with root package name */
    public InsetDrawable f9161f;

    /* renamed from: i, reason: collision with root package name */
    public RippleDrawable f9162i;

    /* renamed from: p, reason: collision with root package name */
    public View.OnClickListener f9163p;

    /* renamed from: q, reason: collision with root package name */
    public CompoundButton.OnCheckedChangeListener f9164q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f9165r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f9166s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f9167t;
    public boolean u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f9168v;

    /* renamed from: w, reason: collision with root package name */
    public int f9169w;

    /* renamed from: x, reason: collision with root package name */
    public int f9170x;

    /* renamed from: y, reason: collision with root package name */
    public CharSequence f9171y;

    /* renamed from: z, reason: collision with root package name */
    @NonNull
    public final b f9172z;

    /* loaded from: classes2.dex */
    public class b extends g1.a {
        public b(Chip chip) {
            super(chip);
        }

        @Override // g1.a
        public final void l(@NonNull ArrayList arrayList) {
            boolean z10 = false;
            arrayList.add(0);
            Rect rect = Chip.E;
            Chip chip = Chip.this;
            if (chip.d()) {
                com.google.android.material.chip.a aVar = chip.f9160e;
                if (aVar != null && aVar.T) {
                    z10 = true;
                }
                if (z10 && chip.f9163p != null) {
                    arrayList.add(1);
                }
            }
        }

        @Override // g1.a
        public final void o(int i10, @NonNull f fVar) {
            AccessibilityNodeInfo accessibilityNodeInfo = fVar.f33709a;
            CharSequence charSequence = "";
            if (i10 == 1) {
                Chip chip = Chip.this;
                CharSequence closeIconContentDescription = chip.getCloseIconContentDescription();
                if (closeIconContentDescription != null) {
                    accessibilityNodeInfo.setContentDescription(closeIconContentDescription);
                } else {
                    CharSequence text = chip.getText();
                    Context context = chip.getContext();
                    Object[] objArr = new Object[1];
                    if (!TextUtils.isEmpty(text)) {
                        charSequence = text;
                    }
                    objArr[0] = charSequence;
                    accessibilityNodeInfo.setContentDescription(context.getString(com.uniqlo.sg.catalogue.R.string.mtrl_chip_close_icon_content_description, objArr).trim());
                }
                accessibilityNodeInfo.setBoundsInParent(chip.getCloseIconTouchBoundsInt());
                fVar.b(f.a.f33712e);
                accessibilityNodeInfo.setEnabled(chip.isEnabled());
                return;
            }
            accessibilityNodeInfo.setContentDescription("");
            accessibilityNodeInfo.setBoundsInParent(Chip.E);
        }
    }

    public Chip(Context context, AttributeSet attributeSet) {
        super(ld.a.a(context, attributeSet, com.uniqlo.sg.catalogue.R.attr.chipStyle, 2132018423), attributeSet, com.uniqlo.sg.catalogue.R.attr.chipStyle);
        d dVar;
        int resourceId;
        this.B = new Rect();
        this.C = new RectF();
        this.D = new a();
        Context context2 = getContext();
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
                Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") == null) {
                if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") == null) {
                    if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") == null) {
                        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") == null) {
                            if (attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) && attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) == 1 && attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) == 1 && attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) == 1) {
                                if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
                                    Log.w("Chip", "Chip text must be vertically center and start aligned");
                                }
                            } else {
                                throw new UnsupportedOperationException("Chip does not support multi-line text");
                            }
                        } else {
                            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
                        }
                    } else {
                        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
                    }
                } else {
                    throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
                }
            } else {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            }
        }
        com.google.android.material.chip.a aVar = new com.google.android.material.chip.a(context2, attributeSet);
        Context context3 = aVar.f9186n0;
        int[] iArr = g.f459q;
        TypedArray d5 = k.d(context3, attributeSet, iArr, com.uniqlo.sg.catalogue.R.attr.chipStyle, 2132018423, new int[0]);
        aVar.O0 = d5.hasValue(37);
        Context context4 = aVar.f9186n0;
        ColorStateList a10 = c.a(context4, d5, 24);
        if (aVar.G != a10) {
            aVar.G = a10;
            aVar.onStateChange(aVar.getState());
        }
        ColorStateList a11 = c.a(context4, d5, 11);
        if (aVar.H != a11) {
            aVar.H = a11;
            aVar.onStateChange(aVar.getState());
        }
        float dimension = d5.getDimension(19, 0.0f);
        if (aVar.I != dimension) {
            aVar.I = dimension;
            aVar.invalidateSelf();
            aVar.v();
        }
        if (d5.hasValue(12)) {
            aVar.B(d5.getDimension(12, 0.0f));
        }
        aVar.G(c.a(context4, d5, 22));
        aVar.H(d5.getDimension(23, 0.0f));
        aVar.Q(c.a(context4, d5, 36));
        String text = d5.getText(5);
        text = text == null ? "" : text;
        boolean equals = TextUtils.equals(aVar.N, text);
        i iVar = aVar.f9192t0;
        if (!equals) {
            aVar.N = text;
            iVar.f35316e = true;
            aVar.invalidateSelf();
            aVar.v();
        }
        if (d5.hasValue(0) && (resourceId = d5.getResourceId(0, 0)) != 0) {
            dVar = new d(context4, resourceId);
        } else {
            dVar = null;
        }
        dVar.f6716k = d5.getDimension(1, dVar.f6716k);
        iVar.b(dVar, context4);
        int i10 = d5.getInt(3, 0);
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    aVar.L0 = TextUtils.TruncateAt.END;
                }
            } else {
                aVar.L0 = TextUtils.TruncateAt.MIDDLE;
            }
        } else {
            aVar.L0 = TextUtils.TruncateAt.START;
        }
        aVar.F(d5.getBoolean(18, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            aVar.F(d5.getBoolean(15, false));
        }
        aVar.C(c.c(context4, d5, 14));
        if (d5.hasValue(17)) {
            aVar.E(c.a(context4, d5, 17));
        }
        aVar.D(d5.getDimension(16, -1.0f));
        aVar.N(d5.getBoolean(31, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            aVar.N(d5.getBoolean(26, false));
        }
        aVar.I(c.c(context4, d5, 25));
        aVar.M(c.a(context4, d5, 30));
        aVar.K(d5.getDimension(28, 0.0f));
        aVar.x(d5.getBoolean(6, false));
        aVar.A(d5.getBoolean(10, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            aVar.A(d5.getBoolean(8, false));
        }
        aVar.y(c.c(context4, d5, 7));
        if (d5.hasValue(9)) {
            aVar.z(c.a(context4, d5, 9));
        }
        aVar.f9178d0 = h.a(context4, d5, 39);
        aVar.e0 = h.a(context4, d5, 33);
        float dimension2 = d5.getDimension(21, 0.0f);
        if (aVar.f9179f0 != dimension2) {
            aVar.f9179f0 = dimension2;
            aVar.invalidateSelf();
            aVar.v();
        }
        aVar.P(d5.getDimension(35, 0.0f));
        aVar.O(d5.getDimension(34, 0.0f));
        float dimension3 = d5.getDimension(41, 0.0f);
        if (aVar.f9181i0 != dimension3) {
            aVar.f9181i0 = dimension3;
            aVar.invalidateSelf();
            aVar.v();
        }
        float dimension4 = d5.getDimension(40, 0.0f);
        if (aVar.f9182j0 != dimension4) {
            aVar.f9182j0 = dimension4;
            aVar.invalidateSelf();
            aVar.v();
        }
        aVar.L(d5.getDimension(29, 0.0f));
        aVar.J(d5.getDimension(27, 0.0f));
        float dimension5 = d5.getDimension(13, 0.0f);
        if (aVar.f9185m0 != dimension5) {
            aVar.f9185m0 = dimension5;
            aVar.invalidateSelf();
            aVar.v();
        }
        aVar.N0 = d5.getDimensionPixelSize(4, a.e.API_PRIORITY_OTHER);
        d5.recycle();
        TypedArray d10 = k.d(context2, attributeSet, iArr, com.uniqlo.sg.catalogue.R.attr.chipStyle, 2132018423, new int[0]);
        this.f9168v = d10.getBoolean(32, false);
        this.f9170x = (int) Math.ceil(d10.getDimension(20, (float) Math.ceil(p.a(getContext(), 48))));
        d10.recycle();
        setChipDrawable(aVar);
        aVar.j(e0.i.i(this));
        TypedArray d11 = k.d(context2, attributeSet, iArr, com.uniqlo.sg.catalogue.R.attr.chipStyle, 2132018423, new int[0]);
        boolean hasValue = d11.hasValue(37);
        d11.recycle();
        this.f9172z = new b(this);
        e();
        if (!hasValue) {
            setOutlineProvider(new oc.b(this));
        }
        setChecked(this.f9165r);
        setText(aVar.N);
        setEllipsize(aVar.L0);
        h();
        if (!this.f9160e.M0) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        g();
        if (this.f9168v) {
            setMinHeight(this.f9170x);
        }
        this.f9169w = e0.e.d(this);
        super.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: oc.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                CompoundButton.OnCheckedChangeListener onCheckedChangeListener = Chip.this.f9164q;
                if (onCheckedChangeListener != null) {
                    onCheckedChangeListener.onCheckedChanged(compoundButton, z10);
                }
            }
        });
    }

    @NonNull
    private RectF getCloseIconTouchBounds() {
        RectF rectF = this.C;
        rectF.setEmpty();
        if (d() && this.f9163p != null) {
            com.google.android.material.chip.a aVar = this.f9160e;
            Rect bounds = aVar.getBounds();
            rectF.setEmpty();
            if (aVar.T()) {
                float f10 = aVar.f9185m0 + aVar.f9184l0 + aVar.X + aVar.f9183k0 + aVar.f9182j0;
                if (a.c.a(aVar) == 0) {
                    float f11 = bounds.right;
                    rectF.right = f11;
                    rectF.left = f11 - f10;
                } else {
                    float f12 = bounds.left;
                    rectF.left = f12;
                    rectF.right = f12 + f10;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
        }
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        int i10 = (int) closeIconTouchBounds.left;
        int i11 = (int) closeIconTouchBounds.top;
        int i12 = (int) closeIconTouchBounds.right;
        int i13 = (int) closeIconTouchBounds.bottom;
        Rect rect = this.B;
        rect.set(i10, i11, i12, i13);
        return rect;
    }

    private d getTextAppearance() {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            return aVar.f9192t0.f35318g;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z10) {
        if (this.f9167t != z10) {
            this.f9167t = z10;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z10) {
        if (this.f9166s != z10) {
            this.f9166s = z10;
            refreshDrawableState();
        }
    }

    @Override // com.google.android.material.chip.a.InterfaceC0118a
    public final void a() {
        c(this.f9170x);
        requestLayout();
        invalidateOutline();
    }

    public final void c(int i10) {
        int i11;
        this.f9170x = i10;
        int i12 = 0;
        if (!this.f9168v) {
            InsetDrawable insetDrawable = this.f9161f;
            if (insetDrawable != null) {
                if (insetDrawable != null) {
                    this.f9161f = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    f();
                    return;
                }
                return;
            }
            f();
            return;
        }
        int max = Math.max(0, i10 - ((int) this.f9160e.I));
        int max2 = Math.max(0, i10 - this.f9160e.getIntrinsicWidth());
        if (max2 <= 0 && max <= 0) {
            InsetDrawable insetDrawable2 = this.f9161f;
            if (insetDrawable2 != null) {
                if (insetDrawable2 != null) {
                    this.f9161f = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    f();
                    return;
                }
                return;
            }
            f();
            return;
        }
        if (max2 > 0) {
            i11 = max2 / 2;
        } else {
            i11 = 0;
        }
        if (max > 0) {
            i12 = max / 2;
        }
        int i13 = i12;
        if (this.f9161f != null) {
            Rect rect = new Rect();
            this.f9161f.getPadding(rect);
            if (rect.top == i13 && rect.bottom == i13 && rect.left == i11 && rect.right == i11) {
                f();
                return;
            }
        }
        if (getMinHeight() != i10) {
            setMinHeight(i10);
        }
        if (getMinWidth() != i10) {
            setMinWidth(i10);
        }
        this.f9161f = new InsetDrawable((Drawable) this.f9160e, i11, i13, i11, i13);
        f();
    }

    public final boolean d() {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            Object obj = aVar.U;
            if (obj != null) {
                if (obj instanceof n0.b) {
                    obj = ((n0.b) obj).b();
                }
            } else {
                obj = null;
            }
            if (obj != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x006c, code lost:
    
        if (r1 != Integer.MIN_VALUE) goto L34;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchHoverEvent(@NonNull MotionEvent motionEvent) {
        boolean z10;
        int i10;
        int i11;
        if (!this.A) {
            return super.dispatchHoverEvent(motionEvent);
        }
        b bVar = this.f9172z;
        AccessibilityManager accessibilityManager = bVar.h;
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action != 7 && action != 9) {
                if (action == 10 && (i11 = bVar.f14519m) != Integer.MIN_VALUE) {
                    if (i11 != Integer.MIN_VALUE) {
                        bVar.f14519m = Integer.MIN_VALUE;
                        bVar.q(Integer.MIN_VALUE, 128);
                        bVar.q(i11, 256);
                    }
                    z10 = true;
                }
            } else {
                float x10 = motionEvent.getX();
                float y10 = motionEvent.getY();
                Chip chip = Chip.this;
                if (chip.d() && chip.getCloseIconTouchBounds().contains(x10, y10)) {
                    i10 = 1;
                } else {
                    i10 = 0;
                }
                int i12 = bVar.f14519m;
                if (i12 != i10) {
                    bVar.f14519m = i10;
                    bVar.q(i10, 128);
                    bVar.q(i12, 256);
                }
            }
            if (z10 && !super.dispatchHoverEvent(motionEvent)) {
                return false;
            }
        }
        z10 = false;
        return z10 ? true : true;
    }

    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.A) {
            return super.dispatchKeyEvent(keyEvent);
        }
        b bVar = this.f9172z;
        bVar.getClass();
        boolean z10 = false;
        int i10 = 0;
        z10 = false;
        z10 = false;
        z10 = false;
        z10 = false;
        z10 = false;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                int i11 = 66;
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                if (keyCode != 19) {
                                    if (keyCode != 21) {
                                        if (keyCode != 22) {
                                            i11 = 130;
                                        }
                                    } else {
                                        i11 = 17;
                                    }
                                } else {
                                    i11 = 33;
                                }
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z11 = false;
                                while (i10 < repeatCount && bVar.m(i11, null)) {
                                    i10++;
                                    z11 = true;
                                }
                                z10 = z11;
                                break;
                            }
                            break;
                    }
                }
                if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                    int i12 = bVar.f14518l;
                    if (i12 != Integer.MIN_VALUE) {
                        Chip chip = Chip.this;
                        if (i12 == 0) {
                            chip.performClick();
                        } else if (i12 == 1) {
                            chip.playSoundEffect(0);
                            View.OnClickListener onClickListener = chip.f9163p;
                            if (onClickListener != null) {
                                onClickListener.onClick(chip);
                            }
                            if (chip.A) {
                                chip.f9172z.q(1, 1);
                            }
                        }
                    }
                    z10 = true;
                }
            } else if (keyEvent.hasNoModifiers()) {
                z10 = bVar.m(2, null);
            } else if (keyEvent.hasModifiers(1)) {
                z10 = bVar.m(1, null);
            }
        }
        if (z10 && bVar.f14518l != Integer.MIN_VALUE) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        int i10;
        super.drawableStateChanged();
        com.google.android.material.chip.a aVar = this.f9160e;
        boolean z10 = false;
        if (aVar != null && com.google.android.material.chip.a.u(aVar.U)) {
            com.google.android.material.chip.a aVar2 = this.f9160e;
            ?? isEnabled = isEnabled();
            int i11 = isEnabled;
            if (this.u) {
                i11 = isEnabled + 1;
            }
            int i12 = i11;
            if (this.f9167t) {
                i12 = i11 + 1;
            }
            int i13 = i12;
            if (this.f9166s) {
                i13 = i12 + 1;
            }
            int i14 = i13;
            if (isChecked()) {
                i14 = i13 + 1;
            }
            int[] iArr = new int[i14];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if (this.u) {
                iArr[i10] = 16842908;
                i10++;
            }
            if (this.f9167t) {
                iArr[i10] = 16843623;
                i10++;
            }
            if (this.f9166s) {
                iArr[i10] = 16842919;
                i10++;
            }
            if (isChecked()) {
                iArr[i10] = 16842913;
            }
            if (!Arrays.equals(aVar2.H0, iArr)) {
                aVar2.H0 = iArr;
                if (aVar2.T()) {
                    z10 = aVar2.w(aVar2.getState(), iArr);
                }
            }
        }
        if (z10) {
            invalidate();
        }
    }

    public final void e() {
        boolean z10;
        if (d()) {
            com.google.android.material.chip.a aVar = this.f9160e;
            if (aVar != null && aVar.T) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 && this.f9163p != null) {
                e0.m(this, this.f9172z);
                this.A = true;
                return;
            }
        }
        e0.m(this, null);
        this.A = false;
    }

    public final void f() {
        this.f9162i = new RippleDrawable(cd.a.c(this.f9160e.M), getBackgroundDrawable(), null);
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar.I0) {
            aVar.I0 = false;
            aVar.J0 = null;
            aVar.onStateChange(aVar.getState());
        }
        RippleDrawable rippleDrawable = this.f9162i;
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        e0.d.q(this, rippleDrawable);
        g();
    }

    public final void g() {
        com.google.android.material.chip.a aVar;
        if (!TextUtils.isEmpty(getText()) && (aVar = this.f9160e) != null) {
            int r10 = (int) (aVar.r() + aVar.f9185m0 + aVar.f9182j0);
            com.google.android.material.chip.a aVar2 = this.f9160e;
            int q10 = (int) (aVar2.q() + aVar2.f9179f0 + aVar2.f9181i0);
            if (this.f9161f != null) {
                Rect rect = new Rect();
                this.f9161f.getPadding(rect);
                q10 += rect.left;
                r10 += rect.right;
            }
            int paddingTop = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            e0.e.k(this, q10, paddingTop, r10, paddingBottom);
        }
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    @NonNull
    public CharSequence getAccessibilityClassName() {
        boolean z10;
        if (!TextUtils.isEmpty(this.f9171y)) {
            return this.f9171y;
        }
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null && aVar.Z) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            ViewParent parent = getParent();
            if (!(parent instanceof oc.c)) {
                return "android.widget.Button";
            }
            ((oc.c) parent).getClass();
            throw null;
        }
        if (isClickable()) {
            return "android.widget.Button";
        }
        return "android.view.View";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f9161f;
        if (insetDrawable == null) {
            return this.f9160e;
        }
        return insetDrawable;
    }

    public Drawable getCheckedIcon() {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            return aVar.f9176b0;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            return aVar.f9177c0;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            return aVar.H;
        }
        return null;
    }

    public float getChipCornerRadius() {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar == null) {
            return 0.0f;
        }
        return Math.max(0.0f, aVar.s());
    }

    public Drawable getChipDrawable() {
        return this.f9160e;
    }

    public float getChipEndPadding() {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            return aVar.f9185m0;
        }
        return 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable getChipIcon() {
        Drawable drawable;
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar == null || (drawable = aVar.P) == 0) {
            return null;
        }
        boolean z10 = drawable instanceof n0.b;
        Drawable drawable2 = drawable;
        if (z10) {
            drawable2 = ((n0.b) drawable).b();
        }
        return drawable2;
    }

    public float getChipIconSize() {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            return aVar.R;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            return aVar.Q;
        }
        return null;
    }

    public float getChipMinHeight() {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            return aVar.I;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            return aVar.f9179f0;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            return aVar.K;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            return aVar.L;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable getCloseIcon() {
        Drawable drawable;
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar == null || (drawable = aVar.U) == 0) {
            return null;
        }
        boolean z10 = drawable instanceof n0.b;
        Drawable drawable2 = drawable;
        if (z10) {
            drawable2 = ((n0.b) drawable).b();
        }
        return drawable2;
    }

    public CharSequence getCloseIconContentDescription() {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            return aVar.Y;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            return aVar.f9184l0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            return aVar.X;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            return aVar.f9183k0;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            return aVar.W;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            return aVar.L0;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void getFocusedRect(@NonNull Rect rect) {
        if (this.A) {
            b bVar = this.f9172z;
            if (bVar.f14518l == 1 || bVar.f14517k == 1) {
                rect.set(getCloseIconTouchBoundsInt());
                return;
            }
        }
        super.getFocusedRect(rect);
    }

    public h getHideMotionSpec() {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            return aVar.e0;
        }
        return null;
    }

    public float getIconEndPadding() {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            return aVar.f9180h0;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            return aVar.g0;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            return aVar.M;
        }
        return null;
    }

    @NonNull
    public ed.k getShapeAppearanceModel() {
        return this.f9160e.f12790a.f12808a;
    }

    public h getShowMotionSpec() {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            return aVar.f9178d0;
        }
        return null;
    }

    public float getTextEndPadding() {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            return aVar.f9182j0;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            return aVar.f9181i0;
        }
        return 0.0f;
    }

    public final void h() {
        TextPaint paint = getPaint();
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            paint.drawableState = aVar.getState();
        }
        d textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.e(getContext(), paint, this.D);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ed.h.d(this, this.f9160e);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        boolean z10;
        int[] onCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, F);
        }
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null && aVar.Z) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            View.mergeDrawableStates(onCreateDrawableState, G);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z10, int i10, Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        if (this.A) {
            b bVar = this.f9172z;
            int i11 = bVar.f14518l;
            if (i11 != Integer.MIN_VALUE) {
                bVar.j(i11);
            }
            if (z10) {
                bVar.m(i10, rect);
            }
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(@NonNull MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked == 10) {
                setCloseIconHovered(false);
            }
        } else {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z10;
        int i10;
        boolean z11;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null && aVar.Z) {
            z10 = true;
        } else {
            z10 = false;
        }
        accessibilityNodeInfo.setCheckable(z10);
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof oc.c) {
            oc.c cVar = (oc.c) getParent();
            int i11 = -1;
            if (cVar.f35292c) {
                i10 = 0;
                for (int i12 = 0; i12 < cVar.getChildCount(); i12++) {
                    View childAt = cVar.getChildAt(i12);
                    if (childAt instanceof Chip) {
                        if (cVar.getChildAt(i12).getVisibility() == 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (!z11) {
                            continue;
                        } else if (((Chip) childAt) == this) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                }
            }
            i10 = -1;
            Object tag = getTag(com.uniqlo.sg.catalogue.R.id.row_index_key);
            if (tag instanceof Integer) {
                i11 = ((Integer) tag).intValue();
            }
            accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) f.c.a(i11, 1, i10, 1, isChecked()).f33724a);
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public final PointerIcon onResolvePointerIcon(@NonNull MotionEvent motionEvent, int i10) {
        if (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) {
            return PointerIcon.getSystemIcon(getContext(), CloseCodes.PROTOCOL_ERROR);
        }
        return super.onResolvePointerIcon(motionEvent, i10);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        if (this.f9169w != i10) {
            this.f9169w = i10;
            g();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001e, code lost:
    
        if (r0 != 3) goto L28;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        boolean z10;
        int actionMasked = motionEvent.getActionMasked();
        boolean contains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (this.f9166s) {
                        if (!contains) {
                            setCloseIconPressed(false);
                        }
                        z10 = true;
                    }
                }
                z10 = false;
            } else if (this.f9166s) {
                playSoundEffect(0);
                View.OnClickListener onClickListener = this.f9163p;
                if (onClickListener != null) {
                    onClickListener.onClick(this);
                }
                if (this.A) {
                    this.f9172z.q(1, 1);
                }
                z10 = true;
                setCloseIconPressed(false);
            }
            z10 = false;
            setCloseIconPressed(false);
        } else {
            if (contains) {
                setCloseIconPressed(true);
                z10 = true;
            }
            z10 = false;
        }
        if (z10 || super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.f9171y = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable != getBackgroundDrawable() && drawable != this.f9162i) {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        } else {
            super.setBackground(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable != getBackgroundDrawable() && drawable != this.f9162i) {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        } else {
            super.setBackgroundDrawable(drawable);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundResource(int i10) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.x(z10);
        }
    }

    public void setCheckableResource(int i10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.x(aVar.f9186n0.getResources().getBoolean(i10));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar == null) {
            this.f9165r = z10;
        } else if (aVar.Z) {
            super.setChecked(z10);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.y(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z10) {
        setCheckedIconVisible(z10);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i10) {
        setCheckedIconVisible(i10);
    }

    public void setCheckedIconResource(int i10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.y(j.a.a(aVar.f9186n0, i10));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.z(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.z(j0.a.getColorStateList(aVar.f9186n0, i10));
        }
    }

    public void setCheckedIconVisible(int i10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.A(aVar.f9186n0.getResources().getBoolean(i10));
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null && aVar.H != colorStateList) {
            aVar.H = colorStateList;
            aVar.onStateChange(aVar.getState());
        }
    }

    public void setChipBackgroundColorResource(int i10) {
        ColorStateList colorStateList;
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null && aVar.H != (colorStateList = j0.a.getColorStateList(aVar.f9186n0, i10))) {
            aVar.H = colorStateList;
            aVar.onStateChange(aVar.getState());
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.B(f10);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.B(aVar.f9186n0.getResources().getDimension(i10));
        }
    }

    public void setChipDrawable(@NonNull com.google.android.material.chip.a aVar) {
        com.google.android.material.chip.a aVar2 = this.f9160e;
        if (aVar2 != aVar) {
            if (aVar2 != null) {
                aVar2.K0 = new WeakReference<>(null);
            }
            this.f9160e = aVar;
            aVar.M0 = false;
            aVar.K0 = new WeakReference<>(this);
            c(this.f9170x);
        }
    }

    public void setChipEndPadding(float f10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null && aVar.f9185m0 != f10) {
            aVar.f9185m0 = f10;
            aVar.invalidateSelf();
            aVar.v();
        }
    }

    public void setChipEndPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            float dimension = aVar.f9186n0.getResources().getDimension(i10);
            if (aVar.f9185m0 != dimension) {
                aVar.f9185m0 = dimension;
                aVar.invalidateSelf();
                aVar.v();
            }
        }
    }

    public void setChipIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.C(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z10) {
        setChipIconVisible(z10);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i10) {
        setChipIconVisible(i10);
    }

    public void setChipIconResource(int i10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.C(j.a.a(aVar.f9186n0, i10));
        }
    }

    public void setChipIconSize(float f10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.D(f10);
        }
    }

    public void setChipIconSizeResource(int i10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.D(aVar.f9186n0.getResources().getDimension(i10));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.E(colorStateList);
        }
    }

    public void setChipIconTintResource(int i10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.E(j0.a.getColorStateList(aVar.f9186n0, i10));
        }
    }

    public void setChipIconVisible(int i10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.F(aVar.f9186n0.getResources().getBoolean(i10));
        }
    }

    public void setChipMinHeight(float f10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null && aVar.I != f10) {
            aVar.I = f10;
            aVar.invalidateSelf();
            aVar.v();
        }
    }

    public void setChipMinHeightResource(int i10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            float dimension = aVar.f9186n0.getResources().getDimension(i10);
            if (aVar.I != dimension) {
                aVar.I = dimension;
                aVar.invalidateSelf();
                aVar.v();
            }
        }
    }

    public void setChipStartPadding(float f10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null && aVar.f9179f0 != f10) {
            aVar.f9179f0 = f10;
            aVar.invalidateSelf();
            aVar.v();
        }
    }

    public void setChipStartPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            float dimension = aVar.f9186n0.getResources().getDimension(i10);
            if (aVar.f9179f0 != dimension) {
                aVar.f9179f0 = dimension;
                aVar.invalidateSelf();
                aVar.v();
            }
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.G(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.G(j0.a.getColorStateList(aVar.f9186n0, i10));
        }
    }

    public void setChipStrokeWidth(float f10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.H(f10);
        }
    }

    public void setChipStrokeWidthResource(int i10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.H(aVar.f9186n0.getResources().getDimension(i10));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i10) {
        setText(getResources().getString(i10));
    }

    public void setCloseIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.I(drawable);
        }
        e();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        t0.a aVar;
        com.google.android.material.chip.a aVar2 = this.f9160e;
        if (aVar2 != null && aVar2.Y != charSequence) {
            String str = t0.a.f31380d;
            Locale locale = Locale.getDefault();
            int i10 = t0.g.f31403a;
            boolean z10 = true;
            if (g.a.a(locale) != 1) {
                z10 = false;
            }
            if (z10) {
                aVar = t0.a.f31383g;
            } else {
                aVar = t0.a.f31382f;
            }
            aVar2.Y = aVar.c(charSequence, aVar.f31386c);
            aVar2.invalidateSelf();
        }
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z10) {
        setCloseIconVisible(z10);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i10) {
        setCloseIconVisible(i10);
    }

    public void setCloseIconEndPadding(float f10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.J(f10);
        }
    }

    public void setCloseIconEndPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.J(aVar.f9186n0.getResources().getDimension(i10));
        }
    }

    public void setCloseIconResource(int i10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.I(j.a.a(aVar.f9186n0, i10));
        }
        e();
    }

    public void setCloseIconSize(float f10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.K(f10);
        }
    }

    public void setCloseIconSizeResource(int i10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.K(aVar.f9186n0.getResources().getDimension(i10));
        }
    }

    public void setCloseIconStartPadding(float f10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.L(f10);
        }
    }

    public void setCloseIconStartPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.L(aVar.f9186n0.getResources().getDimension(i10));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.M(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.M(j0.a.getColorStateList(aVar.f9186n0, i10));
        }
    }

    public void setCloseIconVisible(int i10) {
        setCloseIconVisible(getResources().getBoolean(i10));
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable == null) {
            if (drawable3 == null) {
                super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
                return;
            }
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable == null) {
            if (drawable3 == null) {
                super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
                return;
            }
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        if (i10 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i12 == 0) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(i10, i11, i12, i13);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        if (i10 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i12 == 0) {
            super.setCompoundDrawablesWithIntrinsicBounds(i10, i11, i12, i13);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.j(f10);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f9160e == null) {
            return;
        }
        if (truncateAt != TextUtils.TruncateAt.MARQUEE) {
            super.setEllipsize(truncateAt);
            com.google.android.material.chip.a aVar = this.f9160e;
            if (aVar != null) {
                aVar.L0 = truncateAt;
                return;
            }
            return;
        }
        throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
    }

    public void setEnsureMinTouchTargetSize(boolean z10) {
        this.f9168v = z10;
        c(this.f9170x);
    }

    @Override // android.widget.TextView
    public void setGravity(int i10) {
        if (i10 != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i10);
        }
    }

    public void setHideMotionSpec(h hVar) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.e0 = hVar;
        }
    }

    public void setHideMotionSpecResource(int i10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.e0 = h.b(aVar.f9186n0, i10);
        }
    }

    public void setIconEndPadding(float f10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.O(f10);
        }
    }

    public void setIconEndPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.O(aVar.f9186n0.getResources().getDimension(i10));
        }
    }

    public void setIconStartPadding(float f10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.P(f10);
        }
    }

    public void setIconStartPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.P(aVar.f9186n0.getResources().getDimension(i10));
        }
    }

    @Override // android.view.View
    public void setLayoutDirection(int i10) {
        if (this.f9160e == null) {
            return;
        }
        super.setLayoutDirection(i10);
    }

    @Override // android.widget.TextView
    public void setLines(int i10) {
        if (i10 <= 1) {
            super.setLines(i10);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i10) {
        if (i10 <= 1) {
            super.setMaxLines(i10);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i10) {
        super.setMaxWidth(i10);
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.N0 = i10;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i10) {
        if (i10 <= 1) {
            super.setMinLines(i10);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f9164q = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f9163p = onClickListener;
        e();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.Q(colorStateList);
        }
        if (!this.f9160e.I0) {
            f();
        }
    }

    public void setRippleColorResource(int i10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.Q(j0.a.getColorStateList(aVar.f9186n0, i10));
            if (!this.f9160e.I0) {
                f();
            }
        }
    }

    @Override // ed.o
    public void setShapeAppearanceModel(@NonNull ed.k kVar) {
        this.f9160e.setShapeAppearanceModel(kVar);
    }

    public void setShowMotionSpec(h hVar) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.f9178d0 = hVar;
        }
    }

    public void setShowMotionSpecResource(int i10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.f9178d0 = h.b(aVar.f9186n0, i10);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z10) {
        if (z10) {
            super.setSingleLine(z10);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        CharSequence charSequence2;
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        if (aVar.M0) {
            charSequence2 = null;
        } else {
            charSequence2 = charSequence;
        }
        super.setText(charSequence2, bufferType);
        com.google.android.material.chip.a aVar2 = this.f9160e;
        if (aVar2 != null && !TextUtils.equals(aVar2.N, charSequence)) {
            aVar2.N = charSequence;
            aVar2.f9192t0.f35316e = true;
            aVar2.invalidateSelf();
            aVar2.v();
        }
    }

    public void setTextAppearance(d dVar) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.f9192t0.b(dVar, aVar.f9186n0);
        }
        h();
    }

    public void setTextAppearanceResource(int i10) {
        setTextAppearance(getContext(), i10);
    }

    public void setTextEndPadding(float f10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null && aVar.f9182j0 != f10) {
            aVar.f9182j0 = f10;
            aVar.invalidateSelf();
            aVar.v();
        }
    }

    public void setTextEndPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            float dimension = aVar.f9186n0.getResources().getDimension(i10);
            if (aVar.f9182j0 != dimension) {
                aVar.f9182j0 = dimension;
                aVar.invalidateSelf();
                aVar.v();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i10, float f10) {
        super.setTextSize(i10, f10);
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            float applyDimension = TypedValue.applyDimension(i10, f10, getResources().getDisplayMetrics());
            i iVar = aVar.f9192t0;
            d dVar = iVar.f35318g;
            if (dVar != null) {
                dVar.f6716k = applyDimension;
                iVar.f35312a.setTextSize(applyDimension);
                aVar.a();
            }
        }
        h();
    }

    public void setTextStartPadding(float f10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null && aVar.f9181i0 != f10) {
            aVar.f9181i0 = f10;
            aVar.invalidateSelf();
            aVar.v();
        }
    }

    public void setTextStartPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            float dimension = aVar.f9186n0.getResources().getDimension(i10);
            if (aVar.f9181i0 != dimension) {
                aVar.f9181i0 = dimension;
                aVar.invalidateSelf();
                aVar.v();
            }
        }
    }

    public void setCloseIconVisible(boolean z10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.N(z10);
        }
        e();
    }

    public void setCheckedIconVisible(boolean z10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.A(z10);
        }
    }

    public void setChipIconVisible(boolean z10) {
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            aVar.F(z10);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            Context context2 = aVar.f9186n0;
            aVar.f9192t0.b(new d(context2, i10), context2);
        }
        h();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i10) {
        super.setTextAppearance(i10);
        com.google.android.material.chip.a aVar = this.f9160e;
        if (aVar != null) {
            Context context = aVar.f9186n0;
            aVar.f9192t0.b(new d(context, i10), context);
        }
        h();
    }

    /* loaded from: classes2.dex */
    public class a extends androidx.datastore.preferences.protobuf.f {
        public a() {
        }

        @Override // androidx.datastore.preferences.protobuf.f
        public final void o(@NonNull Typeface typeface, boolean z10) {
            CharSequence text;
            Chip chip = Chip.this;
            com.google.android.material.chip.a aVar = chip.f9160e;
            if (aVar.M0) {
                text = aVar.N;
            } else {
                text = chip.getText();
            }
            chip.setText(text);
            chip.requestLayout();
            chip.invalidate();
        }

        @Override // androidx.datastore.preferences.protobuf.f
        public final void k(int i10) {
        }
    }

    public void setInternalOnCheckedChangeListener(xc.f<Chip> fVar) {
    }
}
