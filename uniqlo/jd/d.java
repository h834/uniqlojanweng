package jd;

import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;

/* compiled from: ClearTextEndIconDelegate.java */
/* loaded from: classes2.dex */
public final class d extends l {

    /* renamed from: e, reason: collision with root package name */
    public final int f17911e;

    /* renamed from: f, reason: collision with root package name */
    public final int f17912f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final TimeInterpolator f17913g;

    @NonNull
    public final TimeInterpolator h;

    /* renamed from: i, reason: collision with root package name */
    public EditText f17914i;

    /* renamed from: j, reason: collision with root package name */
    public final f4.e f17915j;

    /* renamed from: k, reason: collision with root package name */
    public final a f17916k;

    /* renamed from: l, reason: collision with root package name */
    public AnimatorSet f17917l;

    /* renamed from: m, reason: collision with root package name */
    public ValueAnimator f17918m;

    /* JADX WARN: Type inference failed for: r0v1, types: [jd.a] */
    public d(@NonNull com.google.android.material.textfield.a aVar) {
        super(aVar);
        this.f17915j = new f4.e(this, 5);
        this.f17916k = new View.OnFocusChangeListener() { // from class: jd.a
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                d dVar = d.this;
                dVar.t(dVar.u());
            }
        };
        this.f17911e = yc.j.c(aVar.getContext(), R.attr.motionDurationShort3, 100);
        this.f17912f = yc.j.c(aVar.getContext(), R.attr.motionDurationShort3, 150);
        this.f17913g = yc.j.d(aVar.getContext(), R.attr.motionEasingLinearInterpolator, ec.a.f12767a);
        this.h = yc.j.d(aVar.getContext(), R.attr.motionEasingEmphasizedInterpolator, ec.a.f12770d);
    }

    @Override // jd.l
    public final void a() {
        if (this.f17939b.f9613x != null) {
            return;
        }
        t(u());
    }

    @Override // jd.l
    public final int c() {
        return R.string.clear_text_end_icon_content_description;
    }

    @Override // jd.l
    public final int d() {
        return R.drawable.mtrl_ic_cancel;
    }

    @Override // jd.l
    public final View.OnFocusChangeListener e() {
        return this.f17916k;
    }

    @Override // jd.l
    public final View.OnClickListener f() {
        return this.f17915j;
    }

    @Override // jd.l
    public final View.OnFocusChangeListener g() {
        return this.f17916k;
    }

    @Override // jd.l
    public final void m(EditText editText) {
        this.f17914i = editText;
        this.f17938a.setEndIconVisible(u());
    }

    @Override // jd.l
    public final void p(boolean z10) {
        if (this.f17939b.f9613x == null) {
            return;
        }
        t(z10);
    }

    @Override // jd.l
    public final void r() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        ofFloat.setInterpolator(this.h);
        ofFloat.setDuration(this.f17912f);
        ofFloat.addUpdateListener(new f4.k(this, 2));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.f17913g;
        ofFloat2.setInterpolator(timeInterpolator);
        int i10 = this.f17911e;
        ofFloat2.setDuration(i10);
        ofFloat2.addUpdateListener(new f4.l(this, 1));
        AnimatorSet animatorSet = new AnimatorSet();
        this.f17917l = animatorSet;
        animatorSet.playTogether(ofFloat, ofFloat2);
        this.f17917l.addListener(new b(this));
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat3.setInterpolator(timeInterpolator);
        ofFloat3.setDuration(i10);
        ofFloat3.addUpdateListener(new f4.l(this, 1));
        this.f17918m = ofFloat3;
        ofFloat3.addListener(new c(this));
    }

    @Override // jd.l
    public final void s() {
        EditText editText = this.f17914i;
        if (editText != null) {
            editText.post(new androidx.activity.n(this, 10));
        }
    }

    public final void t(boolean z10) {
        boolean z11;
        if (this.f17939b.d() == z10) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z10 && !this.f17917l.isRunning()) {
            this.f17918m.cancel();
            this.f17917l.start();
            if (z11) {
                this.f17917l.end();
                return;
            }
            return;
        }
        if (!z10) {
            this.f17917l.cancel();
            this.f17918m.start();
            if (z11) {
                this.f17918m.end();
            }
        }
    }

    public final boolean u() {
        EditText editText = this.f17914i;
        if (editText != null && ((editText.hasFocus() || this.f17941d.hasFocus()) && this.f17914i.getText().length() > 0)) {
            return true;
        }
        return false;
    }
}
