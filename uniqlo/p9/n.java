package p9;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import ar.a;
import com.fastretailing.uqpay.screens.cardlist.CustomLinearLayoutManager;
import com.fastretailing.uqpay.screens.registration.bankaccount.BankRegistrationActivity;
import com.fastretailing.uqpay.screens.registration.bankaccount.DPayRegistrationActivity;
import com.fastretailing.uqpay.screens.registration.creditcard.CardRegistrationActivity;
import com.uniqlo.sg.catalogue.R;
import i9.o1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import jj.gz;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import o9.u;
import org.jetbrains.annotations.NotNull;

/* compiled from: CardListFragment.kt */
@Metadata
/* loaded from: classes.dex */
public final class n extends g9.a implements j9.c, j9.d, SwipeRefreshLayout.f {

    /* renamed from: m0, reason: collision with root package name */
    public static final /* synthetic */ int f27277m0 = 0;
    public g9.h g0;

    /* renamed from: h0, reason: collision with root package name */
    public r0.b f27278h0;

    /* renamed from: i0, reason: collision with root package name */
    public t f27279i0;

    /* renamed from: j0, reason: collision with root package name */
    public o1 f27280j0;

    /* renamed from: k0, reason: collision with root package name */
    @NotNull
    public final p9.p f27281k0 = new p9.p();

    /* renamed from: l0, reason: collision with root package name */
    @NotNull
    public final xq.a f27282l0 = new xq.a();

