package ak;

import bk.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.r;
import org.jetbrains.annotations.NotNull;
import sk.e1;
import sk.e2;
import sk.t0;
import sk.v;
import sk.v0;
import sk.w;
import sk.w0;
import w7.x;
import zr.b0;
import zr.o;
import zr.q;
import zr.u;
import zr.z;

/* compiled from: CmsToCategoryMapper.kt */
/* loaded from: classes2.dex */
public final class l implements x<bk.a, w> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.Collection, java.util.ArrayList] */
    @Override // w7.x
    public final bk.a a(w wVar) {
        w0 w0Var;
        t0 t0Var;
        v0 v0Var;
        List<sk.x> list;
        Iterator it;
        b0 b0Var;
        Iterator it2;
        Iterator it3;
        Collection collection;
        String str;
        a.b bVar;
        ArrayList arrayList;
        String str2;
        String str3;
        Iterator it4;
        String str4;
        Iterator it5;
        String str5;
        List L;
        boolean z10;
        List<t0> list2;
        w entity = wVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        Collection<v> values = entity.f31114a.values();
        ArrayList arrayList2 = new ArrayList();
        Iterator it6 = values.iterator();
        while (it6.hasNext()) {
            u.l(((v) it6.next()).f31102a, arrayList2);
        }
        ArrayList arrayList3 = new ArrayList(q.i(arrayList2));
        Iterator it7 = arrayList2.iterator();
        while (it7.hasNext()) {
            androidx.datastore.preferences.protobuf.m mVar = ((sk.x) it7.next()).f31125a;
            if (mVar instanceof w0) {
                w0Var = (w0) mVar;
            } else {
                w0Var = null;
            }
            if (w0Var != null && (list2 = w0Var.f31117a) != null) {
                t0Var = (t0) z.v(list2);
            } else {
                t0Var = null;
            }
            if (t0Var instanceof v0) {
                v0Var = (v0) t0Var;
            } else {
                v0Var = null;
            }
            if (v0Var != null) {
                list = v0Var.f31103a;
            } else {
                list = null;
            }
            if (list != null) {
                ?? arrayList4 = new ArrayList();
                Iterator it8 = list.iterator();
                while (it8.hasNext()) {
                    sk.x xVar = (sk.x) it8.next();
                    androidx.datastore.preferences.protobuf.m mVar2 = xVar.f31125a;
                    String str6 = "";
                    if (mVar2 instanceof e1) {
                        List<sk.a> list3 = ((e1) mVar2).f30906a;
                        if (list3 != null) {
                            List<sk.a> list4 = list3;
                            ArrayList arrayList5 = new ArrayList(q.i(list4));
                            Iterator it9 = list4.iterator();
                            while (it9.hasNext()) {
                                sk.a aVar = (sk.a) it9.next();
                                List<sk.b> list5 = aVar.f30861b;
                                ArrayList arrayList6 = new ArrayList(q.i(list5));
                                for (sk.b bVar2 : list5) {
                                    String str7 = bVar2.f30883d;
                                    if (str7 != null && (L = r.L(str7, new String[]{"/"})) != null) {
                                        arrayList = new ArrayList();
                                        for (Object obj : L) {
                                            if (((String) obj).length() > 0) {
                                                z10 = true;
                                            } else {
                                                z10 = false;
                                            }
                                            if (z10) {
                                                arrayList.add(obj);
                                            }
                                        }
                                    } else {
                                        arrayList = null;
                                    }
                                    String str8 = bVar2.f30880a;
                                    if (str8 == null) {
                                        str2 = "";
                                    } else {
                                        str2 = str8;
                                    }
                                    String str9 = bVar2.f30881b;
                                    sk.m mVar3 = bVar2.f30882c;
                                    String str10 = aVar.f30860a;
                                    Iterator it10 = it7;
                                    if (arrayList != null) {
                                        str3 = (String) z.w(0, arrayList);
                                    } else {
                                        str3 = null;
                                    }
                                    if (arrayList != null) {
                                        it4 = it8;
                                        str4 = (String) z.w(1, arrayList);
                                    } else {
                                        it4 = it8;
                                        str4 = null;
                                    }
                                    if (arrayList != null) {
                                        it5 = it9;
                                        str5 = (String) z.w(2, arrayList);
                                    } else {
                                        it5 = it9;
                                        str5 = null;
                                    }
                                    arrayList6.add(new a.C0076a(str2, str9, mVar3, str10, new a.b(str3, str4, str5)));
                                    it7 = it10;
                                    it8 = it4;
                                    it9 = it5;
                                }
                                Iterator it11 = it7;
                                Iterator it12 = it8;
                                Iterator it13 = it9;
                                String str11 = aVar.f30860a;
                                if (str11 == null) {
                                    str11 = "";
                                }
                                a.C0076a c0076a = (a.C0076a) z.v(arrayList6);
                                if (c0076a != null && (bVar = c0076a.f6841e) != null) {
                                    str = bVar.f6843b;
                                } else {
                                    str = null;
                                }
                                arrayList5.add(new a.c(str11, str, arrayList6, aVar.f30863d));
                                it7 = it11;
                                it8 = it12;
                                it9 = it13;
                            }
                            it2 = it7;
                            it3 = it8;
                            collection = arrayList5;
                        } else {
                            it2 = it7;
                            it3 = it8;
                            collection = null;
                        }
                    } else {
                        it2 = it7;
                        it3 = it8;
                        if (mVar2 instanceof e2) {
                            String str12 = ((e2) mVar2).f30907a;
                            if (str12 != null) {
                                str6 = str12;
                            }
                            collection = o.b(new a.c(str6, null, b0.f39229a, (sk.m) z.t(xVar.f31126b)));
                        } else {
                            collection = b0.f39229a;
                        }
                    }
                    if (collection == null) {
                        collection = b0.f39229a;
                    }
                    u.l(collection, arrayList4);
                    it7 = it2;
                    it8 = it3;
                }
                it = it7;
                b0Var = arrayList4;
            } else {
                it = it7;
                b0Var = null;
            }
            if (b0Var == null) {
                b0Var = b0.f39229a;
            }
            arrayList3.add(b0Var);
            it7 = it;
        }
        return new bk.a(q.j(arrayList3));
    }

    @Override // w7.x
    @NotNull
    public final List<bk.a> b(@NotNull List<? extends w> list) {
        throw a0.a.p(list, "entities", "The operation is not supported.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        w entity = (w) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        throw new UnsupportedOperationException("The operation is not supported.");
    }
}
