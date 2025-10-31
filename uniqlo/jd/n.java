package jd;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.textfield.TextInputLayout;
import com.uniqlo.sg.catalogue.R;
import java.util.ArrayList;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;

/* compiled from: IndicatorViewController.java */
/* loaded from: classes2.dex */
public final class n {
    public ColorStateList A;
    public Typeface B;

    /* renamed from: a, reason: collision with root package name */
    public final int f17942a;

    /* renamed from: b, reason: collision with root package name */
    public final int f17943b;

    /* renamed from: c, reason: collision with root package name */
    public final int f17944c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final TimeInterpolator f17945d;

    /* renamed from: e, reason: collision with root package name */
    @NonNull
    public final TimeInterpolator f17946e;

    /* renamed from: f, reason: collision with root package name */
    @NonNull
    public final TimeInterpolator f17947f;

    /* renamed from: g, reason: collision with root package name */
    public final Context f17948g;

    @NonNull
    public final TextInputLayout h;

    /* renamed from: i, reason: collision with root package name */
    public LinearLayout f17949i;

    /* renamed from: j, reason: collision with root package name */
    public int f17950j;

    /* renamed from: k, reason: collision with root package name */
    public FrameLayout f17951k;

    /* renamed from: l, reason: collision with root package name */
    public Animator f17952l;

    /* renamed from: m, reason: collision with root package name */
    public final float f17953m;

    /* renamed from: n, reason: collision with root package name */
    public int f17954n;

    /* renamed from: o, reason: collision with root package name */
    public int f17955o;

    /* renamed from: p, reason: collision with root package name */
    public CharSequence f17956p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f17957q;

    /* renamed from: r, reason: collision with root package name */
    public AppCompatTextView f17958r;

    /* renamed from: s, reason: collision with root package name */
    public CharSequence f17959s;

    /* renamed from: t, reason: collision with root package name */
    public int f17960t;
    public int u;

    /* renamed from: v, reason: collision with root package name */
    public ColorStateList f17961v;

    /* renamed from: w, reason: collision with root package name */
    public CharSequence f17962w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f17963x;

    /* renamed from: y, reason: collision with root package name */
    public AppCompatTextView f17964y;

    /* renamed from: z, reason: collision with root package name */
    public int f17965z;

    /* compiled from: IndicatorViewController.java */
    /* loaded from: classes2.dex */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f17966a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ TextView f17967b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f17968c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ TextView f17969d;

