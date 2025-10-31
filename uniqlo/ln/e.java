package ln;

import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import ij.ql;

/* compiled from: ChildCategoryFragment.kt */
/* loaded from: classes2.dex */
public final class e extends ViewPager2.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ql f22625a;

    public e(ql qlVar) {
        this.f22625a = qlVar;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.e
    public final void c(int i10) {
        TabLayout tabLayout = this.f22625a.C;
        tabLayout.k(tabLayout.g(i10), true);
    }
}