    /* compiled from: CardListFragment.kt */
    /* loaded from: classes.dex */
    public static final class a extends ms.j implements Function1<Long, Unit> {
        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Long l10) {
            Long it = l10;
            Intrinsics.checkNotNullParameter(it, "it");
            t tVar = n.this.f27279i0;
            if (tVar != null) {
                tVar.x(false);
                return Unit.f21786a;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: CardListFragment.kt */
    /* loaded from: classes.dex */
    public static final class b extends ms.j implements Function1<n9.a, Unit> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(n9.a aVar) {
            n9.a userSelectedAccount = aVar;
            p9.p pVar = n.this.f27281k0;
            Intrinsics.c(userSelectedAccount);
            pVar.getClass();
            Intrinsics.checkNotNullParameter(userSelectedAccount, "userSelectedAccount");
            ArrayList arrayList = pVar.f27309g;
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof a1) {
                    arrayList2.add(next);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                a1 a1Var = (a1) it2.next();
                if (Intrinsics.a(a1Var.y(), userSelectedAccount)) {
                    boolean z10 = false;
                    if (a1Var.y().f24301c == ((a1) arrayList2.get(0)).y().f24301c) {
                        z10 = true;
                    }
                    if (!z10) {
                        arrayList.remove(a1Var);
                        gp.l lVar = pVar.f27304b;
                        if (lVar != null) {
                            lVar.D(arrayList, true);
                        } else {
                            Intrinsics.k("cardListSection");
                            throw null;
                        }
                    } else if (arrayList2.size() == 1) {
                        t tVar = pVar.f27307e;
                        if (tVar != null) {
                            tVar.C("");
                            arrayList.clear();
                            pVar.b();
                        } else {
                            Intrinsics.k("viewModel");
                            throw null;
                        }
                    } else {
                        a1 a1Var2 = (a1) arrayList2.get(1);
                        t tVar2 = pVar.f27307e;
                        if (tVar2 != null) {
                            tVar2.C(a1Var2.z());
                            pVar.a(a1Var2.y());
                            gp.l lVar2 = pVar.f27304b;
                            if (lVar2 != null) {
                                lVar2.D(arrayList, true);
                                arrayList.remove(a1Var);
                                gp.l lVar3 = pVar.f27304b;
                                if (lVar3 != null) {
                                    lVar3.D(arrayList, true);
                                } else {
                                    Intrinsics.k("cardListSection");
                                    throw null;
                                }
                            } else {
                                Intrinsics.k("cardListSection");
                                throw null;
                            }
                        } else {
                            Intrinsics.k("viewModel");
                            throw null;
                        }
                    }
                    return Unit.f21786a;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
    }

    /* compiled from: CardListFragment.kt */
    /* loaded from: classes.dex */
    public static final class c extends ms.j implements Function1<n9.a, Unit> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(n9.a aVar) {
            n9.a aVar2 = aVar;
            p9.p pVar = n.this.f27281k0;
            Intrinsics.c(aVar2);
            pVar.a(aVar2);
            return Unit.f21786a;
        }
    }

    /* compiled from: CardListFragment.kt */
    /* loaded from: classes.dex */
    public static final class d extends ms.j implements Function1<Boolean, Unit> {
        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            float f10;
            Boolean bool2 = bool;
            n nVar = n.this;
            ViewPropertyAnimator duration = nVar.t0().F.animate().setDuration(200L);
            Intrinsics.c(bool2);
            if (bool2.booleanValue()) {
                f10 = 0.0f;
            } else {
                f10 = 1.0f;
            }
            duration.alpha(f10).withEndAction(new s1.a(14, nVar, bool2));
            return Unit.f21786a;
        }
    }

    /* compiled from: CardListFragment.kt */
    /* loaded from: classes.dex */
    public static final class e extends ms.j implements Function1<Boolean, Unit> {
        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            Boolean bool2 = bool;
            Intrinsics.c(bool2);
            boolean booleanValue = bool2.booleanValue();
            n nVar = n.this;
            if (booleanValue) {
                nVar.f14663f0.z0(nVar.w(), null);
            } else {
                nVar.s0();
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: CardListFragment.kt */
    /* loaded from: classes.dex */
    public static final class f extends ms.j implements Function1<y9.g, Unit> {
        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.g gVar) {
            o9.s sVar;
            n nVar = n.this;
            v0.h f02 = nVar.f0();
            if (f02 instanceof o9.s) {
                sVar = (o9.s) f02;
            } else {
                sVar = null;
            }
            if (sVar != null) {
                int j10 = sVar.j();
                String y10 = nVar.y(R.string.lib_payment_usage_limit_web_url);
                Intrinsics.checkNotNullExpressionValue(y10, "getString(...)");
                String y11 = nVar.y(R.string.text_uqpay_help_identification);
                Intrinsics.checkNotNullExpressionValue(y11, "getString(...)");
                androidx.fragment.app.h0 supportFragmentManager = nVar.f0().getSupportFragmentManager();
                supportFragmentManager.getClass();
                androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
                int i10 = o9.u.f25751l0;
                aVar.e(j10, u.a.a(y10, y11, false), null);
                aVar.c(null);
                aVar.g();
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: CardListFragment.kt */
    /* loaded from: classes.dex */
    public static final class g extends ms.j implements Function1<Boolean, Unit> {
        public g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            Boolean it = bool;
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.booleanValue()) {
                p9.p pVar = n.this.f27281k0;
                gp.l lVar = pVar.f27304b;
                if (lVar != null) {
                    lVar.D(pVar.f27308f, true);
                    gp.l lVar2 = pVar.f27306d;
                    if (lVar2 != null) {
                        lVar2.A();
                        gp.l lVar3 = pVar.f27305c;
                        if (lVar3 != null) {
                            lVar3.C(new l0());
                        } else {
                            Intrinsics.k("placeholderSection");
                            throw null;
                        }
                    } else {
                        Intrinsics.k("errorSection");
                        throw null;
                    }
                } else {
                    Intrinsics.k("cardListSection");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: CardListFragment.kt */
    /* loaded from: classes.dex */
    public static final class h extends ms.j implements Function1<y9.b, Unit> {
        public h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.b bVar) {
            y9.b it = bVar;
            Intrinsics.checkNotNullParameter(it, "it");
            n nVar = n.this;
            p9.p pVar = nVar.f27281k0;
            gp.l lVar = pVar.f27304b;
            if (lVar != null) {
                lVar.D(pVar.f27308f, true);
                gp.l lVar2 = pVar.f27305c;
                if (lVar2 != null) {
                    lVar2.A();
                    gp.l lVar3 = pVar.f27306d;
                    if (lVar3 != null) {
                        lVar3.C(new p9.k());
                        y9.c.d(nVar, it, nVar.t0().f15082e);
                        return Unit.f21786a;
                    }
                    Intrinsics.k("errorSection");
                    throw null;
                }
                Intrinsics.k("placeholderSection");
                throw null;
            }
            Intrinsics.k("cardListSection");
            throw null;
        }
    }

    /* compiled from: CardListFragment.kt */
    /* loaded from: classes.dex */
    public static final class i extends ms.j implements Function1<n9.a, Unit> {
        public i() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(n9.a aVar) {
            n9.a account = aVar;
            int i10 = p9.i.A0;
            Intrinsics.c(account);
            Intrinsics.checkNotNullParameter(account, "account");
            p9.i iVar = new p9.i();
            Bundle bundle = new Bundle(1);
            bundle.putSerializable("account", account);
            iVar.k0(bundle);
            androidx.fragment.app.h0 t7 = n.this.t();
            Intrinsics.checkNotNullExpressionValue(t7, "getChildFragmentManager(...)");
            iVar.z0(t7, "");
            return Unit.f21786a;
        }
    }

    /* compiled from: CardListFragment.kt */
    /* loaded from: classes.dex */
    public static final class j extends ms.j implements Function1<n9.b, Unit> {
        public j() {
            super(1);
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x00bc  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00d7  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x00fa  */
        /* JADX WARN: Removed duplicated region for block: B:73:0x0163  */
        /* JADX WARN: Removed duplicated region for block: B:86:0x01b6  */
        @Override // kotlin.jvm.functions.Function1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Unit invoke(n9.b bVar) {
            Object obj;
            a1 a1Var;
            Iterator it;
            t tVar;
            n9.a aVar;
            a1 z0Var;
            n9.b it2 = bVar;
            Intrinsics.checkNotNullParameter(it2, "it");
            n nVar = n.this;
            nVar.t0().G.setRefreshing(false);
            ArrayList list = it2.f24307a;
            p9.p pVar = nVar.f27281k0;
            pVar.getClass();
            Intrinsics.checkNotNullParameter(list, "list");
            gp.l lVar = pVar.f27306d;
            if (lVar != null) {
                lVar.A();
                gp.l lVar2 = pVar.f27305c;
                if (lVar2 != null) {
                    lVar2.A();
                    vt.a.f33658a.a("accounts : " + list + ' ', new Object[0]);
                    if (list.isEmpty()) {
                        pVar.b();
                    } else {
                        ArrayList arrayList = pVar.f27309g;
                        arrayList.clear();
                        arrayList.add(new p9.l());
                        Iterator it3 = list.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                obj = it3.next();
                                if (((n9.a) obj).f24301c) {
                                    break;
                                }
                            } else {
                                obj = null;
                                break;
                            }
                        }
                        n9.a aVar2 = (n9.a) obj;
                        if (aVar2 != null) {
                            if (aVar2 instanceof n9.e) {
                                n9.e eVar = (n9.e) aVar2;
                                t tVar2 = pVar.f27307e;
                                if (tVar2 != null) {
                                    a1Var = new p9.a(eVar, tVar2, false);
                                } else {
                                    Intrinsics.k("viewModel");
                                    throw null;
                                }
                            } else if (aVar2 instanceof n9.f) {
                                n9.f fVar = (n9.f) aVar2;
                                t tVar3 = pVar.f27307e;
                                if (tVar3 != null) {
                                    a1Var = new p9.b(fVar, tVar3, false);
                                } else {
                                    Intrinsics.k("viewModel");
                                    throw null;
                                }
                            } else if (aVar2 instanceof n9.g) {
                                n9.g gVar = (n9.g) aVar2;
                                t tVar4 = pVar.f27307e;
                                if (tVar4 != null) {
                                    a1Var = new z0(gVar, tVar4, false);
                                } else {
                                    Intrinsics.k("viewModel");
                                    throw null;
                                }
                            }
                            if (a1Var != null) {
                                arrayList.add(a1Var);
                            }
                            arrayList.add(new p9.l());
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj2 : list) {
                                if (true ^ ((n9.a) obj2).f24301c) {
                                    arrayList2.add(obj2);
                                }
                            }
                            ArrayList arrayList3 = new ArrayList(zr.q.i(arrayList2));
                            it = arrayList2.iterator();
                            while (it.hasNext()) {
                                n9.a aVar3 = (n9.a) it.next();
                                vt.a.f33658a.a("itemList.addAll(" + aVar3 + ')', new Object[0]);
                                if (aVar3 instanceof n9.e) {
                                    n9.e eVar2 = (n9.e) aVar3;
                                    t tVar5 = pVar.f27307e;
                                    if (tVar5 != null) {
                                        z0Var = new p9.a(eVar2, tVar5, true);
                                    } else {
                                        Intrinsics.k("viewModel");
                                        throw null;
                                    }
                                } else if (aVar3 instanceof n9.f) {
                                    n9.f fVar2 = (n9.f) aVar3;
                                    t tVar6 = pVar.f27307e;
                                    if (tVar6 != null) {
                                        z0Var = new p9.b(fVar2, tVar6, true);
                                    } else {
                                        Intrinsics.k("viewModel");
                                        throw null;
                                    }
                                } else {
                                    Intrinsics.d(aVar3, "null cannot be cast to non-null type com.fastretailing.uqpay.model.DPayAccount");
                                    n9.g gVar2 = (n9.g) aVar3;
                                    t tVar7 = pVar.f27307e;
                                    if (tVar7 != null) {
                                        z0Var = new z0(gVar2, tVar7, true);
                                    } else {
                                        Intrinsics.k("viewModel");
                                        throw null;
                                    }
                                }
                                arrayList3.add(z0Var);
                            }
                            arrayList.addAll(arrayList3);
                            tVar = pVar.f27307e;
                            if (tVar == null) {
                                arrayList.add(new n0(tVar));
                                arrayList.add(new p9.l());
                                t tVar8 = pVar.f27307e;
                                if (tVar8 != null) {
                                    arrayList.add(new y0(tVar8));
                                    arrayList.add(new p9.l(R.dimen.lib_payment_xxl_spacing));
                                    gp.l lVar3 = pVar.f27304b;
                                    if (lVar3 != null) {
                                        lVar3.D(arrayList, true);
                                        if (a1Var == null && (aVar = (n9.a) zr.z.v(list)) != null) {
                                            pVar.a(aVar);
                                        }
                                    } else {
                                        Intrinsics.k("cardListSection");
                                        throw null;
                                    }
                                } else {
                                    Intrinsics.k("viewModel");
                                    throw null;
                                }
                            } else {
                                Intrinsics.k("viewModel");
                                throw null;
                            }
                        }
                        a1Var = null;
                        if (a1Var != null) {
                        }
                        arrayList.add(new p9.l());
                        ArrayList arrayList22 = new ArrayList();
                        while (r7.hasNext()) {
                        }
                        ArrayList arrayList32 = new ArrayList(zr.q.i(arrayList22));
                        it = arrayList22.iterator();
                        while (it.hasNext()) {
                        }
                        arrayList.addAll(arrayList32);
                        tVar = pVar.f27307e;
                        if (tVar == null) {
                        }
                    }
                    p9.o<gp.h> oVar = pVar.f27303a;
                    if (oVar != null) {
                        oVar.p();
                        return Unit.f21786a;
                    }
                    Intrinsics.k("adapter");
                    throw null;
                }
                Intrinsics.k("placeholderSection");
                throw null;
            }
            Intrinsics.k("errorSection");
            throw null;
        }
    }

    /* compiled from: CardListFragment.kt */
    /* loaded from: classes.dex */
    public static final class k extends ms.j implements Function1<p9.q, Unit> {

        /* compiled from: CardListFragment.kt */
        /* loaded from: classes.dex */
        public /* synthetic */ class a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f27294a;

            static {
                int[] iArr = new int[p9.q.values().length];
                try {
                    iArr[p9.q.MODE_LOGIN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[p9.q.MODE_PAYMENT_FEATURE_DISABLE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[p9.q.MODE_REGISTER.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[p9.q.MODE_NORMAL.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f27294a = iArr;
            }
        }

        public k() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(p9.q qVar) {
            boolean z10;
            boolean z11;
            p9.q cardListMode = qVar;
            Intrinsics.checkNotNullParameter(cardListMode, "cardListMode");
            n nVar = n.this;
            t tVar = nVar.f27279i0;
            if (tVar != null) {
                if (tVar.f27324p.f15693c.f20727c) {
                    z10 = tVar.I.f15069b;
                } else {
                    z10 = true;
                }
                h1.n nVar2 = tVar.K;
                if (tVar.G.f15072b >= 2 && tVar.H.f15072b >= 1 && z10) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                nVar2.s(z11);
                int i10 = a.f27294a[cardListMode.ordinal()];
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            if (i10 == 4) {
                                t tVar2 = nVar.f27279i0;
                                if (tVar2 != null) {
                                    tVar2.f27327s.s(false);
                                    t tVar3 = nVar.f27279i0;
                                    if (tVar3 != null) {
                                        tVar3.f27328t.s(false);
                                        t tVar4 = nVar.f27279i0;
                                        if (tVar4 != null) {
                                            tVar4.f27326r.s(true);
                                        } else {
                                            Intrinsics.k("viewModel");
                                            throw null;
                                        }
                                    } else {
                                        Intrinsics.k("viewModel");
                                        throw null;
                                    }
                                } else {
                                    Intrinsics.k("viewModel");
                                    throw null;
                                }
                            }
                        } else {
                            t tVar5 = nVar.f27279i0;
                            if (tVar5 != null) {
                                tVar5.f27328t.s(false);
                                t tVar6 = nVar.f27279i0;
                                if (tVar6 != null) {
                                    tVar6.f27326r.s(true);
                                } else {
                                    Intrinsics.k("viewModel");
                                    throw null;
                                }
                            } else {
                                Intrinsics.k("viewModel");
                                throw null;
                            }
                        }
                    } else {
                        t tVar7 = nVar.f27279i0;
                        if (tVar7 != null) {
                            tVar7.f27328t.s(true);
                            t tVar8 = nVar.f27279i0;
                            if (tVar8 != null) {
                                tVar8.E.c(Boolean.FALSE);
                                t tVar9 = nVar.f27279i0;
                                if (tVar9 != null) {
                                    tVar9.f27326r.s(true);
                                } else {
                                    Intrinsics.k("viewModel");
                                    throw null;
                                }
                            } else {
                                Intrinsics.k("viewModel");
                                throw null;
                            }
                        } else {
                            Intrinsics.k("viewModel");
                            throw null;
                        }
                    }
                } else {
                    t tVar10 = nVar.f27279i0;
                    if (tVar10 != null) {
                        tVar10.f27326r.s(false);
                        t tVar11 = nVar.f27279i0;
                        if (tVar11 != null) {
                            tVar11.f27327s.s(true);
                        } else {
                            Intrinsics.k("viewModel");
                            throw null;
                        }
                    } else {
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                }
                return Unit.f21786a;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: CardListFragment.kt */
    /* loaded from: classes.dex */
    public static final class l extends ms.j implements Function1<y9.g, Unit> {
        public l() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.g gVar) {
            n nVar = n.this;
            if (nVar.t().E().size() > 0) {
                Fragment fragment = nVar.t().E().get(0);
                Intrinsics.d(fragment, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                ((androidx.fragment.app.n) fragment).s0();
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: CardListFragment.kt */
    /* loaded from: classes.dex */
    public static final class m extends ms.j implements Function1<y9.g, Unit> {
        public m() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.g gVar) {
            int i10 = n.f27277m0;
            n nVar = n.this;
            nVar.getClass();
            new m0().z0(nVar.t(), "");
            return Unit.f21786a;
        }
    }

    /* compiled from: CardListFragment.kt */
    /* renamed from: p9.n$n, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0367n extends ms.j implements Function1<y9.g, Unit> {
        public C0367n() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.g gVar) {
            n nVar = n.this;
            g9.h hVar = nVar.g0;
            if (hVar != null) {
                hVar.c("UqpayAddBank1");
                nVar.r0(new Intent(nVar.u(), (Class<?>) BankRegistrationActivity.class), 102, null);
                return Unit.f21786a;
            }
            Intrinsics.k("paymentHelper");
            throw null;
        }
    }

    /* compiled from: CardListFragment.kt */
    /* loaded from: classes.dex */
    public static final class o extends ms.j implements Function1<y9.g, Unit> {
        public o() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.g gVar) {
            n nVar = n.this;
            g9.h hVar = nVar.g0;
            if (hVar != null) {
                hVar.c("UqpayAddCredit1");
                nVar.r0(new Intent(nVar.u(), (Class<?>) CardRegistrationActivity.class), 101, null);
                return Unit.f21786a;
            }
            Intrinsics.k("paymentHelper");
            throw null;
        }
    }

    /* compiled from: CardListFragment.kt */
    /* loaded from: classes.dex */
    public static final class p extends ms.j implements Function1<y9.g, Unit> {
        public p() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.g gVar) {
            n nVar = n.this;
            nVar.r0(new Intent(nVar.u(), (Class<?>) DPayRegistrationActivity.class), 103, null);
            return Unit.f21786a;
        }
    }

    /* compiled from: CardListFragment.kt */
    /* loaded from: classes.dex */
    public static final class q extends ms.j implements Function1<n9.a, Unit> {
        public q() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(n9.a aVar) {
            n9.a account = aVar;
            Intrinsics.c(account);
            int i10 = n.f27277m0;
            n nVar = n.this;
            nVar.getClass();
            Intrinsics.checkNotNullParameter(account, "account");
            i0 i0Var = new i0();
            Bundle bundle = new Bundle();
            bundle.putSerializable("account", account);
            i0Var.k0(bundle);
            i0Var.z0(nVar.t(), "");
            return Unit.f21786a;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void I(int i10, int i11, Intent intent) {
        androidx.fragment.app.v s10;
        androidx.fragment.app.v s11;
        androidx.fragment.app.v s12;
        switch (i10) {
            case 101:
                if (i11 == -1 && (s10 = s()) != null) {
                    s10.finish();
                    return;
                }
                return;
            case 102:
                if (i11 == -1 && (s11 = s()) != null) {
                    s11.finish();
                    return;
                }
                return;
            case 103:
                if (i11 == -1 && (s12 = s()) != null) {
                    s12.finish();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        l0();
        r0.b bVar = this.f27278h0;
        if (bVar != null) {
            t tVar = (t) new androidx.lifecycle.r0(this, bVar).a(t.class);
            this.f27279i0 = tVar;
            if (tVar != null) {
                h9.q qVar = tVar.f27324p;
                xq.b v4 = new hr.s(qVar.r(), mp.t.f23570o0).r(vq.b.a()).v(new a0(tVar), ar.a.f6230e, ar.a.f6228c);
                Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                xq.a aVar = tVar.f14664d;
                or.a.a(v4, aVar);
                tr.b<n9.a> bVar2 = qVar.B;
                xq.b v10 = androidx.activity.b.b(bVar2, bVar2, "hide(...)").v(new y(tVar), z.f27361a, new yq.a() { // from class: p9.r
                    @Override // yq.a
                    public final void run() {
                    }
                });
                Intrinsics.checkNotNullExpressionValue(v10, "subscribe(...)");
                or.a.a(v10, aVar);
                return;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = o1.I;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        o1 o1Var = (o1) h1.v.Y(inflater, R.layout.lib_payment_fragment_card_list, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(o1Var, "inflate(...)");
        Intrinsics.checkNotNullParameter(o1Var, "<set-?>");
        this.f27280j0 = o1Var;
        o1 t02 = t0();
        t tVar = this.f27279i0;
        if (tVar != null) {
            t02.n0(tVar);
            t0().G.setColorSchemeResources(R.color.lib_payment_tertiary_gray_500);
            return t0().f15082e;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        this.f27282l0.d();
        this.M = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        RecyclerView recyclerView = t0().C;
        Intrinsics.c(recyclerView);
        t viewModel = this.f27279i0;
        if (viewModel != null) {
            p9.p pVar = this.f27281k0;
            pVar.getClass();
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            p9.o<gp.h> oVar = new p9.o<>();
            pVar.f27303a = oVar;
            pVar.f27307e = viewModel;
            recyclerView.setAdapter(oVar);
            recyclerView.getContext();
            recyclerView.setLayoutManager(new CustomLinearLayoutManager());
            gp.l lVar = new gp.l();
            pVar.f27304b = lVar;
            if (!lVar.f14975f) {
                lVar.f14975f = true;
                lVar.x();
            }
            pVar.f27305c = new gp.l();
            pVar.f27306d = new gp.l();
            p9.o<gp.h> oVar2 = pVar.f27303a;
            if (oVar2 != null) {
                oVar2.F();
                p9.o<gp.h> oVar3 = pVar.f27303a;
                if (oVar3 != null) {
                    gp.l[] lVarArr = new gp.l[3];
                    gp.l lVar2 = pVar.f27304b;
                    if (lVar2 != null) {
                        int i10 = 0;
                        lVarArr[0] = lVar2;
                        gp.l lVar3 = pVar.f27305c;
                        if (lVar3 != null) {
                            lVarArr[1] = lVar3;
                            gp.l lVar4 = pVar.f27306d;
                            if (lVar4 != null) {
                                lVarArr[2] = lVar4;
                                oVar3.E(zr.p.e(lVarArr));
                                t0().G.setOnRefreshListener(this);
                                o1 t02 = t0();
                                t tVar = this.f27279i0;
                                if (tVar != null) {
                                    if (!tVar.f27328t.f15069b) {
                                        i10 = 8;
                                    }
                                    t02.F.setVisibility(i10);
                                    t tVar2 = this.f27279i0;
                                    if (tVar2 != null) {
                                        hr.f0 k10 = tVar2.f27324p.k(true);
                                        gz gzVar = gz.f18687a;
                                        hr.f0 f0Var = new hr.f0(k10, gzVar);
                                        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
                                        cr.k h10 = or.c.h(a0.a.h(f0Var, "observeOn(...)"), null, null, new j(), 3);
                                        xq.a aVar = this.f27282l0;
                                        or.a.a(h10, aVar);
                                        t tVar3 = this.f27279i0;
                                        if (tVar3 != null) {
                                            h9.q qVar = tVar3.f27324p;
                                            hr.a0 source1 = qVar.r();
                                            hr.f0 source2 = new hr.f0(qVar.k(true), gzVar);
                                            Intrinsics.checkNotNullExpressionValue(source2, "map(...)");
                                            Intrinsics.checkNotNullParameter(source1, "source1");
                                            Intrinsics.checkNotNullParameter(source2, "source2");
                                            wq.j f10 = wq.j.f(source1, source2, or.b.f26907a);
                                            Intrinsics.checkNotNullExpressionValue(f10, "Observable.combineLatest…> { t1, t2 -> t1 to t2 })");
                                            u uVar = new u(tVar3);
                                            f10.getClass();
                                            hr.f0 f0Var2 = new hr.f0(f10, uVar);
                                            Intrinsics.checkNotNullExpressionValue(f0Var2, "map(...)");
                                            or.a.a(or.c.h(a0.a.h(f0Var2, "observeOn(...)"), null, null, new k(), 3), aVar);
                                            t tVar4 = this.f27279i0;
                                            if (tVar4 != null) {
                                                Resources x10 = x();
                                                Intrinsics.checkNotNullExpressionValue(x10, "getResources(...)");
                                                or.a.a(or.c.h(l9.a.b(tVar4.u, x10), null, null, new l(), 3), aVar);
                                                t tVar5 = this.f27279i0;
                                                if (tVar5 != null) {
                                                    Resources x11 = x();
                                                    Intrinsics.checkNotNullExpressionValue(x11, "getResources(...)");
                                                    or.a.a(or.c.h(l9.a.b(tVar5.f27329v, x11), null, null, new m(), 3), aVar);
                                                    t tVar6 = this.f27279i0;
                                                    if (tVar6 != null) {
                                                        Resources x12 = x();
                                                        Intrinsics.checkNotNullExpressionValue(x12, "getResources(...)");
                                                        or.a.a(or.c.h(l9.a.b(tVar6.f27330w, x12), null, null, new C0367n(), 3), aVar);
                                                        t tVar7 = this.f27279i0;
                                                        if (tVar7 != null) {
                                                            Resources x13 = x();
                                                            Intrinsics.checkNotNullExpressionValue(x13, "getResources(...)");
                                                            or.a.a(or.c.h(l9.a.b(tVar7.f27331x, x13), null, null, new o(), 3), aVar);
                                                            t tVar8 = this.f27279i0;
                                                            if (tVar8 != null) {
                                                                Resources x14 = x();
                                                                Intrinsics.checkNotNullExpressionValue(x14, "getResources(...)");
                                                                or.c.h(l9.a.b(tVar8.f27332y, x14), null, null, new p(), 3);
                                                                t tVar9 = this.f27279i0;
                                                                if (tVar9 != null) {
                                                                    Resources x15 = x();
                                                                    Intrinsics.checkNotNullExpressionValue(x15, "getResources(...)");
                                                                    or.a.a(or.c.h(l9.a.b(tVar9.B, x15), null, null, new q(), 3), aVar);
                                                                    t tVar10 = this.f27279i0;
                                                                    if (tVar10 != null) {
                                                                        hr.h0 r10 = tVar10.C.r(vq.b.a());
                                                                        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                                                                        or.a.a(or.c.h(r10, null, null, new b(), 3), aVar);
                                                                        t tVar11 = this.f27279i0;
                                                                        if (tVar11 != null) {
                                                                            hr.h0 r11 = tVar11.D.r(vq.b.a());
                                                                            Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                                                                            or.a.a(or.c.h(r11, null, null, new c(), 3), aVar);
                                                                            t tVar12 = this.f27279i0;
                                                                            if (tVar12 != null) {
                                                                                hr.h0 r12 = tVar12.E.r(vq.b.a());
                                                                                Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
                                                                                or.a.a(or.c.h(r12, null, null, new d(), 3), aVar);
                                                                                t tVar13 = this.f27279i0;
                                                                                if (tVar13 != null) {
                                                                                    hr.h0 r13 = tVar13.F.r(vq.b.a());
                                                                                    Intrinsics.checkNotNullExpressionValue(r13, "observeOn(...)");
                                                                                    or.a.a(or.c.h(r13, null, null, new e(), 3), aVar);
                                                                                    t tVar14 = this.f27279i0;
                                                                                    if (tVar14 != null) {
                                                                                        Resources x16 = x();
                                                                                        Intrinsics.checkNotNullExpressionValue(x16, "getResources(...)");
                                                                                        or.a.a(or.c.h(l9.a.b(tVar14.f27333z, x16), null, null, new f(), 3), aVar);
                                                                                        t tVar15 = this.f27279i0;
                                                                                        if (tVar15 != null) {
                                                                                            tr.b<Boolean> bVar = tVar15.f14666f;
                                                                                            or.a.a(or.c.h(a2.p.h(androidx.activity.b.b(bVar, bVar, "hide(...)"), "observeOn(...)"), null, null, new g(), 3), aVar);
                                                                                            t tVar16 = this.f27279i0;
                                                                                            if (tVar16 != null) {
                                                                                                or.a.a(or.c.h(a2.p.h(tVar16.v(), "observeOn(...)"), null, null, new h(), 3), aVar);
                                                                                                t tVar17 = this.f27279i0;
                                                                                                if (tVar17 != null) {
                                                                                                    hr.h0 r14 = tVar17.A.r(vq.b.a());
                                                                                                    Intrinsics.checkNotNullExpressionValue(r14, "observeOn(...)");
                                                                                                    or.a.a(or.c.h(r14, null, null, new i(), 3), aVar);
                                                                                                    t tVar18 = this.f27279i0;
                                                                                                    if (tVar18 != null) {
                                                                                                        tVar18.x(true);
                                                                                                        return;
                                                                                                    } else {
                                                                                                        Intrinsics.k("viewModel");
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
                                Intrinsics.k("viewModel");
                                throw null;
                            }
                            Intrinsics.k("errorSection");
                            throw null;
                        }
                        Intrinsics.k("placeholderSection");
                        throw null;
                    }
                    Intrinsics.k("cardListSection");
                    throw null;
                }
                Intrinsics.k("adapter");
                throw null;
            }
            Intrinsics.k("adapter");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // j9.d
    public final boolean b() {
        return true;
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.f
    public final void l() {
        hr.h0 r10 = wq.j.z(1L, TimeUnit.SECONDS).r(vq.b.a());
        s7.c cVar = new s7.c(this, 4);
        a.i iVar = ar.a.f6229d;
        hr.l lVar = new hr.l(r10, iVar, iVar, cVar);
        Intrinsics.checkNotNullExpressionValue(lVar, "doOnComplete(...)");
        or.a.a(or.c.h(lVar, null, null, new a(), 3), this.f27282l0);
    }

    @NotNull
    public final o1 t0() {
        o1 o1Var = this.f27280j0;
        if (o1Var != null) {
            return o1Var;
        }
        Intrinsics.k("binding");
        throw null;
    }
}