        public a(int i10, TextView textView, int i11, TextView textView2) {
            this.f17966a = i10;
            this.f17967b = textView;
            this.f17968c = i11;
            this.f17969d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            AppCompatTextView appCompatTextView;
            int i10 = this.f17966a;
            n nVar = n.this;
            nVar.f17954n = i10;
            nVar.f17952l = null;
            TextView textView = this.f17967b;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.f17968c == 1 && (appCompatTextView = nVar.f17958r) != null) {
                    appCompatTextView.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.f17969d;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                textView2.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            TextView textView = this.f17969d;
            if (textView != null) {
                textView.setVisibility(0);
                textView.setAlpha(0.0f);
            }
        }
    }

    public n(@NonNull TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f17948g = context;
        this.h = textInputLayout;
        this.f17953m = context.getResources().getDimensionPixelSize(R.dimen.design_textinput_caption_translate_y);
        this.f17942a = yc.j.c(context, R.attr.motionDurationShort4, 217);
        this.f17943b = yc.j.c(context, R.attr.motionDurationMedium4, 167);
        this.f17944c = yc.j.c(context, R.attr.motionDurationShort4, 167);
        this.f17945d = yc.j.d(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, ec.a.f12770d);
        LinearInterpolator linearInterpolator = ec.a.f12767a;
        this.f17946e = yc.j.d(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, linearInterpolator);
        this.f17947f = yc.j.d(context, R.attr.motionEasingLinearInterpolator, linearInterpolator);
    }

    public final void a(TextView textView, int i10) {
        boolean z10;
        if (this.f17949i == null && this.f17951k == null) {
            Context context = this.f17948g;
            LinearLayout linearLayout = new LinearLayout(context);
            this.f17949i = linearLayout;
            linearLayout.setOrientation(0);
            LinearLayout linearLayout2 = this.f17949i;
            TextInputLayout textInputLayout = this.h;
            textInputLayout.addView(linearLayout2, -1, -2);
            this.f17951k = new FrameLayout(context);
            this.f17949i.addView(this.f17951k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (textInputLayout.getEditText() != null) {
                b();
            }
        }
        if (i10 != 0 && i10 != 1) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            this.f17951k.setVisibility(0);
            this.f17951k.addView(textView);
        } else {
            this.f17949i.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f17949i.setVisibility(0);
        this.f17950j++;
    }

    public final void b() {
        boolean z10;
        LinearLayout linearLayout = this.f17949i;
        TextInputLayout textInputLayout = this.h;
        if (linearLayout != null && textInputLayout.getEditText() != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            EditText editText = textInputLayout.getEditText();
            Context context = this.f17948g;
            boolean d5 = bd.c.d(context);
            LinearLayout linearLayout2 = this.f17949i;
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            int f10 = e0.e.f(editText);
            if (d5) {
                f10 = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
            }
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_default_padding_top);
            if (d5) {
                dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_top);
            }
            int e10 = e0.e.e(editText);
            if (d5) {
                e10 = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
            }
            e0.e.k(linearLayout2, f10, dimensionPixelSize, e10, 0);
        }
    }

    public final void c() {
        Animator animator = this.f17952l;
        if (animator != null) {
            animator.cancel();
        }
    }

    public final void d(@NonNull ArrayList arrayList, boolean z10, TextView textView, int i10, int i11, int i12) {
        boolean z11;
        boolean z12;
        float f10;
        int i13;
        TimeInterpolator timeInterpolator;
        boolean z13;
        if (textView != null && z10) {
            if (i10 != i12 && i10 != i11) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (z11) {
                if (i12 == i10) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (z12) {
                    f10 = 1.0f;
                } else {
                    f10 = 0.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, f10);
                int i14 = this.f17944c;
                if (z12) {
                    i13 = this.f17943b;
                } else {
                    i13 = i14;
                }
                ofFloat.setDuration(i13);
                if (z12) {
                    timeInterpolator = this.f17946e;
                } else {
                    timeInterpolator = this.f17947f;
                }
                ofFloat.setInterpolator(timeInterpolator);
                if (i10 == i12 && i11 != 0) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (z13) {
                    ofFloat.setStartDelay(i14);
                }
                arrayList.add(ofFloat);
                if (i12 == i10 && i11 != 0) {
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.f17953m, 0.0f);
                    ofFloat2.setDuration(this.f17942a);
                    ofFloat2.setInterpolator(this.f17945d);
                    ofFloat2.setStartDelay(i14);
                    arrayList.add(ofFloat2);
                }
            }
        }
    }

    public final TextView e(int i10) {
        if (i10 != 1) {
            if (i10 != 2) {
                return null;
            }
            return this.f17964y;
        }
        return this.f17958r;
    }

    public final void f() {
        this.f17956p = null;
        c();
        if (this.f17954n == 1) {
            if (this.f17963x && !TextUtils.isEmpty(this.f17962w)) {
                this.f17955o = 2;
            } else {
                this.f17955o = 0;
            }
        }
        i(this.f17954n, this.f17955o, h(this.f17958r, ""));
    }

    public final void g(TextView textView, int i10) {
        FrameLayout frameLayout;
        LinearLayout linearLayout = this.f17949i;
        if (linearLayout == null) {
            return;
        }
        boolean z10 = true;
        if (i10 != 0 && i10 != 1) {
            z10 = false;
        }
        if (z10 && (frameLayout = this.f17951k) != null) {
            frameLayout.removeView(textView);
        } else {
            linearLayout.removeView(textView);
        }
        int i11 = this.f17950j - 1;
        this.f17950j = i11;
        LinearLayout linearLayout2 = this.f17949i;
        if (i11 == 0) {
            linearLayout2.setVisibility(8);
        }
    }

    public final boolean h(TextView textView, @NonNull CharSequence charSequence) {
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        TextInputLayout textInputLayout = this.h;
        if (e0.g.c(textInputLayout) && textInputLayout.isEnabled() && (this.f17955o != this.f17954n || textView == null || !TextUtils.equals(textView.getText(), charSequence))) {
            return true;
        }
        return false;
    }

    public final void i(int i10, int i11, boolean z10) {
        TextView e10;
        TextView e11;
        if (i10 == i11) {
            return;
        }
        if (z10) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f17952l = animatorSet;
            ArrayList arrayList = new ArrayList();
            d(arrayList, this.f17963x, this.f17964y, 2, i10, i11);
            d(arrayList, this.f17957q, this.f17958r, 1, i10, i11);
            ec.b.a(animatorSet, arrayList);
            animatorSet.addListener(new a(i11, e(i10), i10, e(i11)));
            animatorSet.start();
        } else if (i10 != i11) {
            if (i11 != 0 && (e11 = e(i11)) != null) {
                e11.setVisibility(0);
                e11.setAlpha(1.0f);
            }
            if (i10 != 0 && (e10 = e(i10)) != null) {
                e10.setVisibility(4);
                if (i10 == 1) {
                    e10.setText((CharSequence) null);
                }
            }
            this.f17954n = i11;
        }
        TextInputLayout textInputLayout = this.h;
        textInputLayout.r();
        textInputLayout.u(z10, false);
        textInputLayout.x();
    }
}
