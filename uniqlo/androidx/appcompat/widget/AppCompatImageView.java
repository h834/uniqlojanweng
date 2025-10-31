package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public class AppCompatImageView extends ImageView {

    /* renamed from: a, reason: collision with root package name */
    public final e f2353a;

    /* renamed from: b, reason: collision with root package name */
    public final n f2354b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f2355c;

    public AppCompatImageView() {
        throw null;
    }

    public AppCompatImageView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.f2353a;
        if (eVar != null) {
            eVar.a();
        }
        n nVar = this.f2354b;
        if (nVar != null) {
            nVar.a();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.f2353a;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.f2353a;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        x0 x0Var;
        n nVar = this.f2354b;
        if (nVar == null || (x0Var = nVar.f2658b) == null) {
            return null;
        }
        return x0Var.f2750a;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        x0 x0Var;
        n nVar = this.f2354b;
        if (nVar == null || (x0Var = nVar.f2658b) == null) {
            return null;
        }
        return x0Var.f2751b;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        if ((!(this.f2354b.f2657a.getBackground() instanceof RippleDrawable)) && super.hasOverlappingRendering()) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        e eVar = this.f2353a;
        if (eVar != null) {
            eVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        e eVar = this.f2353a;
        if (eVar != null) {
            eVar.f(i10);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        n nVar = this.f2354b;
        if (nVar != null) {
            nVar.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        n nVar = this.f2354b;
        if (nVar != null && drawable != null && !this.f2355c) {
            nVar.f2659c = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (nVar != null) {
            nVar.a();
            if (!this.f2355c) {
                ImageView imageView = nVar.f2657a;
                if (imageView.getDrawable() != null) {
                    imageView.getDrawable().setLevel(nVar.f2659c);
                }
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i10) {
        super.setImageLevel(i10);
        this.f2355c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i10) {
        n nVar = this.f2354b;
        if (nVar != null) {
            nVar.c(i10);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        n nVar = this.f2354b;
        if (nVar != null) {
            nVar.a();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.f2353a;
        if (eVar != null) {
            eVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.f2353a;
        if (eVar != null) {
            eVar.i(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        n nVar = this.f2354b;
        if (nVar != null) {
            if (nVar.f2658b == null) {
                nVar.f2658b = new x0();
            }
            x0 x0Var = nVar.f2658b;
            x0Var.f2750a = colorStateList;
            x0Var.f2753d = true;
            nVar.a();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        n nVar = this.f2354b;
        if (nVar != null) {
            if (nVar.f2658b == null) {
                nVar.f2658b = new x0();
            }
            x0 x0Var = nVar.f2658b;
            x0Var.f2751b = mode;
            x0Var.f2752c = true;
            nVar.a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatImageView(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        w0.a(context);
        this.f2355c = false;
        u0.a(this, getContext());
        e eVar = new e(this);
        this.f2353a = eVar;
        eVar.d(attributeSet, i10);
        n nVar = new n(this);
        this.f2354b = nVar;
        nVar.b(attributeSet, i10);
    }
}
