package t2;

import android.view.View;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.fragment.app.v;
import androidx.media3.exoplayer.source.j;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity;
import com.uniqlo.ja.catalogue.view.mobile.home.c;
import ij.cq;
import ij.ms;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ms.x;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class m implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31434a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f31435b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f31436c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f31437d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f31438e;

    public /* synthetic */ m(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.f31434a = i10;
        this.f31435b = obj;
        this.f31436c = obj2;
        this.f31437d = obj3;
        this.f31438e = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f31434a;
        Object obj = this.f31438e;
        Object obj2 = this.f31437d;
        Object obj3 = this.f31436c;
        Object obj4 = this.f31435b;
        switch (i10) {
            case 0:
                j.a aVar = (j.a) obj4;
                ((androidx.media3.exoplayer.source.j) obj3).f0(aVar.f5058a, aVar.f5059b, (j) obj2, (k) obj);
                return;
            case 1:
                wn.a this$0 = (wn.a) obj4;
                View wishlistView = (View) obj3;
                HashMap toolTipTypeBooleanHashMap = (HashMap) obj2;
                String selectedGenderName = (String) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(wishlistView, "$wishlistView");
                Intrinsics.checkNotNullParameter(toolTipTypeBooleanHashMap, "$toolTipMap");
                Intrinsics.checkNotNullParameter(selectedGenderName, "$selectedGender");
                if (this$0.s() != null) {
                    v s10 = this$0.s();
                    Intrinsics.d(s10, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity");
                    HomeActivity homeActivity = (HomeActivity) s10;
                    Intrinsics.checkNotNullParameter(wishlistView, "wishlistView");
                    Intrinsics.checkNotNullParameter(toolTipTypeBooleanHashMap, "toolTipTypeBooleanHashMap");
                    Intrinsics.checkNotNullParameter(selectedGenderName, "selectedGenderName");
                    c.a aVar2 = c.a.WISHLIST;
                    Object obj5 = toolTipTypeBooleanHashMap.get(aVar2);
                    Boolean bool = Boolean.TRUE;
                    if (Intrinsics.a(obj5, bool)) {
                        aj.h hVar = homeActivity.G;
                        if (hVar != null) {
                            aj.h.u(hVar, wishlistView);
                            homeActivity.I(aVar2.getGaLabel(), selectedGenderName);
                        } else {
                            Intrinsics.k("wishListToolTip");
                            throw null;
                        }
                    }
                    c.a aVar3 = c.a.HOME;
                    if (Intrinsics.a(toolTipTypeBooleanHashMap.get(aVar3), bool)) {
                        aj.h hVar2 = homeActivity.H;
                        if (hVar2 != null) {
                            cq cqVar = homeActivity.A;
                            if (cqVar != null) {
                                AppCompatCheckBox menuHome = cqVar.D;
                                Intrinsics.checkNotNullExpressionValue(menuHome, "menuHome");
                                aj.h.v(hVar2, menuHome);
                                homeActivity.I(aVar3.getGaLabel(), selectedGenderName);
                            } else {
                                Intrinsics.k("bottomNavigationBinding");
                                throw null;
                            }
                        } else {
                            Intrinsics.k("homeToolTip");
                            throw null;
                        }
                    }
                    c.a aVar4 = c.a.MEMBERSHIP;
                    if (Intrinsics.a(toolTipTypeBooleanHashMap.get(aVar4), bool)) {
                        aj.h hVar3 = homeActivity.J;
                        if (hVar3 != null) {
                            cq cqVar2 = homeActivity.A;
                            if (cqVar2 != null) {
                                AppCompatCheckBox menuMembership = cqVar2.E;
                                Intrinsics.checkNotNullExpressionValue(menuMembership, "menuMembership");
                                aj.h.v(hVar3, menuMembership);
                                homeActivity.I(aVar4.getGaLabel(), selectedGenderName);
                            } else {
                                Intrinsics.k("bottomNavigationBinding");
                                throw null;
                            }
                        } else {
                            Intrinsics.k("memberShipToolTip");
                            throw null;
                        }
                    }
                    c.a aVar5 = c.a.NAVIGATION;
                    if (Intrinsics.a(toolTipTypeBooleanHashMap.get(aVar5), bool)) {
                        aj.h hVar4 = homeActivity.I;
                        if (hVar4 != null) {
                            cq cqVar3 = homeActivity.A;
                            if (cqVar3 != null) {
                                AppCompatCheckBox menuSearch = cqVar3.F;
                                Intrinsics.checkNotNullExpressionValue(menuSearch, "menuSearch");
                                aj.h.v(hVar4, menuSearch);
                                homeActivity.I(aVar5.getGaLabel(), selectedGenderName);
                                return;
                            }
                            Intrinsics.k("bottomNavigationBinding");
                            throw null;
                        }
                        Intrinsics.k("navigationToolTip");
                        throw null;
                    }
                    return;
                }
                return;
            default:
                no.b this$02 = (no.b) obj4;
                x firstVisiblePosition = (x) obj3;
                x lastVisiblePosition = (x) obj2;
                ms viewBinding = (ms) obj;
                int i11 = no.b.f24587o;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                Intrinsics.checkNotNullParameter(firstVisiblePosition, "$firstVisiblePosition");
                Intrinsics.checkNotNullParameter(lastVisiblePosition, "$lastVisiblePosition");
                Intrinsics.checkNotNullParameter(viewBinding, "$viewBinding");
                List<? extends ek.o> list = this$02.f24597n;
                if (list != null) {
                    firstVisiblePosition.f23715a = this$02.y(list);
                    int z10 = this$02.z(list);
                    lastVisiblePosition.f23715a = z10;
                    if (firstVisiblePosition.f23715a == 0 && z10 == list.size() - 1) {
                        viewBinding.D.setVisibility(8);
                        return;
                    }
                    viewBinding.D.setVisibility(0);
                    int i12 = firstVisiblePosition.f23715a;
                    int i13 = lastVisiblePosition.f23715a;
                    RecyclerView recyclerViewIndicator = viewBinding.D;
                    Intrinsics.checkNotNullExpressionValue(recyclerViewIndicator, "recyclerViewIndicator");
                    this$02.A(list, i12, i13, recyclerViewIndicator);
                    return;
                }
                return;
        }
    }
}
