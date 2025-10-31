package zn;

import com.uniqlo.ja.catalogue.view.mobile.onboarding.NewOnboardingActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import ol.a;
import zr.k0;

/* compiled from: NewOnboardingActivity.kt */
/* loaded from: classes2.dex */
public final class c<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NewOnboardingActivity f39124a;

    public c(NewOnboardingActivity newOnboardingActivity) {
        this.f39124a = newOnboardingActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.e
    public final void accept(Object obj) {
        String j10;
        boolean z10;
        int i10 = NewOnboardingActivity.f10989r;
        NewOnboardingActivity newOnboardingActivity = this.f39124a;
        if (!newOnboardingActivity.getIntent().getBooleanExtra("is_onboarding_completed", true)) {
            ol.e u = newOnboardingActivity.u();
            ArrayList selectedCategory = u.D;
            int size = selectedCategory.size();
            ArrayList selectedGender = u.G;
            if (size == 0 && selectedGender.size() == 0 && u.J.isEmpty()) {
                j10 = "";
            } else {
                List<? extends Pair<String, ? extends List<pl.b>>> selectedFashionTaste = u.J;
                Intrinsics.checkNotNullParameter(selectedCategory, "selectedCategory");
                Intrinsics.checkNotNullParameter(selectedGender, "selectedGender");
                Intrinsics.checkNotNullParameter(selectedFashionTaste, "selectedFashionTaste");
                List<? extends Pair<String, ? extends List<pl.b>>> list = selectedFashionTaste;
                int a10 = k0.a(zr.q.i(list));
                if (a10 < 16) {
                    a10 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(a10);
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    String str = (String) pair.f21784a;
                    Locale locale = Locale.US;
                    String k10 = a2.p.k(locale, "US", str, locale, "toLowerCase(...)");
                    Iterable iterable = (Iterable) pair.f21785b;
                    ArrayList arrayList = new ArrayList();
                    for (T t7 : iterable) {
                        if (((pl.b) t7).f27593c) {
                            arrayList.add(t7);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(zr.q.i(arrayList));
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((pl.b) it2.next()).f27594d);
                    }
                    linkedHashMap.put(k10, arrayList2);
                }
                ArrayList arrayList3 = new ArrayList(zr.q.i(selectedGender));
                Iterator it3 = selectedGender.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(((a.C0344a.c) it3.next()).getGaLabel());
                }
                ArrayList arrayList4 = new ArrayList(zr.q.i(selectedCategory));
                Iterator it4 = selectedCategory.iterator();
                while (it4.hasNext()) {
                    arrayList4.add(((pl.a) it4.next()).f27590c);
                }
                j10 = new jh.h().j(new ol.n(arrayList4, arrayList3, linkedHashMap));
                Intrinsics.checkNotNullExpressionValue(j10, "toJson(...)");
            }
            if (j10.length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            ol.c cVar = u.f26644p;
            if (z10) {
                cVar.t5(j10);
            }
            cVar.w0();
            fn.a aVar = newOnboardingActivity.f10990a;
            if (aVar != null) {
                fn.a.j(aVar, null, true, null, 5);
            } else {
                Intrinsics.k("navigator");
                throw null;
            }
        }
        newOnboardingActivity.finish();
    }
}
