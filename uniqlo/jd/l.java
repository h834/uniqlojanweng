package jd;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import androidx.annotation.NonNull;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

/* compiled from: EndIconDelegate.java */
/* loaded from: classes2.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    public final TextInputLayout f17938a;

    /* renamed from: b, reason: collision with root package name */
    public final com.google.android.material.textfield.a f17939b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f17940c;

    /* renamed from: d, reason: collision with root package name */
    public final CheckableImageButton f17941d;

    public l(@NonNull com.google.android.material.textfield.a aVar) {
        this.f17938a = aVar.f9599a;
        this.f17939b = aVar;
        this.f17940c = aVar.getContext();
        this.f17941d = aVar.f9605i;
    }

    public int c() {
        return 0;
    }

    public int d() {
        return 0;
    }

    public View.OnFocusChangeListener e() {
        return null;
    }

    public View.OnClickListener f() {
        return null;
    }

    public View.OnFocusChangeListener g() {
        return null;
    }

    public w0.d h() {
        return null;
    }

    public boolean i(int i10) {
        return true;
    }

    public boolean j() {
        return false;
    }

    public boolean k() {
        return this instanceof k;
    }

    public boolean l() {
        return false;
    }

    public final void q() {
        this.f17939b.f(false);
    }

    public void a() {
    }

    public void b() {
    }

    public void r() {
    }

    public void s() {
    }

    public void m(EditText editText) {
    }

    public void n(@NonNull w0.f fVar) {
    }

    public void o(@NonNull AccessibilityEvent accessibilityEvent) {
    }

    public void p(boolean z10) {
    }
}
