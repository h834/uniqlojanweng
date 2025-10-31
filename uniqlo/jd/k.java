package jd;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.annotation.NonNull;
import com.google.android.material.textfield.TextInputLayout;
import com.uniqlo.sg.catalogue.R;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;

/* compiled from: DropdownMenuEndIconDelegate.java */
/* loaded from: classes2.dex */
public final class k extends l {

    /* renamed from: e, reason: collision with root package name */
    public final int f17925e;

    /* renamed from: f, reason: collision with root package name */
    public final int f17926f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final TimeInterpolator f17927g;
    public AutoCompleteTextView h;

    /* renamed from: i, reason: collision with root package name */
    public final f4.g f17928i;

    /* renamed from: j, reason: collision with root package name */
    public final g f17929j;

    /* renamed from: k, reason: collision with root package name */
    public final gl.i f17930k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f17931l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f17932m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f17933n;

    /* renamed from: o, reason: collision with root package name */
    public long f17934o;

    /* renamed from: p, reason: collision with root package name */
    public AccessibilityManager f17935p;

    /* renamed from: q, reason: collision with root package name */
    public ValueAnimator f17936q;

    /* renamed from: r, reason: collision with root package name */
    public ValueAnimator f17937r;

    /* JADX WARN: Type inference failed for: r0v1, types: [jd.g] */
    public k(@NonNull com.google.android.material.textfield.a aVar) {
        super(aVar);
        int i10 = 7;
        this.f17928i = new f4.g(this, i10);
        this.f17929j = new View.OnFocusChangeListener() { // from class: jd.g
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                k kVar = k.this;
                kVar.f17931l = z10;
                kVar.q();
                if (!z10) {
                    kVar.t(false);
                    kVar.f17932m = false;
                }
            }
        };
        this.f17930k = new gl.i(this, i10);
        this.f17934o = Long.MAX_VALUE;
        this.f17926f = yc.j.c(aVar.getContext(), R.attr.motionDurationShort3, 67);
        this.f17925e = yc.j.c(aVar.getContext(), R.attr.motionDurationShort3, 50);
        this.f17927g = yc.j.d(aVar.getContext(), R.attr.motionEasingLinearInterpolator, ec.a.f12767a);
    }

    @Override // jd.l
    public final void a() {
        boolean z10;
        if (this.f17935p.isTouchExplorationEnabled()) {
            if (this.h.getInputType() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 && !this.f17941d.hasFocus()) {
                this.h.dismissDropDown();
            }
        }
        this.h.post(new androidx.activity.e(this, 15));
    }

    @Override // jd.l
    public final int c() {
        return R.string.exposed_dropdown_menu_content_description;
    }

    @Override // jd.l
    public final int d() {
        return R.drawable.mtrl_dropdown_arrow;
    }

    @Override // jd.l
    public final View.OnFocusChangeListener e() {
        return this.f17929j;
    }

    @Override // jd.l
    public final View.OnClickListener f() {
        return this.f17928i;
    }

    @Override // jd.l
    public final w0.d h() {
        return this.f17930k;
    }

    @Override // jd.l
    public final boolean i(int i10) {
        if (i10 != 0) {
            return true;
        }
        return false;
    }

    @Override // jd.l
    public final boolean j() {
        return this.f17931l;
    }

    @Override // jd.l
    public final boolean l() {
        return this.f17933n;
    }

    @Override // jd.l
    public final void m(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            this.h = autoCompleteTextView;
            boolean z10 = false;
            autoCompleteTextView.setOnTouchListener(new h(this, 0));
            this.h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: jd.i
                @Override // android.widget.AutoCompleteTextView.OnDismissListener
                public final void onDismiss() {
                    k kVar = k.this;
                    kVar.f17932m = true;
                    kVar.f17934o = System.currentTimeMillis();
                    kVar.t(false);
                }
            });
            this.h.setThreshold(0);
            TextInputLayout textInputLayout = this.f17938a;
            textInputLayout.setErrorIconDrawable((Drawable) null);
            if (editText.getInputType() != 0) {
                z10 = true;
            }
            if (!z10 && this.f17935p.isTouchExplorationEnabled()) {
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                e0.d.s(this.f17941d, 2);
            }
            textInputLayout.setEndIconVisible(true);
            return;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    @Override // jd.l
    public final void n(@NonNull w0.f fVar) {
        boolean z10;
        if (this.h.getInputType() != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            fVar.i(Spinner.class.getName());
        }
        AccessibilityNodeInfo accessibilityNodeInfo = fVar.f33709a;
        if (accessibilityNodeInfo.isShowingHintText()) {
            accessibilityNodeInfo.setHintText(null);
        }
    }

    @Override // jd.l
    public final void o(@NonNull AccessibilityEvent accessibilityEvent) {
        boolean z10;
        if (this.f17935p.isEnabled()) {
            boolean z11 = false;
            if (this.h.getInputType() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                if (accessibilityEvent.getEventType() == 32768 && this.f17933n && !this.h.isPopupShowing()) {
                    z11 = true;
                }
                if (accessibilityEvent.getEventType() == 1 || z11) {
                    u();
                    this.f17932m = true;
                    this.f17934o = System.currentTimeMillis();
                }
            }
        }
    }

    @Override // jd.l
    public final void r() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.f17927g;
        ofFloat.setInterpolator(timeInterpolator);
        ofFloat.setDuration(this.f17926f);
        int i10 = 1;
        ofFloat.addUpdateListener(new f4.b(this, i10));
        this.f17937r = ofFloat;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat2.setInterpolator(timeInterpolator);
        ofFloat2.setDuration(this.f17925e);
        ofFloat2.addUpdateListener(new f4.b(this, i10));
        this.f17936q = ofFloat2;
        ofFloat2.addListener(new j(this));
        this.f17935p = (AccessibilityManager) this.f17940c.getSystemService("accessibility");
    }

    @Override // jd.l
    public final void s() {
        AutoCompleteTextView autoCompleteTextView = this.h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            this.h.setOnDismissListener(null);
        }
    }

    public final void t(boolean z10) {
        if (this.f17933n != z10) {
            this.f17933n = z10;
            this.f17937r.cancel();
            this.f17936q.start();
        }
    }

    public final void u() {
        boolean z10;
        if (this.h == null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis() - this.f17934o;
        if (currentTimeMillis >= 0 && currentTimeMillis <= 300) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            this.f17932m = false;
        }
        if (!this.f17932m) {
            t(!this.f17933n);
            if (this.f17933n) {
                this.h.requestFocus();
                this.h.showDropDown();
                return;
            } else {
                this.h.dismissDropDown();
                return;
            }
        }
        this.f17932m = false;
    }
}
