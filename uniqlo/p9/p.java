package p9;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CardListHelper.kt */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public o<gp.h> f27303a;

    /* renamed from: b, reason: collision with root package name */
    public gp.l f27304b;

    /* renamed from: c, reason: collision with root package name */
    public gp.l f27305c;

    /* renamed from: d, reason: collision with root package name */
    public gp.l f27306d;

    /* renamed from: e, reason: collision with root package name */
    public t f27307e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final zr.b0 f27308f = zr.b0.f39229a;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final ArrayList f27309g = new ArrayList();

    public final void a(@NotNull n9.a account) {
        Intrinsics.checkNotNullParameter(account, "account");
        ArrayList arrayList = this.f27309g;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof a1) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList2.iterator();
        int i10 = -1;
        int i11 = -1;
        while (it2.hasNext()) {
            a1 a1Var = (a1) it2.next();
            if (a1Var.y().f24301c) {
                a1Var.A(false);
                i10 = arrayList.indexOf(a1Var);
            } else if (Intrinsics.a(a1Var.y(), account)) {
                a1Var.A(true);
                i11 = arrayList.indexOf(a1Var);
            } else {
                a1Var.A(false);
            }
        }
        Unit unit = Unit.f21786a;
        if (i10 != -1 && i11 != -1) {
            gp.d dVar = (gp.d) arrayList.get(i10);
            arrayList.set(i10, arrayList.get(i11));
            arrayList.set(i11, dVar);
        }
        gp.l lVar = this.f27304b;
        if (lVar != null) {
            lVar.D(arrayList, true);
        } else {
            Intrinsics.k("cardListSection");
            throw null;
        }
    }

    public final void b() {
        ArrayList arrayList = this.f27309g;
        arrayList.clear();
        t tVar = this.f27307e;
        if (tVar != null) {
            arrayList.add(new y0(tVar));
            t tVar2 = this.f27307e;
            if (tVar2 != null) {
                arrayList.add(new f1(tVar2, e1.BANK));
                t tVar3 = this.f27307e;
                if (tVar3 != null) {
                    if (tVar3.f27324p.f15693c.f20727c) {
                        t tVar4 = this.f27307e;
                        if (tVar4 != null) {
                            arrayList.add(new f1(tVar4, e1.DPAY));
                        } else {
                            Intrinsics.k("viewModel");
                            throw null;
                        }
                    }
                    t tVar5 = this.f27307e;
                    if (tVar5 != null) {
                        arrayList.add(new f1(tVar5, e1.CREDITCARD));
                        gp.l lVar = this.f27304b;
                        if (lVar != null) {
                            lVar.D(arrayList, true);
                            return;
                        } else {
                            Intrinsics.k("cardListSection");
                            throw null;
                        }
                    }
                    Intrinsics.k("viewModel");
                    throw null;
                }
                Intrinsics.k("viewModel");
                throw null;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }
}
