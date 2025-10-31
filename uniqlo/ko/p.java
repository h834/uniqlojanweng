package ko;

import android.os.Bundle;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zl.g3;

/* compiled from: ProductListPagerAdapter.kt */
/* loaded from: classes2.dex */
public final class p extends androidx.fragment.app.q0 {

    /* renamed from: j, reason: collision with root package name */
    public final im.e f21698j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final List<g3.a> f21699k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f21700l;

    /* renamed from: m, reason: collision with root package name */
    @NotNull
    public final y8.c f21701m;

    /* renamed from: n, reason: collision with root package name */
    public a f21702n;

    /* renamed from: o, reason: collision with root package name */
    public int f21703o;

    /* compiled from: ProductListPagerAdapter.kt */
    /* loaded from: classes2.dex */
    public interface a {
        void a(int i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(@NotNull androidx.fragment.app.h0 fm2, im.e eVar, @NotNull List<g3.a> tabItems, boolean z10, @NotNull y8.c storeSelectionScenario) {
        super(fm2, 1);
        Intrinsics.checkNotNullParameter(fm2, "fm");
        Intrinsics.checkNotNullParameter(tabItems, "tabItems");
        Intrinsics.checkNotNullParameter(storeSelectionScenario, "storeSelectionScenario");
        this.f21698j = eVar;
        this.f21699k = tabItems;
        this.f21700l = z10;
        this.f21701m = storeSelectionScenario;
        this.f21703o = -1;
    }

    @Override // c5.a
    public final int c() {
        return this.f21699k.size();
    }

    @Override // c5.a
    @NotNull
    public final CharSequence e(int i10) {
        return this.f21699k.get(i10).f38638b;
    }

    @Override // androidx.fragment.app.q0, c5.a
    public final void k(@NotNull ViewGroup container, int i10, @NotNull Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        super.k(container, i10, object);
        if (i10 != this.f21703o) {
            this.f21703o = i10;
            a aVar = this.f21702n;
            if (aVar != null) {
                aVar.a(i10);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a8  */
    @Override // androidx.fragment.app.q0
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Fragment m(int i10) {
        String str;
        im.e eVar;
        String str2;
        Integer num;
        Integer num2;
        Integer num3;
        String str3;
        String str4;
        g3.a aVar = this.f21699k.get(i10);
        boolean f10 = lj.o0.f(aVar.f38644p);
        String str5 = aVar.f38644p;
        String str6 = aVar.f38645q;
        if (f10 && lj.o0.f(str6)) {
            String str7 = aVar.f38646r;
            if (lj.o0.f(str7)) {
                StringBuilder n10 = a2.p.n("v2/", str5, "/", str6, "/");
                n10.append(str7);
                str = n10.toString();
                j.f21586h1.getClass();
                y8.c storeSelectionScenario = this.f21701m;
                Intrinsics.checkNotNullParameter(storeSelectionScenario, "storeSelectionScenario");
                j jVar = new j();
                Bundle bundle = new Bundle();
                eVar = this.f21698j;
                if (eVar != null) {
                    bundle.putSerializable("search_kind", eVar);
                }
                str2 = aVar.f38642f;
                if (str2 != null) {
                    bundle.putString("target_key", str2);
                }
                num = aVar.f38639c;
                if (num != null) {
                    bundle.putInt("genderId", num.intValue());
                }
                num2 = aVar.f38640d;
                if (num2 != null) {
                    bundle.putInt("classId", num2.intValue());
                }
                num3 = aVar.f38641e;
                if (num3 != null) {
                    bundle.putInt("categoryId", num3.intValue());
                }
                str3 = aVar.f38643i;
                if (str3 != null) {
                    bundle.putString("category", str3);
                }
                bundle.putInt("position", i10);
                if (!this.f21700l) {
                    str4 = "Category";
                } else {
                    str4 = "Other";
                }
                bundle.putString("screenContext", str4);
                bundle.putParcelable("store_selection_scenario", storeSelectionScenario);
                bundle.putString("colorFilter", aVar.f38647s);
                bundle.putString("flagFilter", aVar.f38648t);
                bundle.putString("sizeFilter", aVar.u);
                bundle.putString("sortFilter", aVar.f38649v);
                bundle.putString("priceFilter", aVar.f38650w);
                bundle.putString("classPath", str);
                jVar.k0(bundle);
                return jVar;
            }
        }
        if (lj.o0.f(str5) && lj.o0.f(str6)) {
            str = a0.a.l("v2/", str5, "/", str6);
        } else {
            str = null;
        }
        j.f21586h1.getClass();
        y8.c storeSelectionScenario2 = this.f21701m;
        Intrinsics.checkNotNullParameter(storeSelectionScenario2, "storeSelectionScenario");
        j jVar2 = new j();
        Bundle bundle2 = new Bundle();
        eVar = this.f21698j;
        if (eVar != null) {
        }
        str2 = aVar.f38642f;
        if (str2 != null) {
        }
        num = aVar.f38639c;
        if (num != null) {
        }
        num2 = aVar.f38640d;
        if (num2 != null) {
        }
        num3 = aVar.f38641e;
        if (num3 != null) {
        }
        str3 = aVar.f38643i;
        if (str3 != null) {
        }
        bundle2.putInt("position", i10);
        if (!this.f21700l) {
        }
        bundle2.putString("screenContext", str4);
        bundle2.putParcelable("store_selection_scenario", storeSelectionScenario2);
        bundle2.putString("colorFilter", aVar.f38647s);
        bundle2.putString("flagFilter", aVar.f38648t);
        bundle2.putString("sizeFilter", aVar.u);
        bundle2.putString("sortFilter", aVar.f38649v);
        bundle2.putString("priceFilter", aVar.f38650w);
        bundle2.putString("classPath", str);
        jVar2.k0(bundle2);
        return jVar2;
    }
}
