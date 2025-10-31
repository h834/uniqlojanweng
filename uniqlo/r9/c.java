package r9;

import android.animation.Animator;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import androidx.appcompat.widget.d1;
import androidx.databinding.DataBinderMapperImpl;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import i9.a2;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r9.i;

/* compiled from: OnboardingContentFragment.kt */
@Metadata
/* loaded from: classes.dex */
public final class c extends g9.a {

    /* renamed from: k0, reason: collision with root package name */
    public static final /* synthetic */ int f29495k0 = 0;
    public boolean g0;

    /* renamed from: h0, reason: collision with root package name */
    public d f29496h0;

    /* renamed from: i0, reason: collision with root package name */
    public a2 f29497i0;

    /* renamed from: j0, reason: collision with root package name */
    @NotNull
    public final xq.a f29498j0 = new xq.a();

    /* compiled from: OnboardingContentFragment.kt */
    /* loaded from: classes.dex */
    public static final class a extends ms.j implements Function1<y9.g, Unit> {
        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.g gVar) {
            c cVar = c.this;
            a2 a2Var = cVar.f29497i0;
            if (a2Var != null) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation.setDuration(800L);
                alphaAnimation.setFillAfter(true);
                a2Var.E.startAnimation(alphaAnimation);
                d dVar = cVar.f29496h0;
                if (dVar != null) {
                    dVar.f29507s.s(true);
                    a2 a2Var2 = cVar.f29497i0;
                    if (a2Var2 != null) {
                        AlphaAnimation alphaAnimation2 = new AlphaAnimation(0.0f, 1.0f);
                        alphaAnimation2.setDuration(1000L);
                        alphaAnimation2.setFillAfter(true);
                        a2Var2.G.startAnimation(alphaAnimation2);
                        return Unit.f21786a;
                    }
                    Intrinsics.k("binding");
                    throw null;
                }
                Intrinsics.k("viewModel");
                throw null;
            }
            Intrinsics.k("binding");
            throw null;
        }
    }

    /* compiled from: OnboardingContentFragment.kt */
    /* loaded from: classes.dex */
    public static final class b extends ms.j implements Function1<y9.g, Unit> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.g gVar) {
            o9.s sVar;
            int i10 = c.f29495k0;
            c cVar = c.this;
            v0.h f02 = cVar.f0();
            if (f02 instanceof o9.s) {
                sVar = (o9.s) f02;
            } else {
                sVar = null;
            }
            if (sVar != null) {
                int j10 = sVar.j();
                String url = cVar.y(R.string.lib_payment_onboarding_terms_of_use_web_url);
                Intrinsics.checkNotNullExpressionValue(url, "getString(...)");
                String title = cVar.y(R.string.text_uqpay_termsof_use);
                Intrinsics.checkNotNullExpressionValue(title, "getString(...)");
                androidx.fragment.app.h0 supportFragmentManager = cVar.f0().getSupportFragmentManager();
                supportFragmentManager.getClass();
                androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(title, "title");
                o9.u uVar = new o9.u();
                Bundle bundle = new Bundle(3);
                bundle.putString("url", url);
                bundle.putString("title", title);
                bundle.putBoolean("show_onboarding_start_button", false);
                uVar.k0(bundle);
                aVar.e(j10, uVar, null);
                aVar.c(null);
                aVar.g();
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: OnboardingContentFragment.kt */
    /* renamed from: r9.c$c, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0407c implements Animator.AnimatorListener {
        public C0407c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(@NotNull Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(@NotNull Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            new Handler().postDelayed(new androidx.activity.l(c.this, 14), 5000L);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(@NotNull Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(@NotNull Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        d dVar = (d) new r0(this).a(d.class);
        this.f29496h0 = dVar;
        i.b listener = null;
        if (dVar != null) {
            Bundle bundle = this.f3302i;
            if (bundle != null) {
                listener = (i.b) bundle.getParcelable("onPageEndListener");
            }
            if (listener != null) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                dVar.f29504p = listener;
                return;
            }
            throw new IllegalStateException("Required value was null.".toString());
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void K(Bundle bundle) {
        super.K(bundle);
        d dVar = this.f29496h0;
        if (dVar != null) {
            hr.h0 r10 = dVar.f29505q.r(vq.b.a());
            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
            cr.k h = or.c.h(r10, null, null, new a(), 3);
            xq.a aVar = this.f29498j0;
            or.a.a(h, aVar);
            d dVar2 = this.f29496h0;
            if (dVar2 != null) {
                hr.h0 r11 = dVar2.f29506r.r(vq.b.a());
                Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                or.a.a(or.c.h(r11, null, null, new b(), 3), aVar);
                return;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = a2.J;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        a2 a2Var = (a2) h1.v.Y(inflater, R.layout.lib_payment_fragment_onboarding_content, viewGroup, false, null);
        Intrinsics.c(a2Var);
        this.f29497i0 = a2Var;
        a2Var.n0(t0());
        d dVar = this.f29496h0;
        if (dVar != null) {
            a2Var.o0(dVar);
            a2 a2Var2 = this.f29497i0;
            if (a2Var2 != null) {
                a2Var2.C.f7660p.f32081c.addListener(new C0407c());
                return a2Var.f15082e;
            }
            Intrinsics.k("binding");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void N() {
        this.f29498j0.d();
        this.M = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void X() {
        this.M = true;
        if (this.g0) {
            u0();
            this.g0 = false;
        }
    }

    public final r9.b t0() {
        Serializable serializable;
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            serializable = bundle.getSerializable("onboarding");
        } else {
            serializable = null;
        }
        Intrinsics.d(serializable, "null cannot be cast to non-null type com.fastretailing.uqpay.screens.onboarding.Onboarding");
        return (r9.b) serializable;
    }

    public final void u0() {
        a2 a2Var = this.f29497i0;
        if (a2Var != null) {
            a2Var.C.h();
            if (t0().isLastPage()) {
                d dVar = this.f29496h0;
                if (dVar != null) {
                    if (!dVar.f29508t.f15069b) {
                        new Handler().postDelayed(new d1(this, 15), 0L);
                        return;
                    }
                    return;
                }
                Intrinsics.k("viewModel");
                throw null;
            }
            return;
        }
        Intrinsics.k("binding");
        throw null;
    }
}
