package f4;

import am.e;
import an.o1;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import androidx.fragment.app.b0;
import bk.a;
import bo.a;
import em.g;
import fo.t0;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lj.i0;
import ln.n;
import net.cachapa.expandablelayout.ExpandableLayout;
import qo.u0;
import qo.x0;
import um.z;
import wl.i1;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class e implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13504a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13505b;

    public /* synthetic */ e(Object obj, int i10) {
        this.f13504a = i10;
        this.f13505b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        sk.h hVar;
        String str;
        String str2;
        int i10 = this.f13504a;
        Object obj = this.f13505b;
        switch (i10) {
            case 0:
                androidx.media3.ui.c.a((androidx.media3.ui.c) obj);
                return;
            case 1:
                androidx.media3.ui.c cVar = androidx.media3.ui.c.this;
                androidx.media3.common.p pVar = cVar.f5343p0;
                if (pVar != null && pVar.H(29)) {
                    cVar.f5343p0.J(cVar.f5343p0.S().a().b(3).e().a());
                    cVar.f5348s.dismiss();
                    return;
                }
                return;
            case 2:
                q.a((q) obj, view);
                return;
            case 3:
                e9.a this$0 = (e9.a) obj;
                int i11 = e9.a.f12623v0;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.s0();
                b0.a(new Bundle(0), this$0, "positive_listener");
                return;
            case 4:
                y9.b errorData = (y9.b) obj;
                Intrinsics.checkNotNullParameter(errorData, "$errorData");
                Function0<Unit> function0 = errorData.f36729d;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            case 5:
                jd.d dVar = (jd.d) obj;
                EditText editText = dVar.f17914i;
                if (editText != null) {
                    Editable text = editText.getText();
                    if (text != null) {
                        text.clear();
                    }
                    dVar.q();
                    return;
                }
                return;
            case 6:
                n.a this$02 = (n.a) obj;
                int i12 = n.a.f22698g;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                ak.m mVar = this$02.f22700e;
                mVar.getClass();
                a.C0076a subcategory = this$02.f22699d;
                Intrinsics.checkNotNullParameter(subcategory, "subcategory");
                sk.m mVar2 = subcategory.f6839c;
                if (mVar2 instanceof sk.h) {
                    hVar = (sk.h) mVar2;
                } else {
                    hVar = null;
                }
                if (hVar != null) {
                    str = hVar.f30946f;
                } else {
                    str = null;
                }
                String str3 = "";
                if (str == null) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                em.i iVar = em.i.NEWCATEGORY;
                String str4 = mVar.f1179w;
                if (str4 != null) {
                    g.a aVar = new g.a(null, str4, null);
                    String str5 = subcategory.f6837a;
                    g.a aVar2 = new g.a(null, str5, null);
                    String str6 = subcategory.f6840d;
                    if (str6 != null) {
                        str3 = str6;
                    }
                    mVar.f1174q.H4(new em.g(iVar, (String) null, str2, 0L, aVar, aVar2, new g.a(null, str3, null), 2, 21));
                    mVar.u.c(new Pair<>(str5, subcategory.f6839c));
                    return;
                }
                Intrinsics.k("gender");
                throw null;
            case 7:
                sn.j this$03 = (sn.j) obj;
                int i13 = sn.j.J0;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                androidx.appcompat.app.b bVar = this$03.D0;
                if (bVar != null) {
                    bVar.show();
                    return;
                }
                return;
            case 8:
                bo.a this$04 = (bo.a) obj;
                a.C0077a c0077a = bo.a.L0;
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                sl.a aVar3 = this$04.C0;
                if (aVar3 != null) {
                    if (aVar3 == sl.a.CAMERA_BARCODE_READER) {
                        hj.j jVar = this$04.f6862y0;
                        if (jVar != null) {
                            hj.j.t(jVar, "header_menu", "click_cart", "scan", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                        } else {
                            Intrinsics.k("firebaseAnalyticsManager");
                            throw null;
                        }
                    }
                    fn.a aVar4 = this$04.f6859v0;
                    if (aVar4 != null) {
                        aVar4.d("ProductScan");
                        return;
                    } else {
                        Intrinsics.k("navigator");
                        throw null;
                    }
                }
                Intrinsics.k("type");
                throw null;
            case 9:
                co.c this$05 = (co.c) obj;
                int i14 = co.c.f7577x0;
                Intrinsics.checkNotNullParameter(this$05, "this$0");
                this$05.u0(false, false);
                return;
            case 10:
                t0 this$06 = (t0) obj;
                int i15 = t0.f14230b1;
                Intrinsics.checkNotNullParameter(this$06, "this$0");
                i1 i1Var = this$06.A0;
                if (i1Var != null) {
                    i1Var.f34573k4 = false;
                    i1Var.f34636y.D0();
                    this$06.G0().j();
                    return;
                }
                Intrinsics.k("productViewModel");
                throw null;
            case 11:
                u0 this$07 = (u0) obj;
                int i16 = u0.h;
                Intrinsics.checkNotNullParameter(this$07, "this$0");
                if (!this$07.f28761d.s()) {
                    ExpandableLayout expandableLayout = this$07.f28762e.z().D;
                    if (expandableLayout.a()) {
                        expandableLayout.b(false);
                        return;
                    } else {
                        expandableLayout.b(true);
                        return;
                    }
                }
                return;
            case 12:
                x0 this$08 = (x0) obj;
                int i17 = x0.f28780l;
                Intrinsics.checkNotNullParameter(this$08, "this$0");
                this$08.f28781i.G(e.c.STORE_ONLY);
                return;
            case 13:
                ap.o this$09 = (ap.o) obj;
                int i18 = ap.o.f6215f;
                Intrinsics.checkNotNullParameter(this$09, "this$0");
                z zVar = this$09.f6217e;
                zVar.getClass();
                qm.g storeListItem = this$09.f6216d;
                Intrinsics.checkNotNullParameter(storeListItem, "storeListItem");
                zVar.f32753p.s3(storeListItem);
                zVar.E.c(o1.f1589a);
                return;
            default:
                cp.f this$010 = (cp.f) obj;
                int i19 = cp.f.f11199g;
                Intrinsics.checkNotNullParameter(this$010, "this$0");
                vm.f fVar = this$010.f11201e;
                fVar.getClass();
                wm.d colorFilterOption = this$010.f11200d;
                Intrinsics.checkNotNullParameter(colorFilterOption, "colorFilterOption");
                tr.a<wm.e> aVar5 = fVar.f33516w;
                wm.e F = aVar5.F();
                if (F != null) {
                    wm.i iVar2 = F.f34814b;
                    ArrayList O = zr.z.O(iVar2.f34823c);
                    i0.b(colorFilterOption, O);
                    Unit unit = Unit.f21786a;
                    wm.e b9 = wm.e.b(F, wm.i.a(iVar2, null, null, O, null, 11), 1);
                    fVar.f33517x = F;
                    aVar5.c(b9);
                    fVar.x();
                    return;
                }
                return;
        }
    }
}
