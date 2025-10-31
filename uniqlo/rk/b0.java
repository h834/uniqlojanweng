package rk;

import com.fastretailing.data.cms.entity.CmsDataType;
import com.fastretailing.data.cms.entity.CmsProductIdsAndColors;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import sk.m1;
import sk.o1;
import sk.r1;
import sk.y1;
import yk.b;

/* compiled from: HomeViewModel.kt */
/* loaded from: classes2.dex */
public final class b0<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u0 f29735a;

    /* compiled from: HomeViewModel.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f29736a;

        static {
            int[] iArr = new int[CmsDataType.values().length];
            try {
                iArr[CmsDataType.STYLE_IDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CmsDataType.HASH_TAG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CmsDataType.PRODUCT_IDS_PLUS_COLOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f29736a = iArr;
        }
    }

    public b0(u0 u0Var) {
        this.f29735a = u0Var;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        y1 y1Var;
        m1 m1Var;
        int i10;
        String str;
        String str2;
        int i11;
        String str3;
        List<String> list;
        List<String> list2;
        Boolean bool;
        String str4;
        sk.i iVar;
        sk.v homeModel = (sk.v) obj;
        Intrinsics.checkNotNullParameter(homeModel, "homeModel");
        ArrayList arrayList = new ArrayList();
        List<sk.x> list3 = homeModel.f31102a;
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = list3.iterator();
        while (it.hasNext()) {
            androidx.datastore.preferences.protobuf.m mVar = ((sk.x) it.next()).f31125a;
            if (mVar instanceof sk.i) {
                iVar = (sk.i) mVar;
            } else {
                iVar = null;
            }
            if (iVar != null) {
                arrayList2.add(iVar);
            }
        }
        List list4 = (List) lj.h.d(arrayList2);
        u0 u0Var = this.f29735a;
        if (list4 != null) {
            u0Var.f29845q0.clear();
            List<sk.i> list5 = list4;
            ArrayList arrayList3 = new ArrayList(zr.q.i(list5));
            for (sk.i iVar2 : list5) {
                boolean z10 = iVar2 instanceof r1;
                Boolean c10 = iVar2.c();
                if (!z10 && c10 != null) {
                    c10.booleanValue();
                }
                String b9 = iVar2.b();
                if (b9 != null) {
                    String a10 = iVar2.a();
                    if (a10 != null) {
                        l lVar = u0Var.f29849y;
                        Boolean c11 = iVar2.c();
                        b.a aVar = yk.b.Companion;
                        Boolean c12 = iVar2.c();
                        Boolean e10 = iVar2.e();
                        aVar.getClass();
                        str4 = b9;
                        lVar.w2(a10, z10, false, c11, b.a.a(z10, c12, e10).getPageType(), iVar2.e(), iVar2.d());
                    } else {
                        str4 = b9;
                    }
                    bool = Boolean.valueOf(u0Var.f29845q0.add(str4));
                } else {
                    bool = null;
                }
                arrayList3.add(bool);
            }
        }
        List<sk.x> list6 = homeModel.f31102a;
        u0 u0Var2 = this.f29735a;
        for (sk.x xVar : list6) {
            androidx.datastore.preferences.protobuf.m mVar2 = xVar.f31125a;
            if (mVar2 instanceof o1) {
                arrayList.addAll(((o1) mVar2).f31040d);
            }
            androidx.datastore.preferences.protobuf.m mVar3 = xVar.f31125a;
            if (mVar3 instanceof y1) {
                y1Var = (y1) mVar3;
            } else {
                y1Var = null;
            }
            if (y1Var != null) {
                sk.y.Companion.getClass();
                boolean a11 = Intrinsics.a(y1Var.f31132a, sk.y.OFFICIAL.getKey());
                CmsDataType cmsDataType = y1Var.f31139i;
                if (cmsDataType == null) {
                    i10 = -1;
                } else {
                    i10 = a.f29736a[cmsDataType.ordinal()];
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 == 3) {
                            CmsProductIdsAndColors cmsProductIdsAndColors = y1Var.f31138g;
                            if (cmsProductIdsAndColors != null && (list2 = cmsProductIdsAndColors.getDefault()) != null) {
                                str2 = zr.z.z(list2, ",", null, null, null, 62);
                            } else {
                                str2 = null;
                            }
                            if (lj.o0.f(str2)) {
                                if (cmsProductIdsAndColors != null && (list = cmsProductIdsAndColors.getDefault()) != null) {
                                    i11 = list.size();
                                } else {
                                    i11 = 0;
                                }
                                if (a11) {
                                    str3 = "display_start_at:desc";
                                } else {
                                    str3 = "ec_likes_7days:desc";
                                }
                                u0.G(u0Var2, null, a11, i11, null, str2, str3, y1Var.f31139i);
                            }
                        }
                    } else {
                        String str5 = y1Var.h;
                        if (lj.o0.f(str5) && !a11) {
                            u0.G(u0Var2, null, a11, 16, str5, null, "ec_likes_7days:desc", y1Var.f31139i);
                        }
                    }
                } else {
                    String str6 = y1Var.f31133b;
                    if (lj.o0.f(str6)) {
                        if (a11) {
                            str = "style_id";
                        } else {
                            str = "id_ugc_dist_content";
                        }
                        u0.G(u0Var2, str6, a11, 20, null, null, str, y1Var.f31139i);
                    }
                }
            }
            if (mVar3 instanceof m1) {
                m1Var = (m1) mVar3;
            } else {
                m1Var = null;
            }
            if (m1Var != null) {
                u0Var2.I.A2(false);
            }
        }
        u0Var.f29849y.I(0, arrayList);
    }
}
