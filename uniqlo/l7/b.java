package l7;

import an.o1;
import com.uniqlo.ja.catalogue.App;
import hj.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import q8.y0;
import zl.j0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22230a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22231b;

    public /* synthetic */ b(Object obj, int i10) {
        this.f22230a = i10;
        this.f22231b = obj;
    }

    @Override // yq.a
    public final void run() {
        ArrayList<j.a> itemList;
        String str;
        String str2;
        double d5;
        int i10 = this.f22230a;
        boolean z10 = true;
        Object obj = this.f22231b;
        switch (i10) {
            case 0:
                p this$0 = (p) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f22304i.c(new Pair<>(Boolean.FALSE, null));
                return;
            case 1:
                s7.b this$02 = (s7.b) obj;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                androidx.activity.b.m(this$02.f30501e, "key_show_home_tutorial", false);
                return;
            case 2:
                a8.i this$03 = (a8.i) obj;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                q8.a aVar = this$03.f408c;
                y0 y0Var = this$03.f407b;
                aVar.U(y0Var);
                y0Var.W();
                return;
            case 3:
                d8.d this$04 = (d8.d) obj;
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                this$04.f11795a.a();
                return;
            case 4:
                r8.t this$05 = (r8.t) obj;
                Intrinsics.checkNotNullParameter(this$05, "this$0");
                this$05.F.c(zr.b0.f39229a);
                return;
            case 5:
                p9.t this$06 = (p9.t) obj;
                Intrinsics.checkNotNullParameter(this$06, "this$0");
                this$06.x(false);
                return;
            case 6:
                s9.k this$07 = (s9.k) obj;
                Intrinsics.checkNotNullParameter(this$07, "this$0");
                this$07.u();
                return;
            case 7:
                v9.d0 this$08 = (v9.d0) obj;
                Intrinsics.checkNotNullParameter(this$08, "this$0");
                this$08.P.c(Boolean.FALSE);
                return;
            case 8:
                App this$09 = (App) obj;
                int i11 = App.f10618y;
                Intrinsics.checkNotNullParameter(this$09, "this$0");
                q8.v vVar = this$09.f10631v;
                if (vVar != null) {
                    if (vVar.U().length() <= 0) {
                        z10 = false;
                    }
                    if (z10) {
                        q8.v vVar2 = this$09.f10631v;
                        if (vVar2 != null) {
                            vVar2.h0("");
                            return;
                        } else {
                            Intrinsics.k("commonPreferences");
                            throw null;
                        }
                    }
                    return;
                }
                Intrinsics.k("commonPreferences");
                throw null;
            case 9:
                uj.l this$010 = (uj.l) obj;
                Intrinsics.checkNotNullParameter(this$010, "this$0");
                this$010.E5();
                return;
            case 10:
                wj.g this$011 = (wj.g) obj;
                Intrinsics.checkNotNullParameter(this$011, "this$0");
                this$011.E5();
                return;
            case 11:
                mk.e this$012 = (mk.e) obj;
                Intrinsics.checkNotNullParameter(this$012, "this$0");
                this$012.f23249l++;
                return;
            case 12:
                pk.e this$013 = (pk.e) obj;
                Intrinsics.checkNotNullParameter(this$013, "this$0");
                this$013.f27556k.c(o1.f1589a);
                return;
            case 13:
                il.b this$014 = (il.b) obj;
                Intrinsics.checkNotNullParameter(this$014, "this$0");
                this$014.E5();
                return;
            case 14:
                tl.j this$015 = (tl.j) obj;
                Intrinsics.checkNotNullParameter(this$015, "this$0");
                this$015.K.c(o1.f1589a);
                List<tl.a> F = this$015.f31747x.F();
                if (F != null) {
                    List<tl.a> list = F;
                    itemList = new ArrayList(zr.q.i(list));
                    for (tl.a aVar2 : list) {
                        String str3 = aVar2.f31716b;
                        if (str3 == null) {
                            str = "";
                        } else {
                            str = str3;
                        }
                        String str4 = aVar2.f31717c;
                        if (str4 == null) {
                            str2 = "";
                        } else {
                            str2 = str4;
                        }
                        Double d10 = aVar2.h;
                        if (d10 != null) {
                            d5 = d10.doubleValue();
                        } else {
                            d5 = 0.0d;
                        }
                        itemList.add(new j.a(str, str2, d5, aVar2.f31722i));
                    }
                } else {
                    itemList = null;
                }
                if (itemList != null) {
                    String storeId = this$015.S;
                    if (storeId != null) {
                        hj.j jVar = this$015.f31744t;
                        jVar.getClass();
                        Intrinsics.checkNotNullParameter(itemList, "itemList");
                        Intrinsics.checkNotNullParameter(storeId, "storeId");
                        ArrayList arrayList = new ArrayList(zr.q.i(itemList));
                        for (j.a aVar3 : itemList) {
                            arrayList.add(r0.d.a(new Pair("item_id", aVar3.f15953a), new Pair("item_name", aVar3.f15954b), new Pair("price", Double.valueOf(aVar3.f15955c)), new Pair("quantity", Integer.valueOf(aVar3.f15956d))));
                        }
                        ArrayList arrayList2 = new ArrayList(zr.q.i(itemList));
                        Iterator it = itemList.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(Double.valueOf(((j.a) it.next()).f15955c * r7.f15956d));
                        }
                        Intrinsics.checkNotNullParameter(arrayList2, "<this>");
                        Iterator it2 = arrayList2.iterator();
                        double d11 = 0.0d;
                        while (it2.hasNext()) {
                            d11 += ((Number) it2.next()).doubleValue();
                        }
                        jVar.d(r0.d.a(new Pair("currency", jVar.f15951c.D()), new Pair("value", Double.valueOf(d11)), new Pair("items", arrayList), new Pair("ua_event_category", "personal_check_out"), new Pair("store_id", storeId)), "begin_checkout");
                        return;
                    }
                    Intrinsics.k("storeId");
                    throw null;
                }
                return;
            case 15:
                wl.e0 this$016 = (wl.e0) obj;
                Intrinsics.checkNotNullParameter(this$016, "this$0");
                this$016.N.c(o1.f1589a);
                return;
            case 16:
                j0 this$017 = (j0) obj;
                Intrinsics.checkNotNullParameter(this$017, "this$0");
                this$017.E5();
                return;
            default:
                xm.m this$018 = (xm.m) obj;
                Intrinsics.checkNotNullParameter(this$018, "this$0");
                String str5 = this$018.S;
                if (str5 != null) {
                    this$018.O.c(str5);
                    this$018.S = null;
                    return;
                }
                return;
        }
    }
}
