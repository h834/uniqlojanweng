package zn;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import ij.en;
import java.io.Serializable;
import jj.ie0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ms.z;
import org.jetbrains.annotations.NotNull;

/* compiled from: OnboardingFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class t extends Fragment implements ie0 {

    /* renamed from: i0, reason: collision with root package name */
    @NotNull
    public static final a f39171i0;

    /* renamed from: j0, reason: collision with root package name */
    public static final /* synthetic */ ts.h<Object>[] f39172j0;

    /* renamed from: f0, reason: collision with root package name */
    @NotNull
    public final an.i f39173f0 = an.j.a(this);

    @NotNull
    public final xq.a g0 = new xq.a();

    /* renamed from: h0, reason: collision with root package name */
    public boolean f39174h0;

    /* compiled from: OnboardingFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    static {
        ms.l lVar = new ms.l(t.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentOnboardingBinding;");
        z.f23717a.getClass();
        f39172j0 = new ts.h[]{lVar};
        f39171i0 = new a();
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = en.G;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        Serializable serializable = null;
        en enVar = (en) v.Y(inflater, R.layout.fragment_onboarding, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(enVar, "inflate(...)");
        this.f39173f0.b(this, f39172j0[0], enVar);
        en s02 = s0();
        Bundle bundle2 = this.f3302i;
        if (bundle2 != null) {
            serializable = bundle2.getSerializable("onboarding");
        }
        Intrinsics.d(serializable, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.screen.onboarding.Onboarding");
        s02.n0((ol.m) serializable);
        return s0().f15082e;
    }

    @Override // androidx.fragment.app.Fragment
    public final void N() {
        this.g0.d();
        this.M = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void X() {
        this.M = true;
        if (this.f39174h0) {
            s0().C.h();
            this.f39174h0 = false;
        }
    }

    public final en s0() {
        return (en) this.f39173f0.a(this, f39172j0[0]);
    }
}
