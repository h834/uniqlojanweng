package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;

/* loaded from: classes.dex */
public class AppCompatRadioButton extends RadioButton implements z0.l {

    /* renamed from: a, reason: collision with root package name */
    public final h f2356a;

    /* renamed from: b, reason: collision with root package name */
    public final e f2357b;

    /* renamed from: c, reason: collision with root package name */
    public final x f2358c;

    /* renamed from: d, reason: collision with root package name */
    public l f2359d;

    public AppCompatRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @NonNull
    private l getEmojiTextViewHelper() {
        if (this.f2359d == null) {
            this.f2359d = new l(this);
        }
        return this.f2359d;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.f2357b;
        if (eVar != null) {
            eVar.a();
        }
        x xVar = this.f2358c;
        if (xVar != null) {
            xVar.b();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        h hVar = this.f2356a;
        if (hVar != null) {
            hVar.getClass();
        }
        return compoundPaddingLeft;
    }

    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.f2357b;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.f2357b;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    @Override // z0.l
    public ColorStateList getSupportButtonTintList() {
        h hVar = this.f2356a;
        if (hVar != null) {
            return hVar.f2577b;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        h hVar = this.f2356a;
        if (hVar != null) {
            return hVar.f2578c;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f2358c.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f2358c.e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().c(z10);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        e eVar = this.f2357b;
        if (eVar != null) {
            eVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        e eVar = this.f2357b;
        if (eVar != null) {
            eVar.f(i10);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        h hVar = this.f2356a;
        if (hVar != null) {
            if (hVar.f2581f) {
                hVar.f2581f = false;
            } else {
                hVar.f2581f = true;
                hVar.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        x xVar = this.f2358c;
        if (xVar != null) {
            xVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        x xVar = this.f2358c;
        if (xVar != null) {
            xVar.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().d(z10);
    }

    @Override // android.widget.TextView
    public void setFilters(@NonNull InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.f2357b;
        if (eVar != null) {
            eVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.f2357b;
        if (eVar != null) {
            eVar.i(mode);
        }
    }

    @Override // z0.l
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        h hVar = this.f2356a;
        if (hVar != null) {
            hVar.f2577b = colorStateList;
            hVar.f2579d = true;
            hVar.a();
        }
    }

    @Override // z0.l
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        h hVar = this.f2356a;
        if (hVar != null) {
            hVar.f2578c = mode;
            hVar.f2580e = true;
            hVar.a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        x xVar = this.f2358c;
        xVar.i(colorStateList);
        xVar.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        x xVar = this.f2358c;
        xVar.j(mode);
        xVar.b();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatRadioButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, R.attr.radioButtonStyle);
        w0.a(context);
        u0.a(this, getContext());
        h hVar = new h(this);
        this.f2356a = hVar;
        hVar.b(attributeSet, R.attr.radioButtonStyle);
        e eVar = new e(this);
        this.f2357b = eVar;
        eVar.d(attributeSet, R.attr.radioButtonStyle);
        x xVar = new x(this);
        this.f2358c = xVar;
        xVar.f(attributeSet, R.attr.radioButtonStyle);
        getEmojiTextViewHelper().b(attributeSet, R.attr.radioButtonStyle);
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i10) {
        setButtonDrawable(j.a.a(getContext(), i10));
    }
}
