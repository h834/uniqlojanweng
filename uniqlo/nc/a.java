package nc;

import ac.g;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.z0;
import com.uniqlo.sg.catalogue.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import l0.f;
import n0.a;
import xc.k;
import xc.p;
import z4.d;
import z4.e;

/* compiled from: MaterialCheckBox.java */
/* loaded from: classes2.dex */
public final class a extends AppCompatCheckBox {
    public static final int[] G = {R.attr.state_indeterminate};
    public static final int[] H = {R.attr.state_error};
    public static final int[][] I = {new int[]{android.R.attr.state_enabled, R.attr.state_error}, new int[]{android.R.attr.state_enabled, android.R.attr.state_checked}, new int[]{android.R.attr.state_enabled, -16842912}, new int[]{-16842910, android.R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public static final int J = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");
    public int[] A;
    public boolean B;
    public CharSequence C;
    public CompoundButton.OnCheckedChangeListener D;
    public final z4.d E;
    public final C0327a F;

    /* renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinkedHashSet<c> f24343e;

    /* renamed from: f, reason: collision with root package name */
    @NonNull
    public final LinkedHashSet<b> f24344f;

    /* renamed from: i, reason: collision with root package name */
    public ColorStateList f24345i;

    /* renamed from: p, reason: collision with root package name */
    public boolean f24346p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f24347q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f24348r;

    /* renamed from: s, reason: collision with root package name */
    public CharSequence f24349s;

    /* renamed from: t, reason: collision with root package name */
    public Drawable f24350t;
    public Drawable u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f24351v;

    /* renamed from: w, reason: collision with root package name */
    public ColorStateList f24352w;

    /* renamed from: x, reason: collision with root package name */
    public ColorStateList f24353x;

    /* renamed from: y, reason: collision with root package name */
    @NonNull
    public PorterDuff.Mode f24354y;

    /* renamed from: z, reason: collision with root package name */
    public int f24355z;

    /* compiled from: MaterialCheckBox.java */
    /* renamed from: nc.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0327a extends z4.c {
        public C0327a() {
        }

        @Override // z4.c
        public final void a(Drawable drawable) {
            ColorStateList colorStateList = a.this.f24352w;
            if (colorStateList != null) {
                a.b.h(drawable, colorStateList);
            }
        }

        @Override // z4.c
        public final void b(Drawable drawable) {
            a aVar = a.this;
            ColorStateList colorStateList = aVar.f24352w;
            if (colorStateList != null) {
                a.b.g(drawable, colorStateList.getColorForState(aVar.A, colorStateList.getDefaultColor()));
            }
        }
    }

    /* compiled from: MaterialCheckBox.java */
    /* loaded from: classes2.dex */
    public interface b {
        void a();
    }

    /* compiled from: MaterialCheckBox.java */
    /* loaded from: classes2.dex */
    public interface c {
        void a();
    }

    /* compiled from: MaterialCheckBox.java */
    /* loaded from: classes2.dex */
    public static class d extends View.BaseSavedState {

        @NonNull
        public static final Parcelable.Creator<d> CREATOR = new C0328a();

        /* renamed from: a, reason: collision with root package name */
        public int f24357a;

        /* compiled from: MaterialCheckBox.java */
        /* renamed from: nc.a$d$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class C0328a implements Parcelable.Creator<d> {
            @Override // android.os.Parcelable.Creator
            public final d createFromParcel(Parcel parcel) {
                return new d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final d[] newArray(int i10) {
                return new d[i10];
            }
        }

        public d(Parcelable parcelable) {
            super(parcelable);
        }

        @NonNull
        public final String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder("MaterialCheckBox.SavedState{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" CheckedState=");
            int i10 = this.f24357a;
            if (i10 != 1) {
                if (i10 != 2) {
                    str = "unchecked";
                } else {
                    str = "indeterminate";
                }
            } else {
                str = "checked";
            }
            return a0.a.n(sb2, str, "}");
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeValue(Integer.valueOf(this.f24357a));
        }

        public d(Parcel parcel) {
            super(parcel);
            this.f24357a = ((Integer) parcel.readValue(d.class.getClassLoader())).intValue();
        }
    }

    public a(Context context, AttributeSet attributeSet) {
        super(ld.a.a(context, attributeSet, R.attr.checkboxStyle, 2132018433), attributeSet, R.attr.checkboxStyle);
        boolean z10;
        this.f24343e = new LinkedHashSet<>();
        this.f24344f = new LinkedHashSet<>();
        Context context2 = getContext();
        z4.d dVar = new z4.d(context2);
        Resources resources = context2.getResources();
        Resources.Theme theme = context2.getTheme();
        ThreadLocal<TypedValue> threadLocal = f.f22010a;
        Drawable a10 = f.a.a(resources, R.drawable.mtrl_checkbox_button_checked_unchecked, theme);
        dVar.f37983a = a10;
        a10.setCallback(dVar.f37975f);
        new d.c(dVar.f37983a.getConstantState());
        this.E = dVar;
        this.F = new C0327a();
        Context context3 = getContext();
        this.f24350t = z0.c.a(this);
        this.f24352w = getSuperButtonTintList();
        setSupportButtonTintList(null);
        int[] iArr = g.E;
        k.a(context3, attributeSet, R.attr.checkboxStyle, 2132018433);
        k.b(context3, attributeSet, iArr, R.attr.checkboxStyle, 2132018433, new int[0]);
        z0 z0Var = new z0(context3, context3.obtainStyledAttributes(attributeSet, iArr, R.attr.checkboxStyle, 2132018433));
        this.u = z0Var.e(2);
        if (this.f24350t != null && bd.b.b(R.attr.isMaterial3Theme, context3, false)) {
            int i10 = z0Var.i(0, 0);
            int i11 = z0Var.i(1, 0);
            if (i10 == J && i11 == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                super.setButtonDrawable((Drawable) null);
                this.f24350t = j.a.a(context3, R.drawable.mtrl_checkbox_button);
                this.f24351v = true;
                if (this.u == null) {
                    this.u = j.a.a(context3, R.drawable.mtrl_checkbox_button_icon);
                }
            }
        }
        this.f24353x = bd.c.b(context3, z0Var, 3);
        this.f24354y = p.c(z0Var.h(4, -1), PorterDuff.Mode.SRC_IN);
        this.f24346p = z0Var.a(10, false);
        this.f24347q = z0Var.a(6, true);
        this.f24348r = z0Var.a(9, false);
        this.f24349s = z0Var.k(8);
        if (z0Var.l(7)) {
            setCheckedState(z0Var.h(7, 0));
        }
        z0Var.n();
        b();
    }

    @NonNull
    private String getButtonStateDescription() {
        int i10 = this.f24355z;
        if (i10 == 1) {
            return getResources().getString(R.string.mtrl_checkbox_state_description_checked);
        }
        if (i10 == 0) {
            return getResources().getString(R.string.mtrl_checkbox_state_description_unchecked);
        }
        return getResources().getString(R.string.mtrl_checkbox_state_description_indeterminate);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f24345i == null) {
            int b9 = rc.a.b(this, R.attr.colorControlActivated);
            int b10 = rc.a.b(this, R.attr.colorError);
            int b11 = rc.a.b(this, R.attr.colorSurface);
            int b12 = rc.a.b(this, R.attr.colorOnSurface);
            this.f24345i = new ColorStateList(I, new int[]{rc.a.d(1.0f, b11, b10), rc.a.d(1.0f, b11, b9), rc.a.d(0.54f, b11, b12), rc.a.d(0.38f, b11, b12), rc.a.d(0.38f, b11, b12)});
        }
        return this.f24345i;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.f24352w;
        if (colorStateList != null) {
            return colorStateList;
        }
        if (super.getButtonTintList() != null) {
            return super.getButtonTintList();
        }
        return getSupportButtonTintList();
    }

    public final void b() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        e eVar;
        Drawable drawable = this.f24350t;
        ColorStateList colorStateList3 = this.f24352w;
        PorterDuff.Mode b9 = z0.b.b(this);
        if (drawable == null) {
            drawable = null;
        } else if (colorStateList3 != null) {
            drawable = drawable.mutate();
            if (b9 != null) {
                a.b.i(drawable, b9);
            }
        }
        this.f24350t = drawable;
        Drawable drawable2 = this.u;
        ColorStateList colorStateList4 = this.f24353x;
        PorterDuff.Mode mode = this.f24354y;
        if (drawable2 == null) {
            drawable2 = null;
        } else if (colorStateList4 != null) {
            drawable2 = drawable2.mutate();
            if (mode != null) {
                a.b.i(drawable2, mode);
            }
        }
        this.u = drawable2;
        if (this.f24351v) {
            z4.d dVar = this.E;
            if (dVar != null) {
                Drawable drawable3 = dVar.f37983a;
                C0327a c0327a = this.F;
                if (drawable3 != null) {
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable3;
                    if (c0327a.f37970a == null) {
                        c0327a.f37970a = new z4.b(c0327a);
                    }
                    animatedVectorDrawable.unregisterAnimationCallback(c0327a.f37970a);
                }
                ArrayList<z4.c> arrayList = dVar.f37974e;
                d.b bVar = dVar.f37971b;
                if (arrayList != null && c0327a != null) {
                    arrayList.remove(c0327a);
                    if (dVar.f37974e.size() == 0 && (eVar = dVar.f37973d) != null) {
                        bVar.f37978b.removeListener(eVar);
                        dVar.f37973d = null;
                    }
                }
                Drawable drawable4 = dVar.f37983a;
                if (drawable4 != null) {
                    AnimatedVectorDrawable animatedVectorDrawable2 = (AnimatedVectorDrawable) drawable4;
                    if (c0327a.f37970a == null) {
                        c0327a.f37970a = new z4.b(c0327a);
                    }
                    animatedVectorDrawable2.registerAnimationCallback(c0327a.f37970a);
                } else if (c0327a != null) {
                    if (dVar.f37974e == null) {
                        dVar.f37974e = new ArrayList<>();
                    }
                    if (!dVar.f37974e.contains(c0327a)) {
                        dVar.f37974e.add(c0327a);
                        if (dVar.f37973d == null) {
                            dVar.f37973d = new e(dVar);
                        }
                        bVar.f37978b.addListener(dVar.f37973d);
                    }
                }
            }
            Drawable drawable5 = this.f24350t;
            if ((drawable5 instanceof AnimatedStateListDrawable) && dVar != null) {
                ((AnimatedStateListDrawable) drawable5).addTransition(R.id.checked, R.id.unchecked, dVar, false);
                ((AnimatedStateListDrawable) this.f24350t).addTransition(R.id.indeterminate, R.id.unchecked, dVar, false);
            }
        }
        Drawable drawable6 = this.f24350t;
        if (drawable6 != null && (colorStateList2 = this.f24352w) != null) {
            a.b.h(drawable6, colorStateList2);
        }
        Drawable drawable7 = this.u;
        if (drawable7 != null && (colorStateList = this.f24353x) != null) {
            a.b.h(drawable7, colorStateList);
        }
        Drawable drawable8 = this.f24350t;
        Drawable drawable9 = this.u;
        if (drawable8 == null) {
            drawable8 = drawable9;
        } else if (drawable9 != null) {
            int intrinsicWidth = drawable9.getIntrinsicWidth();
            if (intrinsicWidth == -1) {
                intrinsicWidth = drawable8.getIntrinsicWidth();
            }
            int intrinsicHeight = drawable9.getIntrinsicHeight();
            if (intrinsicHeight == -1) {
                intrinsicHeight = drawable8.getIntrinsicHeight();
            }
            if (intrinsicWidth > drawable8.getIntrinsicWidth() || intrinsicHeight > drawable8.getIntrinsicHeight()) {
                float f10 = intrinsicWidth / intrinsicHeight;
                if (f10 >= drawable8.getIntrinsicWidth() / drawable8.getIntrinsicHeight()) {
                    int intrinsicWidth2 = drawable8.getIntrinsicWidth();
                    intrinsicHeight = (int) (intrinsicWidth2 / f10);
                    intrinsicWidth = intrinsicWidth2;
                } else {
                    intrinsicHeight = drawable8.getIntrinsicHeight();
                    intrinsicWidth = (int) (f10 * intrinsicHeight);
                }
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable8, drawable9});
            layerDrawable.setLayerSize(1, intrinsicWidth, intrinsicHeight);
            layerDrawable.setLayerGravity(1, 17);
            drawable8 = layerDrawable;
        }
        super.setButtonDrawable(drawable8);
        refreshDrawableState();
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.f24350t;
    }

    public Drawable getButtonIconDrawable() {
        return this.u;
    }

    public ColorStateList getButtonIconTintList() {
        return this.f24353x;
    }

    @NonNull
    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f24354y;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.f24352w;
    }

    public int getCheckedState() {
        return this.f24355z;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.f24349s;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final boolean isChecked() {
        if (this.f24355z == 1) {
            return true;
        }
        return false;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f24346p && this.f24352w == null && this.f24353x == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] copyOf;
        int[] onCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(onCreateDrawableState, G);
        }
        if (this.f24348r) {
            View.mergeDrawableStates(onCreateDrawableState, H);
        }
        int i11 = 0;
        while (true) {
            if (i11 < onCreateDrawableState.length) {
                int i12 = onCreateDrawableState[i11];
                if (i12 == 16842912) {
                    copyOf = onCreateDrawableState;
                    break;
                }
                if (i12 == 0) {
                    copyOf = (int[]) onCreateDrawableState.clone();
                    copyOf[i11] = 16842912;
                    break;
                }
                i11++;
            } else {
                copyOf = Arrays.copyOf(onCreateDrawableState, onCreateDrawableState.length + 1);
                copyOf[onCreateDrawableState.length] = 16842912;
                break;
            }
        }
        this.A = copyOf;
        return onCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable a10;
        int i10;
        if (this.f24347q && TextUtils.isEmpty(getText()) && (a10 = z0.c.a(this)) != null) {
            if (p.b(this)) {
                i10 = -1;
            } else {
                i10 = 1;
            }
            int width = ((getWidth() - a10.getIntrinsicWidth()) / 2) * i10;
            int save = canvas.save();
            canvas.translate(width, 0.0f);
            super.onDraw(canvas);
            canvas.restoreToCount(save);
            if (getBackground() != null) {
                Rect bounds = a10.getBounds();
                a.b.f(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
                return;
            }
            return;
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && this.f24348r) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.f24349s));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof d)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        d dVar = (d) parcelable;
        super.onRestoreInstanceState(dVar.getSuperState());
        setCheckedState(dVar.f24357a);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        d dVar = new d(super.onSaveInstanceState());
        dVar.f24357a = getCheckedState();
        return dVar;
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(int i10) {
        setButtonDrawable(j.a.a(getContext(), i10));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.u = drawable;
        b();
    }

    public void setButtonIconDrawableResource(int i10) {
        setButtonIconDrawable(j.a.a(getContext(), i10));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.f24353x == colorStateList) {
            return;
        }
        this.f24353x = colorStateList;
        b();
    }

    public void setButtonIconTintMode(@NonNull PorterDuff.Mode mode) {
        if (this.f24354y == mode) {
            return;
        }
        this.f24354y = mode;
        b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.f24352w == colorStateList) {
            return;
        }
        this.f24352w = colorStateList;
        b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        b();
    }

    public void setCenterIfNoTextEnabled(boolean z10) {
        this.f24347q = z10;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        setCheckedState(z10 ? 1 : 0);
    }

    public void setCheckedState(int i10) {
        boolean z10;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f24355z != i10) {
            this.f24355z = i10;
            if (i10 == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            super.setChecked(z10);
            refreshDrawableState();
            if (Build.VERSION.SDK_INT >= 30 && this.C == null) {
                super.setStateDescription(getButtonStateDescription());
            }
            if (this.B) {
                return;
            }
            this.B = true;
            LinkedHashSet<b> linkedHashSet = this.f24344f;
            if (linkedHashSet != null) {
                Iterator<b> it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    it.next().a();
                }
            }
            if (this.f24355z != 2 && (onCheckedChangeListener = this.D) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            AutofillManager autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class);
            if (autofillManager != null) {
                autofillManager.notifyValueChanged(this);
            }
            this.B = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.f24349s = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i10) {
        CharSequence charSequence;
        if (i10 != 0) {
            charSequence = getResources().getText(i10);
        } else {
            charSequence = null;
        }
        setErrorAccessibilityLabel(charSequence);
    }

    public void setErrorShown(boolean z10) {
        if (this.f24348r == z10) {
            return;
        }
        this.f24348r = z10;
        refreshDrawableState();
        Iterator<c> it = this.f24343e.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.D = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.C = charSequence;
        if (charSequence == null) {
            if (Build.VERSION.SDK_INT >= 30 && charSequence == null) {
                super.setStateDescription(getButtonStateDescription());
                return;
            }
            return;
        }
        super.setStateDescription(charSequence);
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.f24346p = z10;
        if (z10) {
            z0.b.c(this, getMaterialThemeColorsTintList());
        } else {
            z0.b.c(this, null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.f24350t = drawable;
        this.f24351v = false;
        b();
    }
}
