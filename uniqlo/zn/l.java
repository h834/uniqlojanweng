package zn;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.v;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import ij.an;
import java.io.Serializable;
import jj.ie0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ms.z;
import org.jetbrains.annotations.NotNull;

/* compiled from: NewOnboardingPushNotificationFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class l extends Fragment implements ie0 {

    /* renamed from: i0, reason: collision with root package name */
    @NotNull
    public static final a f39157i0;

    /* renamed from: j0, reason: collision with root package name */
    public static final /* synthetic */ ts.h<Object>[] f39158j0;

    /* renamed from: f0, reason: collision with root package name */
    public r0.b f39159f0;

    @NotNull
    public final an.i g0 = an.j.a(this);

    /* renamed from: h0, reason: collision with root package name */
    public ol.e f39160h0;

    /* compiled from: NewOnboardingPushNotificationFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    static {
        ms.l lVar = new ms.l(l.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentNewOnboardingPushNotificationBinding;");
        z.f23717a.getClass();
        f39158j0 = new ts.h[]{lVar};
        f39157i0 = new a();
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f39159f0;
        if (bVar != null) {
            v f02 = f0();
            this.f39160h0 = (ol.e) a2.p.e(f02, "requireActivity(...)", f02, bVar, ol.e.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Serializable serializable;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = an.G;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        an anVar = (an) h1.v.Y(inflater, R.layout.fragment_new_onboarding_push_notification, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(anVar, "inflate(...)");
        ts.h<?>[] hVarArr = f39158j0;
        ts.h<?> hVar = hVarArr[0];
        an.i iVar = this.g0;
        iVar.b(this, hVar, anVar);
        an anVar2 = (an) iVar.a(this, hVarArr[0]);
        Bundle bundle2 = this.f3302i;
        if (bundle2 != null) {
            serializable = bundle2.getSerializable("onboarding");
        } else {
            serializable = null;
        }
        Intrinsics.d(serializable, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.screen.onboarding.NewOnboarding");
        anVar2.n0((ol.a) serializable);
        an anVar3 = (an) iVar.a(this, hVarArr[0]);
        ol.e eVar = this.f39160h0;
        if (eVar != null) {
            anVar3.o0(eVar);
            View view = ((an) iVar.a(this, hVarArr[0])).f15082e;
            Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
            return view;
        }
        Intrinsics.k("newOnboardingViewModel");
        throw null;
    }
}
