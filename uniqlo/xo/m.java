package xo;

import android.content.res.Resources;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import ij.bg;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import lj.o0;
import org.jetbrains.annotations.NotNull;
import zr.o;
import zr.p;
import zr.q;

/* compiled from: StoreDetailItems.kt */
/* loaded from: classes2.dex */
public final class m extends a<bg> {

    /* renamed from: f, reason: collision with root package name */
    public final Map<om.a, String> f36355f;

    /* renamed from: g, reason: collision with root package name */
    public final Map<om.a, String> f36356g;
    public final boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Map map, Map map2, boolean z10) {
        super(R.layout.cell_store_detail_time, "hours");
        Intrinsics.checkNotNullParameter("hours", "tag");
        this.f36355f = map;
        this.f36356g = map2;
        this.h = z10;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof m) {
            m mVar = (m) other;
            if (Intrinsics.a(mVar.f36355f, this.f36355f) && Intrinsics.a(mVar.f36356g, this.f36356g)) {
                return true;
            }
        }
        return false;
    }

    @Override // hp.a
    public final void w(v vVar, int i10) {
        boolean z10;
        String str;
        Pair pair;
        String str2;
        String string;
        String str3;
        bg viewBinding = (bg) vVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        Resources resources = viewBinding.f15082e.getContext().getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        List e10 = p.e(om.a.MON, om.a.TUE, om.a.WED, om.a.THU, om.a.FRI, om.a.SAT, om.a.SUN, om.a.HOL);
        ArrayList arrayList = new ArrayList(q.i(e10));
        Iterator it = e10.iterator();
        while (true) {
            String str4 = "";
            if (!it.hasNext()) {
                break;
            }
            om.a aVar = (om.a) it.next();
            Map<om.a, String> map = this.f36355f;
            if (map == null) {
                pair = new Pair(resources.getString(aVar.getTextRes()), "");
            } else {
                String string2 = resources.getString(aVar.getTextRes());
                String str5 = map.get(aVar);
                Map<om.a, String> map2 = this.f36356g;
                String str6 = null;
                if (map2 != null) {
                    str = map2.get(aVar);
                } else {
                    str = null;
                }
                if (o0.f(str5) && o0.f(str)) {
                    if (this.h) {
                        Object[] objArr = new Object[2];
                        if (str5 != null) {
                            Intrinsics.checkNotNullParameter(str5, "<this>");
                            str3 = o0.j(str5, "h:mm a");
                        } else {
                            str3 = null;
                        }
                        objArr[0] = str3;
                        if (str != null) {
                            Intrinsics.checkNotNullParameter(str, "<this>");
                            str6 = o0.j(str, "h:mm a");
                        }
                        objArr[1] = str6;
                        string = resources.getString(R.string.duration_format, objArr);
                    } else {
                        Object[] objArr2 = new Object[2];
                        if (str5 != null) {
                            Intrinsics.checkNotNullParameter(str5, "<this>");
                            str2 = o0.j(str5, "H:mm");
                        } else {
                            str2 = null;
                        }
                        objArr2[0] = str2;
                        if (str != null) {
                            Intrinsics.checkNotNullParameter(str, "<this>");
                            str6 = o0.j(str, "H:mm");
                        }
                        objArr2[1] = str6;
                        string = resources.getString(R.string.duration_format, objArr2);
                    }
                    str4 = string;
                    Intrinsics.c(str4);
                }
                pair = new Pair(string2, str4);
            }
            arrayList.add(pair);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((CharSequence) ((Pair) next).f21785b).length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                arrayList2.add(next);
            }
        }
        boolean isEmpty = arrayList2.isEmpty();
        List<Pair<String, String>> list = arrayList2;
        if (isEmpty) {
            list = o.b(new Pair("", resources.getString(R.string.text_unavailable)));
        }
        viewBinding.n0(list);
    }
}
