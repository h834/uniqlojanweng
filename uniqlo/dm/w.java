package dm;

import an.o1;
import androidx.lifecycle.p0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchFilterGroupViewModel.kt */
/* loaded from: classes2.dex */
public final class w extends p0 {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f12096d = androidx.activity.b.l("create(...)");

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f12097e = androidx.activity.b.l("create(...)");

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f12098f = androidx.activity.b.l("create(...)");

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f12099i = androidx.activity.b.l("create(...)");

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f12100p = androidx.activity.b.l("create(...)");

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final h1.o<String> f12101q = new h1.o<>();

    /* renamed from: r, reason: collision with root package name */
    public LinkedHashMap f12102r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final h1.o<String> f12103s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final h1.n f12104t;
    public Float u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final a1.g f12105v;

    public w() {
        Intrinsics.checkNotNullExpressionValue(new tr.b(), "create(...)");
        this.f12103s = new h1.o<>();
        this.f12104t = new h1.n(false);
        this.f12105v = new a1.g(this, 15);
    }

    public final boolean s() {
        LinkedHashMap linkedHashMap = this.f12102r;
        if (linkedHashMap != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                if (((h1.n) entry.getValue()).f15069b) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            return linkedHashMap2.isEmpty();
        }
        Intrinsics.k("enabledState");
        throw null;
    }

    public final void t(@NotNull em.c filterType, boolean z10) {
        Intrinsics.checkNotNullParameter(filterType, "filterType");
        LinkedHashMap linkedHashMap = this.f12102r;
        if (linkedHashMap != null) {
            h1.n nVar = (h1.n) linkedHashMap.get(filterType);
            if (nVar != null) {
                nVar.s(z10);
                return;
            }
            return;
        }
        Intrinsics.k("enabledState");
        throw null;
    }

    @NotNull
    public final h1.n u(@NotNull em.c filterType) {
        Intrinsics.checkNotNullParameter(filterType, "filterType");
        LinkedHashMap linkedHashMap = this.f12102r;
        if (linkedHashMap != null) {
            h1.n nVar = (h1.n) linkedHashMap.get(filterType);
            if (nVar == null) {
                return new h1.n(false);
            }
            return nVar;
        }
        Intrinsics.k("enabledState");
        throw null;
    }
}
