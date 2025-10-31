package u9;

import ar.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import l9.g;
import org.jetbrains.annotations.NotNull;

/* compiled from: BankSelectionViewModel.kt */
/* loaded from: classes.dex */
public final class x0 extends g9.b {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final h9.q f32457p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final h1.o<String> f32458q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final h1.n f32459r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final h1.n f32460s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final tr.b<List<n9.d>> f32461t;

    @NotNull
    public final tr.b<y9.g> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final tr.b<n9.d> f32462v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final ArrayList f32463w;

    public x0(@NotNull h9.q manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.f32457p = manager;
        this.f32458q = new h1.o<>("");
        this.f32459r = new h1.n(false);
        this.f32460s = new h1.n(false);
        this.f32461t = androidx.activity.b.l("create(...)");
        this.u = androidx.activity.b.l("create(...)");
        this.f32462v = androidx.activity.b.l("create(...)");
        this.f32463w = new ArrayList();
    }

    public static final void x(x0 x0Var) {
        boolean z10;
        ArrayList arrayList = x0Var.f32463w;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            n9.d dVar = (n9.d) next;
            String searchQuery = x0Var.f32458q.f15070b;
            if (searchQuery == null) {
                searchQuery = "";
            }
            dVar.getClass();
            Intrinsics.checkNotNullParameter(searchQuery, "searchQuery");
            boolean z11 = false;
            boolean z12 = true;
            if (searchQuery.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                String c10 = g.a.c(searchQuery);
                if (kotlin.text.r.q((String) dVar.f24314i.getValue(), c10, true) || kotlin.text.r.q((String) dVar.f24315p.getValue(), g.a.d(c10), true) || kotlin.text.r.q((String) dVar.f24316q.getValue(), c10, true)) {
                    z11 = true;
                }
                z12 = z11;
            }
            if (z12) {
                arrayList2.add(next);
            }
        }
        x0Var.f32461t.c(arrayList2);
    }

    public final void y() {
        dr.o k10 = new ir.i(this.f32457p.j(), new r0(this)).o(sr.a.f31337c).k(vq.b.a());
        s0 s0Var = new s0(this);
        a.i iVar = ar.a.f6229d;
        a.h hVar = ar.a.f6228c;
        dr.p l10 = k10.h(s0Var, iVar, hVar, hVar).g(new u0(this)).l();
        cr.f fVar = new cr.f(new c8.q(this, 5));
        l10.b(fVar);
        Intrinsics.checkNotNullExpressionValue(fVar, "subscribe(...)");
        or.a.a(fVar, this.f14664d);
    }
}
