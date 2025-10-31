package ko;

import com.google.android.material.tabs.TabLayout;
import java.util.Locale;
import ko.f0;
import lj.b;

/* compiled from: RankingListTabFragment.kt */
/* loaded from: classes2.dex */
public final class i0 implements b.InterfaceC0295b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f21585a;

    public i0(f0 f0Var) {
        this.f21585a = f0Var;
    }

    @Override // lj.b.InterfaceC0295b
    public final void a(int i10) {
        CharSequence charSequence;
        f0.a aVar = f0.E0;
        f0 f0Var = this.f21585a;
        TabLayout.g g4 = f0Var.z0().D.g(i10);
        if (g4 != null) {
            charSequence = g4.f9522c;
        } else {
            charSequence = null;
        }
        String valueOf = String.valueOf(charSequence);
        Locale locale = Locale.ROOT;
        f0Var.u0().g(f0Var, a2.p.k(locale, "ROOT", valueOf, locale, "toLowerCase(...)"));
    }
}
