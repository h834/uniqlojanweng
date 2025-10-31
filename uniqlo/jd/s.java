package jd;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;

/* compiled from: PasswordToggleEndIconDelegate.java */
/* loaded from: classes2.dex */
public final class s extends l {

    /* renamed from: e, reason: collision with root package name */
    public final int f17984e;

    /* renamed from: f, reason: collision with root package name */
    public EditText f17985f;

    /* renamed from: g, reason: collision with root package name */
    public final f4.o f17986g;

    public s(@NonNull com.google.android.material.textfield.a aVar, int i10) {
        super(aVar);
        this.f17984e = R.drawable.design_password_eye;
        this.f17986g = new f4.o(this, 5);
        if (i10 != 0) {
            this.f17984e = i10;
        }
    }

    @Override // jd.l
    public final void b() {
        q();
    }

    @Override // jd.l
    public final int c() {
        return R.string.password_toggle_content_description;
    }

    @Override // jd.l
    public final int d() {
        return this.f17984e;
    }

    @Override // jd.l
    public final View.OnClickListener f() {
        return this.f17986g;
    }

    @Override // jd.l
    public final boolean k() {
        return true;
    }

    @Override // jd.l
    public final boolean l() {
        boolean z10;
        EditText editText = this.f17985f;
        if (editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod)) {
            z10 = true;
        } else {
            z10 = false;
        }
        return !z10;
    }

    @Override // jd.l
    public final void m(EditText editText) {
        this.f17985f = editText;
        q();
    }

    @Override // jd.l
    public final void r() {
        boolean z10;
        EditText editText = this.f17985f;
        if (editText != null && (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            this.f17985f.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    @Override // jd.l
    public final void s() {
        EditText editText = this.f17985f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
